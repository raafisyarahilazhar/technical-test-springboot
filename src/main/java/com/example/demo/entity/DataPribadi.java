package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "data_pribadi")
public class DataPribadi {

    @Id
    @Column(name = "nik", nullable = false, unique = true)
    private Long nik;

    @Column(name = "nama_lengkap", nullable = false)
    private String namaLengkap;

    @Column(name = "jenis_kelamin")
    private String jenisKelamin;

    @Column(name = "tanggal_lahir")
    private LocalDate tanggalLahir;

    @Column(name = "alamat", columnDefinition = "TEXT")
    private String alamat;

    @Column(name = "negara")
    private String negara;
}