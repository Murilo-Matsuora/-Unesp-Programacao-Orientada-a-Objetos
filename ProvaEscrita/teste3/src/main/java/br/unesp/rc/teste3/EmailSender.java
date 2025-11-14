/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.unesp.rc.teste3;

/**
 *
 * @author muril
 */
public class EmailSender implements MessageSender {

    @Override
    public void sendMessage(String message) {
        System.out.println("Enviado:\n"+ message +"\npara e-mail." );
    }
}
