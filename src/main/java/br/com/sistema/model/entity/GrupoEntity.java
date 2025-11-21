package br.com.sistema.model.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity(name="tbgrupo")
@Data
public class GrupoEntity {

    @Id
    // Mysql : GenerationType.IDENTITY | PostgreSql : GenerationType.IDENTITY
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Grupo_Codigo")
    private Integer id;

    @Column(name = "Grupo_Nome")
    private String nome;

    @Column(name = "Grupo_Situacao")
    private String situacao;

    @Column(name = "Grupo_Dtcadastro",updatable = false)
    private LocalDate dataCadastro;

    @PrePersist
    @JsonFormat(pattern = "dd/MM/yyyy")
    private void incluiDataCadastro(){
        setDataCadastro(LocalDate.now());

    }


}
