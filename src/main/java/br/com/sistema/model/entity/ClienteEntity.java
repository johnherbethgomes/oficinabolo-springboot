package br.com.sistema.model.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.time.LocalDate;

@Entity(name = "tbcliente")
@Data
public class ClienteEntity {
    // Tabela Alterada
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    @Column(name = "Cliente_Codigo")
    private Integer id;

    @Column(name = "Cliente_Nome")
    @NotEmpty(message = "Campo Nome obrigatório")
    private String nome;

    @Column(name = "Cliente_Endereco")
    @NotEmpty(message = "Campo Endereço obrigatório")
    private String endereco;

    @Column(name = "Cliente_Complemento")
    private String complemento;

    @Column(name = "Cliente_Numero")
    private String numero;

    @Column(name = "Cliente_Bairro")
    private String bairro;

    @Column(name = "Cliente_Cidade")
    private String cidade;

    @Column(name = "Cliente_Uf")
    private String uf;

    @Column(name = "Cliente_Fone")
    private String fone;

    @Column(name = "Cliente_Celular")
    private String celular;

    @Column(name = "Cliente_Cep")
    private String cep;

    @Column(name = "Cliente_Email")
    private String email;

    @Column(name = "Cliente_Nascimento")
    private LocalDate dataNascimento;

    @Column(name = "Cliente_Salgado")
    private String salgado;

    @Column(name = "Cliente_Internet")
    private String internet;

    @Column(name = "Cliente_Cpf")
    private String cpf;

    @Column(name = "Cliente_PEspecial")
    private String pedidoEspecial;

}
