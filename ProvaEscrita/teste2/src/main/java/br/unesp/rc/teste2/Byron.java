/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.unesp.rc.teste2;

/**
 *
 * @author muril
 */
public class Byron implements InterfaceHealer,InterfaceMarksman{
    private int healPerAtt;
    private int healPerSP;
    private int healPerGad;
    
    private float range;
    private int damage;

    public Byron() {
    }

    public Byron(int healPerAtt, int healPerSP, int healPerGad, float range, int damage) {
        this.healPerAtt = healPerAtt;
        this.healPerSP = healPerSP;
        this.healPerGad = healPerGad;
        this.range = range;
        this.damage = damage;
    }

    public int getHealPerAtt() {
        return healPerAtt;
    }

    public void setHealPerAtt(int healPerAtt) {
        this.healPerAtt = healPerAtt;
    }

    public int getHealPerSP() {
        return healPerSP;
    }

    public void setHealPerSP(int healPerSP) {
        this.healPerSP = healPerSP;
    }

    public int getHealPerGad() {
        return healPerGad;
    }

    public void setHealPerGad(int healPerGad) {
        this.healPerGad = healPerGad;
    }

    public float getRange() {
        return range;
    }

    public void setRange(float range) {
        this.range = range;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    @Override
    public double HealIncreasedBy10(int heal) {
        return (heal*1.1);
    }

    @Override
    public double DamageIncreasedBy10(int damage) {
        return (damage*1.1);
    }
    
    
    
}
