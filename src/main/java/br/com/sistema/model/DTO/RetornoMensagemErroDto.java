package br.com.sistema.model.DTO;

import lombok.Data;
import org.springframework.http.HttpStatus;

@Data
public class RetornoMensagemErroDto {
    private String titulo;
    private HttpStatus status;
    private Integer codigo;
    private String mensagem;
}
