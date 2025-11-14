/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.unesp.rc.teste3;

/**
 *
 * @author muril
 */
public class Main {
    public static void main(String[] args) {
        EmailSender Es = new EmailSender();
        Es.sendMessage("Olá! Meu caro amigo...");
        NotificationService NS1 = new NotificationService(Es);
        NS1.sendNotification("Agora, já é outra!");
        
        
        SMSSender Ss = new SMSSender();
        NotificationService NS2 = new NotificationService(Es);
        NS2.sendNotification("Deve estar em SMS");
    }
}
