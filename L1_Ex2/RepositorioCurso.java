/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.unesp.rc.exercicio02.repositorio;

import br.unesp.rc.exercicio02.modelo.Curso;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author aluno
 */
public class RepositorioCurso {

    private List<Curso> cursos = new ArrayList<>();

    public RepositorioCurso() {
    }

    public void adicionar(Curso curso) {
        /*this.*/
        cursos.add(curso);
    }

    public void listarTodos() {
        for (Curso c : /*this.*/ cursos) {
            System.out.println(c);
        }
    }

    public void panoramaCursos() {
        for (Curso c : cursos) {
            System.out.println("A relação candidato vaga do curso " + c.getNomeCurso() + " é: " + c.relacaoCandidatoVaga()+"\nA porcentagem de candidatas do sexo feminino do curso " + c.getNomeCurso() + " é: " + c.porcentagemFeminina());
        }
    }

}
