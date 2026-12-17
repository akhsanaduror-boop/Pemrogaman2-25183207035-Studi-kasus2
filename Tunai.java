/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADVAN
 */
public class Tunai implements Pembayaran {
    @Override
    public void bayar(int jumlah) {
        System.out.println("Pembayaran tunai sebesar Rp" + jumlah + " berhasil.");
    }
}
