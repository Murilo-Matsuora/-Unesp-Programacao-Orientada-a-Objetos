/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.unesp.rc.librarysystem2.repository;

import br.unesp.rc.librarysystem2.model.Client;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author muril
 */
public class ClientRepository {
    private static List<Client> clients = new ArrayList<>();

    public ClientRepository() {
    }
    
    public void add(Client client) {
        clients.add(client);
    }
    
    public void print() {
        for (Client c : clients) {
            System.out.println(c.toString());
        }
    }
    
    public List<Client> getClientList(){
        return clients;
    }
}
