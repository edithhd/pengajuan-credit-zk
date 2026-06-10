package com.fif.model;

import java.util.List;

public interface PengajuanKreditService {
    List<PengajuanKredit> getAllData();
    List<PengajuanKredit> searchByNama(String keyword);
    void tambahPengajuan(PengajuanKredit pengajuanKredit);
}
