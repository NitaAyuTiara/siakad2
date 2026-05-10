package com.example.siakad;

public class NilaiMataKuliah {
    private String kodeMk;
    private String namaMk;
    private String sks;
    private String kelas;
    private String nilaiUts;
    private String nilaiAkhir;

    public NilaiMataKuliah(String kodeMk, String namaMk, String sks, String kelas, String nilaiUts, String nilaiAkhir) {
        this.kodeMk = kodeMk;
        this.namaMk = namaMk;
        this.sks = sks;
        this.kelas = kelas;
        this.nilaiUts = nilaiUts;
        this.nilaiAkhir = nilaiAkhir;
    }

    public String getKodeMk() {
        return kodeMk;
    }

    public void setKodeMk(String kodeMk) {
        this.kodeMk = kodeMk;
    }

    public String getNamaMk() {
        return namaMk;
    }

    public void setNamaMk(String namaMk) {
        this.namaMk = namaMk;
    }

    public String getSks() {
        return sks;
    }

    public void setSks(String sks) {
        this.sks = sks;
    }

    public String getKelas() {
        return kelas;
    }

    public void setKelas(String kelas) {
        this.kelas = kelas;
    }

    public String getNilaiUts() {
        return nilaiUts;
    }

    public void setNilaiUts(String nilaiUts) {
        this.nilaiUts = nilaiUts;
    }

    public String getNilaiAkhir() {
        return nilaiAkhir;
    }

    public void setNilaiAkhir(String nilaiAkhir) {
        this.nilaiAkhir = nilaiAkhir;
    }
}