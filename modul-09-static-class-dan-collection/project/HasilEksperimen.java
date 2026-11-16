package com.week9.Unguided;

public class HasilEksperimen implements Comparable<HasilEksperimen> {
    // Static variable: dipakai bersama oleh semua objek
    private static int jumlahEksperimen = 0;

    private String namaModel;
    private double akurasi;
    private int waktuTraining;

    public HasilEksperimen(String namaModel, double akurasi, int waktuTraining) {
        this.namaModel = namaModel;
        this.akurasi = akurasi;
        this.waktuTraining = waktuTraining;
        jumlahEksperimen++; // bertambah setiap objek baru dibuat
    }

    // Static method untuk mengambil jumlah eksperimen
    public static int getJumlahEksperimen() {
        return jumlahEksperimen;
    }

    public String getNamaModel() {
        return namaModel;
    }

    public double getAkurasi() {
        return akurasi;
    }

    public int getWaktuTraining() {
        return waktuTraining;
    }

    @Override
    public String toString() {
        return "Model=" + namaModel + ", akurasi=" + akurasi + ", waktu=" + waktuTraining + " detik";
    }

    // Urutan default: akurasi dari tertinggi ke terendah
    @Override
    public int compareTo(HasilEksperimen h) {
        return Double.compare(h.akurasi, this.akurasi);
    }
}
