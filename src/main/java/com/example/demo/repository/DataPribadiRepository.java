package com.example.demo.repository;

import com.example.demo.entity.DataPribadi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DataPribadiRepository extends JpaRepository<DataPribadi, Long> {
    // Custom query untuk fitur Search (Berdasarkan NIK atau Nama)
    List<DataPribadi> findByNikOrNamaLengkapContainingIgnoreCase(Long nik, String namaLengkap);
}