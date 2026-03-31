package com.example.demo.controller;

import com.example.demo.entity.DataPribadi;
import com.example.demo.repository.DataPribadiRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/data-pribadi")
@CrossOrigin(origins = "*") // Mengizinkan akses dari Front-End
public class DataPribadiController {

    @Autowired
    private DataPribadiRepository repository;

    // 1. Get All Data (Bisa untuk Monitoring & Search)
    @GetMapping
    public List<DataPribadi> getAllData(@RequestParam(required = false) Long nik, 
                                        @RequestParam(required = false) String nama) {
        if (nik != null || (nama != null && !nama.isEmpty())) {
            return repository.findByNikOrNamaLengkapContainingIgnoreCase(nik, nama);
        }
        return repository.findAll();
    }

    // 2. Get Data by NIK (Untuk Detail)
    @GetMapping("/{nik}")
    public ResponseEntity<DataPribadi> getDataByNik(@PathVariable Long nik) {
        Optional<DataPribadi> data = repository.findById(nik);
        return data.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // 3. Create Data (Tambah Data Baru)
    @PostMapping
    public DataPribadi createData(@RequestBody DataPribadi dataPribadi) {
        return repository.save(dataPribadi);
    }

    // 4. Update Data (Edit Data Pribadi)
    @PutMapping("/{nik}")
    public ResponseEntity<DataPribadi> updateData(@PathVariable Long nik, @RequestBody DataPribadi dataDetails) {
        Optional<DataPribadi> dataOptional = repository.findById(nik);
        if (dataOptional.isPresent()) {
            DataPribadi data = dataOptional.get();
            data.setNamaLengkap(dataDetails.getNamaLengkap());
            data.setJenisKelamin(dataDetails.getJenisKelamin());
            data.setTanggalLahir(dataDetails.getTanggalLahir());
            data.setAlamat(dataDetails.getAlamat());
            data.setNegara(dataDetails.getNegara());
            return ResponseEntity.ok(repository.save(data));
        }
        return ResponseEntity.notFound().build();
    }

    // 5. Delete Data (Hapus Data)
    @DeleteMapping("/{nik}")
    public ResponseEntity<Void> deleteData(@PathVariable Long nik) {
        if (repository.existsById(nik)) {
            repository.deleteById(nik);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}