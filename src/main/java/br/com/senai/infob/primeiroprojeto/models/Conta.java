package br.com.senai.infob.primeiroprojeto.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "conta")
public class Conta {
    //lista de atributos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private int id;

    @Column(name="cpf")
    private String cpf;

    @Column(name="num_conta")
    private String numConta;

    @Column(name="tipo_conta")
    private String tipoConta;

    @Column(name="saldo")
    private double saldo;

    @Column(name="nome")
    private String nome;
    
    @Column(name="agencia")
    private String agencia;

    @Column(name="senha")
    private String senha;

    public Conta() {
    }

    public Conta(String agencia, String cpf, int id, String nome, String numConta, double saldo, String senha, String tipoConta) {
        this.agencia = agencia;
        this.cpf = cpf;
        this.id = id;
        this.nome = nome;
        this.numConta = numConta;
        this.saldo = saldo;
        this.senha = senha;
        this.tipoConta = tipoConta;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNumConta() {
        return numConta;
    }

    public void setNumConta(String numConta) {
        this.numConta = numConta;
    }

    public String getTipoConta() {
        return tipoConta;
    }

    public void setTipoConta(String tipoConta) {
        this.tipoConta = tipoConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getAgencia() {
        return agencia;
    }

    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

}
