package br.com.sistema.service;


import br.com.sistema.exceptions.CampoInvalidoException;
import br.com.sistema.exceptions.InformacaoJaCadastradaException;
import br.com.sistema.exceptions.RegistroNaoEncontradoException;
import br.com.sistema.model.DTO.UsuarioDTO;
import br.com.sistema.model.entity.UsuarioEntity;
import br.com.sistema.repository.GrupoRepository;
import br.com.sistema.repository.UsuarioLogarRepository;
import br.com.sistema.repository.UsuarioRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

//    @Autowired
//    private PasswordEncoder passwordEncoder;


    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private UsuarioLogarRepository usuarioLogarRepository;


    @Autowired
    private GrupoRepository repositoryGrupo;


    public List<UsuarioDTO> listar() {
        List<UsuarioEntity> retorno = repository.findAll();

        return retorno.stream().map(usuario-> new ModelMapper().map(usuario,UsuarioDTO.class))
                .collect(Collectors.toList());

    }

    public UsuarioDTO pesquisar(Integer id)  {
        UsuarioEntity dadosPesquisado = repository.findById(id).orElse(null);

        if (dadosPesquisado == null){
            throw  new RegistroNaoEncontradoException("Registro não encontrado, ID ...:"+id);

        }
        UsuarioDTO retorno = new ModelMapper().map(dadosPesquisado,UsuarioDTO.class);
        return retorno;

        // caso o retorno seja um objeto optional
        // Optional.of(retorno)

    }

    public UsuarioDTO pesquisarLogin(String login)  {
        var dadosPesquisado = repository.findByLogin(login);

        if (dadosPesquisado == null){
            throw  new RegistroNaoEncontradoException("Login não encontrado, Login ...:"+login);

        }
        UsuarioDTO retorno = new ModelMapper().map(dadosPesquisado,UsuarioDTO.class);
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

    public UsuarioDTO incluir(UsuarioDTO dadosIncluir) {

        boolean existeLogin = repository.existsByLogin(dadosIncluir.getLogin());

        if(existeLogin){
            throw  new InformacaoJaCadastradaException("Login já existe no banco ("+dadosIncluir.getLogin()+")");
        }

        if(dadosIncluir.getLogin().length() == 0){
            throw new CampoInvalidoException("Campo LOGIN é obrigatório");
        }

        if(dadosIncluir.getNome().trim().length() == 0){
            throw new CampoInvalidoException("Campo NOME é obrigatório");
        }

        if(dadosIncluir.getSituacao().trim().length() == 0){
            throw new CampoInvalidoException("Campo SITUAÇÂO é obrigatório");
        }

        var grupo = repositoryGrupo.findById(dadosIncluir.getGrupoId());

        if(grupo.isEmpty()){
            throw new RegistroNaoEncontradoException("Grupo não cadastrado");
        }

        // criptografar senha
        //String senhaC = new BCryptPasswordEncoder().encode(dadosIncluir.getSenha());
        //dadosIncluir.setSenha(senhaC);

        // converte DTO para Entity
        UsuarioEntity gravar = new ModelMapper().map(dadosIncluir,UsuarioEntity.class);
        gravar.setGrupo(grupo.get());


        //gravar.setSenha(passwordEncoder.encode(dadosIncluir.getSenha()));

        //gravar entity
        UsuarioEntity salvo = repository.save(gravar);
        //retornando DTO
        return new ModelMapper().map(salvo,UsuarioDTO.class);

    }

//    public UsuarioLogadoDTO incluirLogin(UsuarioLogadoDTO dadosIncluir) {
//
//        boolean existeLogin = usuarioLogarRepository.existsByLogin(dadosIncluir.getLogin());
//
//        if(existeLogin){
//            throw  new InformacaoJaCadastradaException("Login já existe no banco ("+dadosIncluir.getLogin()+")");
//        }
//
//        if(dadosIncluir.getLogin().length() == 0){
//            throw new CampoInvalidoException("Campo LOGIN é obrigatório");
//        }
//
//        // criptografar senha
//        //String senhaC = new BCryptPasswordEncoder().encode(dadosIncluir.getSenha());
//        //dadosIncluir.setSenha(senhaC);
//
//        // converte DTO para Entity
//        UsuarioLogarEntity gravar = new ModelMapper().map(dadosIncluir,UsuarioLogarEntity.class);
//
//        //gravar.setSenha(passwordEncoder.encode(dadosIncluir.getSenha()));
//
//        //gravar entity
//        UsuarioLogarEntity salvo = usuarioLogarRepository.save(gravar);
//        //retornando DTO
//        return new ModelMapper().map(salvo,UsuarioLogadoDTO.class);
//
//    }

    public void alterar(UsuarioDTO dadosAlteradoDTO) {

        if(dadosAlteradoDTO.getGrupoId() == null){
            throw new CampoInvalidoException("Campo GRUPO é obrigatório");
        }

        if(dadosAlteradoDTO.getSituacao().trim().length() == 0){
            throw new CampoInvalidoException("Campo SITUAÇÂO é obrigatório");
        }

        if(dadosAlteradoDTO.getNome().trim().length() == 0){
            throw new CampoInvalidoException("Campo NOME é obrigatório");
        }

        if (dadosAlteradoDTO.getLogin() == null){
            throw  new CampoInvalidoException("Campo LOGIN obrigatório");
        }

        var grupo = repositoryGrupo.findById(dadosAlteradoDTO.getGrupoId());

        if(grupo.isEmpty()){
            throw new RegistroNaoEncontradoException("Grupo não cadastrado");
        }

        ModelMapper modelMapper = new ModelMapper();
        UsuarioEntity dadosEncontrado = repository.findById(dadosAlteradoDTO.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro não Encontrado"));

        dadosEncontrado.setGrupo(grupo.get());
        dadosEncontrado.setNome(dadosAlteradoDTO.getNome());
        dadosEncontrado.setSituacao(dadosAlteradoDTO.getSituacao());
        dadosEncontrado.setIncluir(dadosAlteradoDTO.getIncluir());
        dadosEncontrado.setAlterar(dadosAlteradoDTO.getAlterar());
        dadosEncontrado.setExcluir(dadosAlteradoDTO.getExcluir());
        dadosEncontrado.setRole(dadosAlteradoDTO.getRole());

        repository.save(dadosEncontrado);

    }


}
