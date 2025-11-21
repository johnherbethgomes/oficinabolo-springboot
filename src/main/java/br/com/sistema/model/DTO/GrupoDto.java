package br.com.sistema.model.DTO;

import lombok.Data;

import java.time.LocalDate;

@Data
public class GrupoDto {
    private Integer id;
    private String nome;
    private String situacao;
    private LocalDate dataCadastro;
}
