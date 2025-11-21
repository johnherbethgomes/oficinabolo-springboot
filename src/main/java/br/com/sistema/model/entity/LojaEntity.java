package br.com.sistema.model.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;


@Entity(name = "tbloja")
@Data
public class LojaEntity {
    // Tabela Alterada
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Loja_Codigo")
    private Integer id;

    @Column(name = "Loja_Descricao")
    @NotEmpty(message = "Campo DESCRICAO obrigatório")
    private String descricao;

    @Column(name = "Loja_Endereco")
    private String endereco;

    @Column(name = "Loja_Numero")
    private String numero;

    @Column(name = "Loja_Bairro")
    private String bairro;

    @Column(name = "Loja_Municipio")
    private String municipio;

    @Column(name = "Loja_Uf")
    private String uf;

    @Column(name = "Loja_Fone")
    private String foneFixo;

    @Column(name = "Loja_Mi")
    private String manhaInicio;

    @Column(name = "Loja_Mf")
    private String manhaFinal;

    @Column(name = "Loja_Ti")
    private String tardeInicio;

    @Column(name = "Loja_Tf")
    private String tardeFinal;

}
