/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.circuitorlc2;

/**
 *
 * @author franc
 */
public class Circuito {
    Resistenza r;
    Induttanza l;
    Capacità c;
    Generatore v;
    
    public double calcolaFris(Induttanza l, Capacità c){
        double fris, pg;
        pg = Math.PI;
        
        fris = 1/(2 * pg *Math.sqrt(l.valore * c.valore));
        
        return fris;
    }
    
    public double  calcolaCorr(Resistenza r, Induttanza l, Capacità c, Generatore v){
        double xl, xc, i, pg;
        pg = Math.PI;
        
        xl = ( 2 * pg * v.frequenza * l.valore);
        xc = 1/ (2 * pg * v.frequenza * c.valore);
        
        i = v.valore/ (Math.sqrt((r.valore * r.valore)+ ((xl-xc) * (xl-xc))));
        
        return i;
    }
}
