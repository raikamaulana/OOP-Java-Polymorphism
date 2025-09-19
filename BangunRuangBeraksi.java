/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latPolimorfisme;

/**
 *
 * @author Raika Maulana Dwi P
 */
public class BangunRuangBeraksi {
    public static void main(String[] args) {
        Balok b = new Balok();
        Kubus k = new Kubus();
        
        System.out.println("LP Balok");
        b.setLuasPermukaan(12, 10, 8);
        b.getLuasPermukaan();
        b.getLuasPermukaan(5, 5, 5);
        System.out.println("Volume Balok");
        b.setVolume(10, 8, 5);
        b.getVolume();
        b.getVolume(5, 6, 7);
               
        System.out.println("LP Kubus");
        k.setLuasPermukaan(5);
        k.getLuasPermukaan();
        k.getLuasPermukaan(8);
        System.out.println("Volume Kubus");
        k.setVolume(10);
        k.getVolume();
        k.getVolume(6);
        
    }
}
