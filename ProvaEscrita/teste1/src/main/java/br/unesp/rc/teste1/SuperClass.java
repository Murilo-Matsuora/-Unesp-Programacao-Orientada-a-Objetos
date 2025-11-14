/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.unesp.rc.teste1;

/**
 *
 * @author muril
 */
public abstract class SuperClass {
    protected String nome = gerador();
    protected int idade = 10;

    public SuperClass() {
    }

//    public SuperClass(String nome, int idade) {
//        this.nome = gerador();
//        this.idade = idade;
//    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    @Override
    public String toString() {
        return "SuperClass{" + "nome=" + nome + ", idade=" + idade + '}';
    }
    
    private String gerador(){
        StringBuilder sb = new StringBuilder();
        //System.out.println(nome);
        sb.setLength(20);
        for(int i=0; i<10; i++){
            sb.setCharAt(i, (char) (65+i));
        }
        String nome = new String(sb);
        
        
        return nome;
    }
}
