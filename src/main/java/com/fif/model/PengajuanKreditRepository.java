package com.fif.model;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface PengajuanKreditRepository extends JpaRepository<PengajuanKredit, String> {
    List<PengajuanKredit> findAll();
    List<PengajuanKredit> findByNamaLengkapContainingIgnoreCase(String namaLengkap);
}
