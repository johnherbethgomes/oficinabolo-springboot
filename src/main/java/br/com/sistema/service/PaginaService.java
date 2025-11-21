package br.com.sistema.service;

import br.com.sistema.exceptions.CampoInvalidoException;
import br.com.sistema.exceptions.InformacaoJaCadastradaException;
import br.com.sistema.exceptions.RegistroNaoEncontradoException;
import br.com.sistema.model.DTO.PaginaDTO;
import br.com.sistema.model.entity.PaginaEntity;
import br.com.sistema.repository.MenuRepository;
import br.com.sistema.repository.PaginaRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PaginaService {

    @Autowired
    private PaginaRepository repository;

    @Autowired
    private MenuRepository repositoryMenu;

    public List<PaginaDTO> listar() {
        List<PaginaEntity> retorno = repository.findAll();

        return retorno.stream().map(pagina-> new ModelMapper().map(pagina,PaginaDTO.class))
                .collect(Collectors.toList());

    }

    public PaginaDTO pesquisar(Integer id)  {
        PaginaEntity dadosPesquisado = repository.findById(id).orElse(null);

        if (dadosPesquisado == null){
            throw  new RegistroNaoEncontradoException("Registro não encontrado, ID ...:"+id);

        }
        PaginaDTO retorno = new ModelMapper().map(dadosPesquisado,PaginaDTO.class);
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

    public PaginaDTO incluir(PaginaDTO dadosIncluir) {

        boolean existeDescricao = repository.existsByDescricao(dadosIncluir.getDescricao());

        if(existeDescricao){
            throw  new InformacaoJaCadastradaException("Descricao já existe no banco ("+dadosIncluir.getDescricao()+")");
        }

        if(dadosIncluir.getMenuId() == null){
            throw new CampoInvalidoException("Campo MENU é obrigatório");
        }

        if(dadosIncluir.getSituacao().trim().length() == 0){
            throw new CampoInvalidoException("Campo SITUAÇÂO é obrigatório");
        }

        if(dadosIncluir.getDescricao().trim().length() == 0){
            throw new CampoInvalidoException("Campo DESCRIÇÃO é obrigatório");
        }

        if (dadosIncluir.getOrdem() == null){
            throw  new CampoInvalidoException("Campo ORDEM obrigatório");
        }

        var menu = repositoryMenu.findById(dadosIncluir.getMenuId());

        if(menu.isEmpty()){
            throw new RegistroNaoEncontradoException("Menu não cadastrado");
        }

        // converte DTO para Entity
        PaginaEntity gravar = new ModelMapper().map(dadosIncluir, PaginaEntity.class);
        gravar.setMenu(menu.get());
        //gravar entity
        PaginaEntity salvo = repository.save(gravar);
        //retornando DTO
        return new ModelMapper().map(salvo,PaginaDTO.class);

    }
    public void alterar(PaginaDTO dadosAlteradoDTO) {

        if(dadosAlteradoDTO.getMenuId() == null){
            throw new CampoInvalidoException("Campo MENU é obrigatório");
        }

        if(dadosAlteradoDTO.getSituacao().trim().length() == 0){
            throw new CampoInvalidoException("Campo SITUAÇÂO é obrigatório");
        }

        if(dadosAlteradoDTO.getDescricao().trim().length() == 0){
            throw new CampoInvalidoException("Campo DESCRIÇÃO é obrigatório");
        }

        if (dadosAlteradoDTO.getOrdem() == null){
            throw  new CampoInvalidoException("Campo ORDEM obrigatório");
        }

        var menu = repositoryMenu.findById(dadosAlteradoDTO.getMenuId());

        if(menu.isEmpty()){
            throw new RegistroNaoEncontradoException("Menu não cadastrado");
        }

        ModelMapper modelMapper = new ModelMapper();
        PaginaEntity dadosEncontrado = repository.findById(dadosAlteradoDTO.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro não Encontrado"));

        dadosAlteradoDTO.setId(dadosEncontrado.getId());

        PaginaEntity gravarAlterado = modelMapper.map(dadosAlteradoDTO, PaginaEntity.class);

        PaginaEntity gravado = repository.save(gravarAlterado);

    }
}
