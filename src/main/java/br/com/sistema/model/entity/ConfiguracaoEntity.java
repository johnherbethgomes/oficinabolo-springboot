package br.com.sistema.model.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity(name="tbconfiguracao")
@Data
public class ConfiguracaoEntity {
    @Id
    // Mysql : GenerationType.IDENTITY | PostgreSql : GenerationType.IDENTITY
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Configuracao_Codigo")
    private Integer id;

    @Column(name = "Configuracao_NomeInstituicao")
    private String nome;

    @Column(name = "Configuracao_Endereco")
    private String endereco;

    @Column(name = "Configuracao_Municipio")
    private String municipio;

    @Column(name = "Configuracao_Uf")
    private String uf;

    @Column(name = "Configuracao_EnderecoEletronico")
    private String email;

    @Column(name = "Configuracao_NomeSistema")
    private String nomeSistema;

    @Column(name = "Configuracao_Sigla")
    private String sigla;

}
