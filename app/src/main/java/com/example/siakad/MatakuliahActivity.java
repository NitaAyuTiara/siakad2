package com.example.siakad;
public class MatakuliahActivity {
    private String kodeMk;
    private String namaMk;
    private String sks;
    private String kelas;
    private String jadwal;
    private String dosenPengampu;

    public MatakuliahActivity(String kodeMk, String namaMk, String sks, String kelas, String jadwal, String dosenPengampu) {
        this.kodeMk = kodeMk;
        this.namaMk = namaMk;
        this.sks = sks;
        this.kelas = kelas;
        this.jadwal = jadwal;
        this.dosenPengampu = dosenPengampu;
    }

    public String getKodeMk() {
        return kodeMk;
    }

    public String getNamaMk() {
        return namaMk;
    }

    public String getSks() {
        return sks;
    }

    public String getKelas() {
        return kelas;
    }

    public String getJadwal() {
        return jadwal;
    }

    public String getDosenPengampu() {
        return dosenPengampu;
    }
}