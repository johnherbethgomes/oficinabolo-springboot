package br.com.sistema.model.DTO;

import lombok.Data;

@Data
public class LojaDTO {
    private Integer id;
    private String descricao;
    private String endereco;
    private String numero;
    private String bairro;
    private String municipio;
    private String uf;
    private String foneFixo;
    private String manhaInicio;
    private String manhaFinal;
    private String tardeInicio;
    private String tardeFinal;

}
