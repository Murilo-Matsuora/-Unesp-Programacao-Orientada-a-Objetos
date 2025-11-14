/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.unesp.rc.exercicio02.modelo;

/**
 *
 * @author aluno
 */
public class Curso {

    private String nomeCurso;
    private int codigoCurso;
    private int numeroVagas;
    private int numeroCandidatosMasculino;
    private int numeroCandidatosFeminino;

    public Curso() {
    }

    public Curso(String nomeCurso, int codigoCurso, int numeroVagas, int numeroCandidatosMasculino, int numeroCandidatosFeminino) {
        this.nomeCurso = nomeCurso;
        this.codigoCurso = codigoCurso;
        this.numeroVagas = numeroVagas;
        this.numeroCandidatosMasculino = numeroCandidatosMasculino;
        this.numeroCandidatosFeminino = numeroCandidatosFeminino;
    }

    public String getNomeCurso() {
        return nomeCurso;
    }

    public void setNomeCurso(String nomeCurso) {
        this.nomeCurso = nomeCurso;
    }

    public int getCodigoCurso() {
        return codigoCurso;
    }

    public void setCodigoCurso(int codigoCurso) {
        this.codigoCurso = codigoCurso;
    }

    public int getNumeroVagas() {
        return numeroVagas;
    }

    public void setNumeroVagas(int numeroVagas) {
        this.numeroVagas = numeroVagas;
    }

    public int getNumeroCandidatosMasculino() {
        return numeroCandidatosMasculino;
    }

    public void setNumeroCandidatosMasculino(int numeroCandidatosMasculino) {
        this.numeroCandidatosMasculino = numeroCandidatosMasculino;
    }

    public int getNumeroCandidatosFeminino() {
        return numeroCandidatosFeminino;
    }

    public void setNumeroCandidatosFeminino(int numeroCandidatosFeminino) {
        this.numeroCandidatosFeminino = numeroCandidatosFeminino;
    }

    @Override
    public String toString() {
        return "Nome: " + nomeCurso + ", Código: " + codigoCurso + ", Número de Vagas: " + numeroVagas + ", Candidatos Masculinos: " + numeroCandidatosMasculino + ", Candidatos Femininos: " + numeroCandidatosFeminino;
    }

    public float relacaoCandidatoVaga() {
        float relCandVaga = 0;

        relCandVaga = (float) (numeroCandidatosFeminino + numeroCandidatosMasculino) / numeroVagas;

        return relCandVaga;
    }

    public float porcentagemFeminina() {
        
        float porcentagem = (float) numeroCandidatosFeminino / (numeroCandidatosFeminino + numeroCandidatosMasculino);
        return porcentagem;
    }
    
    public float maiorRelacaoCV(){
        
    }

}
