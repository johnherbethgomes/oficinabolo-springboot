package br.com.sistema.repository;

import br.com.sistema.model.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.util.List;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Integer> {
    List<UsuarioEntity> findByLoginLike(String nome);

    UsuarioEntity findByLogin(String login);



    boolean existsByLogin(String login);

    @Query(value = " select * from tbusuario n where n.Usuario_Login like :loginP ", nativeQuery = true)
    List<UsuarioEntity> pesquisaNome(@Param("login") String loginP);

}
