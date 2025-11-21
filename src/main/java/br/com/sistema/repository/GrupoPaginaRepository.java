package br.com.sistema.repository;

import br.com.sistema.model.entity.GrupoPaginaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface GrupoPaginaRepository extends JpaRepository<GrupoPaginaEntity, Integer> {
    @Query(value = " select * from tbgrupopagina n where n.GP_Grupo =:grupoP and n.GP_Pagina =:paginaP ", nativeQuery = true)

    List<GrupoPaginaEntity> pesquisaGrupoPagina(@Param("grupoP") Integer grupoP, @Param("paginaP") Integer paginaP);

}
