/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package latPolimorfisme;

/**
 *
 * @author Raika Maulana Dwi P
 */
public class BangunRuang {
    public int luasPermukaan;
    public int volume;
    
    public void setLuasPermukaan(int s) {
        System.out.println("Panjang sisi = " + s +" cm");
    }
    public void setLuasPermukaan(int p, int l, int t) {
        System.out.println("Panjang = " + p +" cm, Lebar = "+ l +", Tinggi = " + t);
    }
    public void setVolume(int s) {
        System.out.println("Panjang sisi = " + s +" cm");
    }
    public void setVolume(int p, int l, int t) {
        System.out.println("Panjang = " + p +" cm, Lebar = "+ l +", Tinggi = " + t);
    }
    public int getLuasPermukaan() {
        return luasPermukaan;
    }
    public int getVolume() {
        return volume;
    }
}
