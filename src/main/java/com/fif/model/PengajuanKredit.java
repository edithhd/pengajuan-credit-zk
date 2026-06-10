package com.fif.model;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "tablePengajuanKredit")


public class PengajuanKredit {
    @Id
    @GeneratedValue(generator = "prod-generator")
    @GenericGenerator(name = "prod-generator",
            parameters = @Parameter(name = "prefix", value = "prod"),
            strategy = "com.fif.util.MyGenerator")
    @Column(name = "id")
    private String id;
    @Column(name = "namaLengkap", unique = true)
    private String namaLengkap;
    @Column(name = "noTelepon", unique = true)
    private String noTelepon;
    @Column(name = "penghasilanBulanan")
    private BigDecimal penghasilanBulanan;
    @Column(name = "totalCicilan")
    private BigDecimal totalCicilan;
    @Column(name = "plafonDiajukan")
    private BigDecimal plafonDiajukan;
    @Column(name = "tujuan")
    private String tujuan;
    @Column(name = "riwayat")
    private String riwayat;

    public PengajuanKredit() {
    }

    public PengajuanKredit(
            String id,
            String namaLengkap,
            String noTelepon,
            BigDecimal penghasilanBulanan,
            BigDecimal totalCicilan,
            BigDecimal plafonDiajukan,
            String tujuan,
            String riwayat) {

        this.id = id;
        this.namaLengkap = namaLengkap;
        this.noTelepon = noTelepon;
        this.penghasilanBulanan = penghasilanBulanan;
        this.totalCicilan = totalCicilan;
        this.plafonDiajukan = plafonDiajukan;
        this.tujuan = tujuan;
        this.riwayat = riwayat;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public void setNamaLengkap(String namaLengkap) {
        this.namaLengkap = namaLengkap;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public void setNoTelepon(String noTelepon) {
        this.noTelepon = noTelepon;
    }

    public BigDecimal getPenghasilanBulanan() {
        return penghasilanBulanan;
    }

    public void setPenghasilanBulanan(BigDecimal penghasilanBulanan) {
        this.penghasilanBulanan = penghasilanBulanan;
    }

    public BigDecimal getTotalCicilan() {
        return totalCicilan;
    }

    public void setTotalCicilan(BigDecimal totalCicilan) {
        this.totalCicilan = totalCicilan;
    }

    public BigDecimal getPlafonDiajukan() {
        return plafonDiajukan;
    }

    public void setPlafonDiajukan(BigDecimal plafonDiajukan) {
        this.plafonDiajukan = plafonDiajukan;
    }

    public String getTujuan() {
        return tujuan;
    }

    public void setTujuan(String tujuan) {
        this.tujuan = tujuan;
    }

    public String getRiwayat() {
        return riwayat;
    }

    public void setRiwayat(String riwayat) {
        this.riwayat = riwayat;
    }
}
