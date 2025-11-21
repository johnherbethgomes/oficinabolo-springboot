package br.com.sistema.exceptions;

import br.com.sistema.model.DTO.RetornoMensagemErroDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class FiltroExcecoes  extends ResponseEntityExceptionHandler {
    @ExceptionHandler(RegistroNaoEncontradoException.class)
    private ResponseEntity<RetornoMensagemErroDto> refistroNaoEncontrado(RegistroNaoEncontradoException exception){
        RetornoMensagemErroDto retorno = new RetornoMensagemErroDto();
        retorno.setTitulo("Validação de Dados");
        retorno.setStatus(HttpStatus.NOT_FOUND);
        retorno.setCodigo(HttpStatus.NOT_FOUND.value());
        retorno.setMensagem(exception.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(retorno);
    }
    @ExceptionHandler(InformacaoJaCadastradaException.class)
    private ResponseEntity<RetornoMensagemErroDto> informacaoJaCadastrada(InformacaoJaCadastradaException exception){
        RetornoMensagemErroDto retorno = new RetornoMensagemErroDto();
        retorno.setTitulo("Validação de Dados");
        retorno.setStatus(HttpStatus.FOUND);
        retorno.setCodigo(HttpStatus.FOUND.value());
        retorno.setMensagem(exception.getMessage());

        return ResponseEntity.status(HttpStatus.FOUND).body(retorno);
    }
    @ExceptionHandler(CampoInvalidoException.class)
    private ResponseEntity<RetornoMensagemErroDto> refistroNaoEncontrado(CampoInvalidoException exception){
        RetornoMensagemErroDto retorno = new RetornoMensagemErroDto();
        retorno.setMensagem(exception.getMessage());
        retorno.setTitulo("Validação de Campo");
        retorno.setStatus(HttpStatus.BAD_REQUEST);
        retorno.setCodigo(HttpStatus.BAD_REQUEST.value());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(retorno);
    }
    @ExceptionHandler(RuntimeException.class)
    private ResponseEntity<RetornoMensagemErroDto> errosGenericos(RuntimeException exception){
        RetornoMensagemErroDto retorno = new RetornoMensagemErroDto();
        retorno.setTitulo("Erro");
        retorno.setStatus(HttpStatus.BAD_REQUEST);
        retorno.setCodigo(HttpStatus.BAD_REQUEST.value());

        retorno.setMensagem(exception.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(retorno);
    }
}
