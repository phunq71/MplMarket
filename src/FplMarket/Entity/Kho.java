/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FplMarket.Entity;

/**
 *
 * @author Lenovo
 */
public class Kho {
    private String maKho;
    private String moTa;

    public Kho() {
    }

    public Kho(String maKho, String moTa) {
        this.maKho = maKho;
        this.moTa = moTa;
    }

    public String getMaKho() {
        return maKho;
    }

    public void setMaKho(String maKho) {
        this.maKho = maKho;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }
}
