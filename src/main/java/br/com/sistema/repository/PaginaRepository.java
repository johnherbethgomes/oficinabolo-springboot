package br.com.sistema.repository;


import br.com.sistema.model.entity.PaginaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PaginaRepository extends JpaRepository<PaginaEntity, Integer> {

    boolean existsByDescricao(String descricao);

    @Query(value = " select * from tbpagina n where n.descricao like :descricaoP ", nativeQuery = true)
    List<PaginaEntity> pesquisaNome(@Param("descricao") String descricaoP);

}
