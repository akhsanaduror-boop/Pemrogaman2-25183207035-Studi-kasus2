/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADVAN
 */
public class EWallet implements Pembayaran {
    @Override
    public void bayar(int jumlah) {
        System.out.println("Pembayaran e-wallet sebesar Rp" + jumlah + " berhasil.");
    }
}
