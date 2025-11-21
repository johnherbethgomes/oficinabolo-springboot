package br.com.sistema.service;

import br.com.sistema.exceptions.CampoInvalidoException;
import br.com.sistema.exceptions.InformacaoJaCadastradaException;
import br.com.sistema.exceptions.RegistroNaoEncontradoException;
import br.com.sistema.model.DTO.MenuDto;
import br.com.sistema.model.entity.MenuEntity;
import br.com.sistema.repository.MenuRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MenuService {

    @Autowired
    private MenuRepository repository;

    public List<MenuDto> listar() {
        List<MenuEntity> retorno = repository.findAll();

        return retorno.stream().map(menu-> new ModelMapper().map(menu,MenuDto.class))
                .collect(Collectors.toList());

    }

    public MenuDto pesquisar(Integer id)  {
        MenuEntity dadosPesquisado = repository.findById(id).orElse(null);

        if (dadosPesquisado == null){
            throw  new RegistroNaoEncontradoException("Registro não encontrado, ID ...:"+id);
            //throw  new RuntimeException("erro qualquer");
        }
        MenuDto retorno = new ModelMapper().map(dadosPesquisado,MenuDto.class);
        return retorno;

        // caso o retorno seja um objeto optional
        // Optional.of(retorno)

    }

    public void excluir(Integer id) {
        var retorno = repository.findById(id).orElse(null);

        if (retorno != null) {
            repository.delete(retorno);
        }else{
            throw  new RegistroNaoEncontradoException("Erro na Exclusão, ID não encontrado ...:"+id);
        }

    }

    public MenuDto incluir(MenuDto dadosIncluir) {

        if (dadosIncluir.getNome().trim().length() == 0){
            throw  new CampoInvalidoException("Campo NOME obrigatório");
        }

        if (dadosIncluir.getDescricao().trim().length() == 0){
            throw  new CampoInvalidoException("Campo DESCRIÇÃO obrigatório");
        }

        if (dadosIncluir.getOrdem() == null){
            throw  new CampoInvalidoException("Campo ORDEM obrigatório");
        }


        boolean nomeExiste = repository.existsByNome(dadosIncluir.getNome());
        if (nomeExiste) {
            throw new InformacaoJaCadastradaException("Menu já Cadastrado ...: "+dadosIncluir.getNome());
        }
        // converte DTO para Entity
        MenuEntity gravar = new ModelMapper().map(dadosIncluir,MenuEntity.class);
        //gravar entity
        MenuEntity salvo = repository.save(gravar);
        //retornando DTO
        return new ModelMapper().map(salvo,MenuDto.class);

    }
    public void alterar(MenuDto dadosAlteradoDTO) {

        if (dadosAlteradoDTO.getNome().trim().length() == 0){
            throw  new CampoInvalidoException("Campo NOME obrigatório");
        }

        if (dadosAlteradoDTO.getDescricao().trim().length() == 0){
            throw  new CampoInvalidoException("Campo DESCRIÇÃO obrigatório");
        }

        if (dadosAlteradoDTO.getOrdem() == null){
            throw  new CampoInvalidoException("Campo ORDEM obrigatório");
        }

        ModelMapper modelMapper = new ModelMapper();
        MenuEntity dadosEncontrado = repository.findById(dadosAlteradoDTO.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro não Encontrado"));

        dadosAlteradoDTO.setId(dadosEncontrado.getId());

        MenuEntity gravarAlterado = modelMapper.map(dadosAlteradoDTO, MenuEntity.class);

        MenuEntity gravado = repository.save(gravarAlterado);

    }
}
