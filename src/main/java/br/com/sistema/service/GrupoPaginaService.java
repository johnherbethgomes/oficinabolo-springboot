package br.com.sistema.service;

import br.com.sistema.exceptions.InformacaoJaCadastradaException;
import br.com.sistema.exceptions.RegistroNaoEncontradoException;
import br.com.sistema.model.DTO.*;
import br.com.sistema.model.entity.GrupoEntity;
import br.com.sistema.model.entity.GrupoPaginaEntity;
import br.com.sistema.model.entity.PaginaEntity;
import br.com.sistema.repository.GrupoPaginaRepository;
import br.com.sistema.repository.GrupoRepository;
import br.com.sistema.repository.PaginaRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GrupoPaginaService {

    @Autowired
    private GrupoPaginaRepository repository;

    @Autowired
    private GrupoRepository repositoryGrupo;

    @Autowired
    private PaginaRepository repositoryPagina;

    public List<GrupoPaginaConsultaDTO> listar() {
        List<GrupoPaginaEntity> retorno = repository.findAll();
        List<GrupoPaginaConsultaDTO> retornoConsulta = new ArrayList<>();

        retorno.stream().forEach(dados->{
            GrupoPaginaConsultaDTO gp  = new GrupoPaginaConsultaDTO();

            GrupoEntity grupo = repositoryGrupo.findById(dados.getGrupo()).orElse(null);
            PaginaEntity pagina = repositoryPagina.findById(dados.getPagina()).orElse(null);

            gp.setId(dados.getId());
            gp.setGrupo(new ModelMapper().map(grupo, GrupoDto.class));
            gp.setPagina(new ModelMapper().map(pagina, PaginaDTO.class));

            retornoConsulta.add(gp);

        });
        return retornoConsulta;
//        return retorno.stream().map(grupopagina-> new ModelMapper().map(grupopagina,GrupoPaginaDTO.class))
//                .collect(Collectors.toList());

    }

    public GrupoPaginaConsultaReduzidaDTO pesquisar(Integer id)  {
        GrupoPaginaEntity dadosPesquisado = repository.findById(id).orElse(null);

        if (dadosPesquisado == null){
            throw  new RegistroNaoEncontradoException("Registro não encontrado, ID ...:"+id);

        }
        System.out.println("Dados Pesquisado ...: "+dadosPesquisado);
        GrupoEntity grupo = repositoryGrupo.findById(dadosPesquisado.getGrupo()).orElse(null);
        PaginaEntity pagina = repositoryPagina.findById(dadosPesquisado.getPagina()).orElse(null);

        GrupoPaginaConsultaReduzidaDTO retorno = new GrupoPaginaConsultaReduzidaDTO();

        retorno.setId(dadosPesquisado.getId());

        retorno.setPagina(pagina.getId());
        retorno.setDescricaoPagina(pagina.getDescricao());
        retorno.setSituacaoPagina(pagina.getSituacao());

        retorno.setGrupo(grupo.getId());
        retorno.setDescricaoGrupo(grupo.getNome());
        retorno.setSituacaoGrupo(grupo.getSituacao());

        return retorno;
//        GrupoPaginaDTO retorno = new ModelMapper().map(dadosPesquisado,GrupoPaginaDTO.class);
//        return retorno;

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

    public GrupoPaginaDTO incluir(GrupoPaginaDTO dadosIncluir) {
        var pesquisado = repository.pesquisaGrupoPagina(dadosIncluir.getGrupo(), dadosIncluir.getPagina());

        System.out.println("Pesquisa Grupo Página ...: "+pesquisado);

        if(pesquisado.size() != 0){
            throw new InformacaoJaCadastradaException("Grupo e Página já incluido ");
        }


        var grupo = repositoryGrupo.findById(dadosIncluir.getGrupo()).orElse(null);

        if(grupo == null){
            throw new RegistroNaoEncontradoException("Grupo não cadastrado");
        }

        var pagina = repositoryPagina.findById(dadosIncluir.getPagina()).orElse(null);

        if(pagina == null){
            throw new RegistroNaoEncontradoException("Página não cadastrada");
        }

        // converte DTO para Entity
        GrupoPaginaEntity gravar = new ModelMapper().map(dadosIncluir, GrupoPaginaEntity.class);

        //gravar entity
        GrupoPaginaEntity salvo = repository.save(gravar);
        //retornando DTO
        return new ModelMapper().map(salvo,GrupoPaginaDTO.class);

    }

}
