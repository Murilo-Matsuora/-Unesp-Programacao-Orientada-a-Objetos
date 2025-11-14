/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package br.unesp.rc.teste2;

/**
 *
 * @author muril
 */
public class Teste2 {

    public static void main(String[] args) {
        Byron b = new Byron(760, 0, 2160, 11, 2520);
        double dam10 = b.DamageIncreasedBy10(b.getDamage());
        double heal10 = b.HealIncreasedBy10(b.getHealPerAtt());
        
        System.out.println("dam10: "+dam10+" | heal10: "+heal10);
    }
}
