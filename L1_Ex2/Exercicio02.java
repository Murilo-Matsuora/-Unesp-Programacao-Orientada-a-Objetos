/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package br.unesp.rc.exercicio02.demo;

import br.unesp.rc.exercicio02.modelo.Curso;
import br.unesp.rc.exercicio02.repositorio.RepositorioCurso;

/**
 *
 * @author aluno
 */
public class Exercicio02 {

    public static void main(String[] args) {
        Curso c1 = new Curso("BCC", 1, 30, 50, 20);
        Curso c2 = new Curso("Geografia", 2, 30, 20, 30);
        Curso c3 = new Curso("Geologia", 3, 30, 40, 40);
        Curso c4 = new Curso("Pedagogia", 4, 30, 10, 50);
        Curso c5 = new Curso("Biologia", 5, 30, 20, 40);
        
        RepositorioCurso repCurso = new RepositorioCurso();
        repCurso.adicionar(c1);
        repCurso.adicionar(c2);
        repCurso.adicionar(c3);
        repCurso.adicionar(c4);
        repCurso.adicionar(c5);
        
        repCurso.listarTodos();
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        repCurso.panoramaCursos();
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
    }
}
