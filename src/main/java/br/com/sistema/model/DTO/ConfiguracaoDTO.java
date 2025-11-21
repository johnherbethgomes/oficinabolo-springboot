package br.com.sistema.model.DTO;

import lombok.Data;

@Data
public class ConfiguracaoDTO {
    private Integer id;
    private String nome;
    private String endereco;
    private String municipio;
    private String uf;
    private String email;
    private String nomeSistema;
    private String sigla;
}
