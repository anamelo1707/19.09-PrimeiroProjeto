package br.com.senai.infob.primeiroprojeto.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "poupanca")
public class Poupanca {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="poupancaId")
    private int poupancaId;

    @Column(name="nome")
    private String nome;

    @Column(name="saldo")
    private double saldo;

    @Column(name="rendimento")
    private double rendimento;

    @Column(name="senha")
    private String senha;

    public int getPoupancaId() {
        return poupancaId;
    }

    public void setPoupancaId(int poupancaId) {
        this.poupancaId = poupancaId;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getRendimento() {
        return rendimento;
    }

    public void setRendimento(double rendimento) {
        this.rendimento = rendimento;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public Poupanca(int poupancaId, String nome, double saldo, double rendimento, String senha) {
        this.poupancaId = poupancaId;
        this.nome = nome;
        this.saldo = saldo;
        this.rendimento = rendimento;
        this.senha = senha;
    }

}
