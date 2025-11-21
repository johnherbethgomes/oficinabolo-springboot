package br.com.sistema.repository;

import br.com.sistema.model.entity.MenuEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MenuRepository extends JpaRepository<MenuEntity, Integer> {
    List<MenuEntity> findByNomeLike(String nome);

    List<MenuEntity> findByDescricaoLike(String descricao);

    boolean existsByNome(String nome);

    @Query(value = " select * from tbmenu n where n.menu_nome like :nome ", nativeQuery = true)
    List<MenuEntity> pesquisaNome(@Param("nome") String nome);

}
