/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADVAN
 */
public class Main {
    public static void main(String[] args) {
        Pembayaran tunai = new Tunai();
        Pembayaran eWallet = new EWallet();

        tunai.bayar(15000);
        eWallet.bayar(20000);
    }
}