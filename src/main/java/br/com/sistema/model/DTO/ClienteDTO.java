package br.com.sistema.model.DTO;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ClienteDTO {
    private Integer id;
    private String nome;
    private String endereco;
    private String complemento;
    private String numero;
    private String bairro;
    private String cidade;
    private String uf;
    private String fone;
    private String celular;
    private String cep;
    private String email;
    private LocalDate dataNascimento;
    private String salgado;
    private String internet;
    private String cpf;
    private String pedidoEspecial;

}
