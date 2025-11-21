package br.com.sistema.repository;

import br.com.sistema.model.entity.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ClienteRepository extends JpaRepository<ClienteEntity, Integer> {

    // @Query(value = "SELECT * FROM users WHERE active = ?1 LIMIT ?2", nativeQuery
    // = true)
    // List<User> findActiveUsersWithLimit(boolean active, int limit);
    @Query(value = "SELECT * FROM tbcliente LIMIT 1000", nativeQuery = true)
    List<ClienteEntity> listaLimite(int limit);
}
