package com.iqbal.branching.function;

public class MahasiswaTidakLulus {
    public static void main(String[] args) {
        int nialiMahasiswa = 50;
        int kehadiranMahsiswa = 50;

        if (nialiMahasiswa < 60 || kehadiranMahsiswa < 75) {
            System.out.println("Tidak Lulus");
        }
    }
}
