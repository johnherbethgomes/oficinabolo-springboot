package br.com.sistema.repository;

import br.com.sistema.model.entity.UsuarioLogarEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioLogarRepository extends JpaRepository<UsuarioLogarEntity, String> {

    UsuarioLogarEntity findByUsername(String login);

}
