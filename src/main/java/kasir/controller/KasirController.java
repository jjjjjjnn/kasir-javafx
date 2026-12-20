package kasir.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/**
 * KERANGKA CONTROLLER (dibuat Anggota 1 agar FXML bisa dimuat).
 * Isi logika setiap handler adalah tugas Anggota 2.
 * Nama field HARUS sama dengan fx:id di kasir.fxml.
 */
public class KasirController {

    // --- Input pelanggan ---
    @FXML private TextField txtNama;

    // --- Menu (CheckBox) ---
    @FXML private CheckBox cbNasiGoreng;
    @FXML private CheckBox cbMieGoreng;
    @FXML private CheckBox cbBakso;
    @FXML private CheckBox cbEsTeh;

    // --- Jumlah pesanan per menu ---
    @FXML private TextField txtJumlahNasiGoreng;
    @FXML private TextField txtJumlahMieGoreng;
    @FXML private TextField txtJumlahBakso;
    @FXML private TextField txtJumlahEsTeh;

    // --- Tombol ---
    @FXML private Button btnHitung;
    @FXML private Button btnReset;
    @FXML private Button btnKeluar;

    // --- Output ---
    @FXML private Label lblPesan;      // pesan validasi / error
    @FXML private Label lblRingkasan;  // ringkasan menu yang dipilih
    @FXML private Label lblTotal;      // total pembayaran

    @FXML
    private void initialize() {
        // TODO (Anggota 2): setup awal, misalnya nonaktifkan field jumlah
        // sampai CheckBox-nya dicentang.
    }

    @FXML
    private void handleHitung() {
        // TODO (Anggota 2): baca input, validasi, hitung total, tampilkan ringkasan
    }

    @FXML
    private void handleReset() {
        // TODO (Anggota 2): kosongkan input, hapus centang, reset label
    }

    @FXML
    private void handleKeluar() {
        // TODO (Anggota 2): Platform.exit();
    }
}
