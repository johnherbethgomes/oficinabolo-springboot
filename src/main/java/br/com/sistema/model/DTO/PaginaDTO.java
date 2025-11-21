package br.com.sistema.model.DTO;

import lombok.Data;

@Data
public class PaginaDTO {
    private Integer id;
    private String descricao;
    private String situacao;
    private Integer menuId;
    private Integer ordem;

}
