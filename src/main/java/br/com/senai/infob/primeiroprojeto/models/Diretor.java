package br.com.senai.infob.primeiroprojeto.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "diretor")
public class Diretor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="diretorId")
    private int diretorId;

    @Column(name="nome")
    private String nome;

    @Column(name="cpf")
    private String cpf;

    @Column(name="setor")
    private String setor;

    @Column(name="telefone")
    private String telefone;

    public int getDiretorId() {
        return diretorId;
    }

    public void setDiretorId(int diretorId) {
        this.diretorId = diretorId;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Diretor() {
    }

    public Diretor(String cpf, int diretorId, String nome, String setor, String telefone) {
        this.cpf = cpf;
        this.diretorId = diretorId;
        this.nome = nome;
        this.setor = setor;
        this.telefone = telefone;
    }

}
