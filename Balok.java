/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latPolimorfisme;

public class Balok extends BangunRuang {
    // Encapsulation
//    private int luasPermukaan, volume = 0;
    
    @Override
    public void setLuasPermukaan(int p, int l, int t) {
        luasPermukaan = (2 * ((p * t) + (p * l) + (l * t)));
        System.out.println("\nLuas Permukaan");
        System.out.println("Lp = 2.((p.l) + (p.t) + (l.t))");
        System.out.println("Lp = 2 x (("+ p +" x "+ l +") + ("+ p +" x "+ t +") + ("+ l +" x "+ t +"))");
        System.out.println("Lp = "+ getLuasPermukaan() +" cm^2");
    }
    @Override
    public void setVolume(int p, int l, int t) {
        volume = (p * l * t);
        System.out.println("Volume");
        System.out.println("V = p.l.t");
        System.out.println("V = "+ p +" x "+ l +" x "+ t);
        System.out.println("V = "+ getVolume() +" cm^3");
    }
    @Override
    public int getLuasPermukaan() {
        return luasPermukaan;
    }
    
    // Overloading
    public int getLuasPermukaan(int p, int l, int t) {
        luasPermukaan = (2 * ((p * t) + (p * l) + (l * t)));
        return luasPermukaan;
    }
    
    @Override
    public int getVolume() {
        return volume;
    }
    
    // Overloading
    public int getVolume(int p, int l, int t) {
        volume = (p * l * t);
        return volume;
    }
}
