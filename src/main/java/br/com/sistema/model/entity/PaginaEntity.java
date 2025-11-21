package br.com.sistema.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Entity(name="tbpaginanova")
public class PaginaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Pagina_Codigo", nullable = false)
    private Integer id;

    @NotNull(message = "Campo Descrição é Obrigatório")
    @Column(name = "Pagina_Descricao", nullable = false,length = 100)
    private String descricao;

    @NotNull(message = "Campo Situação é Obrigatório")
    @Column(name="Pagina_Situacao",nullable = false)
    private String situacao;

    @ManyToOne
    @JoinColumn(name = "Pagina_Menu")
    private MenuEntity menu;

    @NotNull(message = "Campo Ordem é obrigatório")
    @Column(name="Pagina_Ordem",nullable = false,length = 5)
    private Integer ordem;

}
