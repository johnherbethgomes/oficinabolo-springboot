package br.com.sistema.model.DTO;

import lombok.Data;

@Data
public class MenuDto {

    private Integer id;
    private String nome;
    private String descricao;
    private Integer ordem;

}
