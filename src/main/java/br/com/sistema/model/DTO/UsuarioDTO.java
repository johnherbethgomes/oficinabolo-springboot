package br.com.sistema.model.DTO;

import lombok.Data;

@Data
public class UsuarioDTO {
    private Integer id;
    private String login;
    private String nome;
    private String senha;
    private String situacao;
    private Integer grupoId;
    private String incluir;
    private String alterar;
    private String excluir;
    private String role;
}
