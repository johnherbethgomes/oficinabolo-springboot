package br.com.sistema.model.DTO;

import lombok.Data;

@Data
public class GrupoPaginaConsultaDTO {
    private Integer id;
    private GrupoDto grupo;
    private PaginaDTO pagina;
}
