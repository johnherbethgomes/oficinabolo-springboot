package br.com.sistema.model.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity(name = "tbgrupopagina")
@Data
public class GrupoPaginaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "GP_Codigo")
    private Integer id;

    @Column(name = "GP_Grupo")
    private Integer grupo;

    @Column(name="GP_Pagina")
    private Integer pagina;
}
