package br.com.senai.infob.primeiroprojeto.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "corrente")
public class Corrente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="correnteId")
    private int correnteId;

    @Column(name="nome")
    private String nome;

    @Column(name="numconta")
    private String numconta;

    @Column(name="saldo")
    private double saldo;

    @Column(name="senha")
    private String senha;

    public int getCorrenteId() {
        return correnteId;
    }

    public void setCorrenteId(int correnteId) {
        this.correnteId = correnteId;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNumconta() {
        return numconta;
    }

    public void setNumconta(String numconta) {
        this.numconta = numconta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public Corrente(int correnteId, String nome, String numconta, double saldo, String senha) {
        this.correnteId = correnteId;
        this.nome = nome;
        this.numconta = numconta;
        this.saldo = saldo;
        this.senha = senha;
    }

    public Corrente() {
    }

}
