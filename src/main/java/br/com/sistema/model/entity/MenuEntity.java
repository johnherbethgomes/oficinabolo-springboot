package br.com.sistema.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Entity(name = "tbmenu")
@Data
public class MenuEntity {

    @Id
    // Mysql : GenerationType.IDENTITY | PostgreSql : GenerationType.IDENTITY
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Menu_Codigo")
    private Integer id;

    @Column(name = "Menu_Nome",updatable = false)
    @NotEmpty(message = "Campo Nome obrigatório")
    private String nome;

    @Column(name = "Menu_Descricao")
    private String descricao;

    @Column(name = "Menu_Ordem")
    private Integer ordem;

}
