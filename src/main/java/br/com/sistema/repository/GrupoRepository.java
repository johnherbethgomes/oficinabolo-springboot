package br.com.sistema.repository;

import br.com.sistema.model.entity.GrupoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GrupoRepository extends JpaRepository<GrupoEntity, Integer> {
    boolean existsByNome(String nome);
}
