package br.com.sistema.repository;

import br.com.sistema.model.entity.ConfiguracaoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConfiguracaoRepository extends JpaRepository<ConfiguracaoEntity, Integer> {

}
