package br.com.sistema.repository;

import br.com.sistema.model.entity.LojaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LojaRepository extends JpaRepository<LojaEntity, Integer> {

}
