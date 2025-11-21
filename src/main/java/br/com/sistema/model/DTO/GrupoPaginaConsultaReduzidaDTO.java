package br.com.sistema.model.DTO;

import lombok.Data;

@Data
public class GrupoPaginaConsultaReduzidaDTO {
    private Integer id;
    private Integer grupo;
    private String descricaoGrupo;
    private String situacaoGrupo;
    private Integer pagina;
    private String descricaoPagina;
    private String situacaoPagina;
}
