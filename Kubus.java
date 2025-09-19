/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latPolimorfisme;

public class Kubus extends BangunRuang {
    // Encapsulation
//    private int luasPermukaan, volume = 0;
    
    @Override
    public void setLuasPermukaan(int s) {
        luasPermukaan = (6 * s * s);
        System.out.println("\nLuas Permukaan");
        System.out.println("Lp = 6.s.s");
        System.out.println("Lp = 6 x "+ s +" x "+ s);
        System.out.println("Lp = "+ getLuasPermukaan() +" cm^2");
    }
    @Override
    public void setVolume(int s) {
        volume = (s * s * s);
        System.out.println("Volume");
        System.out.println("V = s^3 = s.s.s");
        System.out.println("V = "+ s +"^3 = "+ s +" x "+ s +" x " + s);
        System.out.println("V = "+ getVolume() +" cm^3");
    }
    @Override
    public int getLuasPermukaan() {
        return luasPermukaan;
    }
    
    // Overloading
    public int getLuasPermukaan(int s) {
        luasPermukaan = (6 * s * s);
        return luasPermukaan;
    }
    
    @Override
    public int getVolume() {
        return volume;
    }
    
    // Overloading
    public int getVolume(int s) {
        volume = (s * s * s);
        return volume;
    }
}
