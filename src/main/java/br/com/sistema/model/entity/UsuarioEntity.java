package br.com.sistema.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Table(name = "tbusuario")
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioEntity  {

    @Id
    // Mysql : GenerationType.IDENTITY | PostgreSql : GenerationType.IDENTITY
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Usuario_Codigo")
    private Integer id;

    @Column(name = "Usuario_Login",nullable = false,length = 20, updatable = false, unique = true)
    private String login;

    @NotNull(message = "Campo Nome é obrigatório")
    @Column(name = "Usuario_Nome", nullable = false,length = 50)
    private String nome;


    @NotNull(message = "Campo Situação é obrigatório")
    @Column(name = "Usuario_Situacao", nullable = false)
    private String situacao;

    @ManyToOne
    @JoinColumn(name = "Usuario_Grupo")
    private GrupoEntity grupo;

    @Column(name = "Usuario_Incluir",nullable = false,length = 1)
    private String incluir;

    @Column(name = "Usuario_Alterar",nullable = false,length = 1)
    private String alterar;

    @Column(name = "Usuario_Excluir",nullable = false,length = 1)
    private String excluir;


    @Column(name = "Usuario_Role" )
    private String role;

    @Column(name = "Usuario_Senha")
    private String senha;



}
