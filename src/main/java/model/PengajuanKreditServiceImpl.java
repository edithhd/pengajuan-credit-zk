package model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

@Service("pengajuanKreditService")
public class PengajuanKreditServiceImpl implements PengajuanKreditService {
    @Autowired
    private PengajuanKreditRepository repository;

    //    private static final List<PengajuanKredit> dataList = new LinkedList<>();
//    private static int lastNo = 5;

//    public PengajuanKreditServiceImpl(){
//        if (!dataList.isEmpty()){
//            return;
//        }
//        dataList.add(new PengajuanKredit(1,
//                "Andi Saputra",
//                "081234567890",
//                new BigDecimal("8500000"),
//                new BigDecimal("1200000"),
//                new BigDecimal("50000000"),
//                "Modal Usaha",
//                "Lancar"));
//
//        dataList.add(new PengajuanKredit(2,
//                "Budi Santoso",
//                "082345678901",
//                new BigDecimal("6000000"),
//                new BigDecimal("750000"),
//                new BigDecimal("30000000"),
//                "Konsumtif",
//                "Menunggak"));
//
//        dataList.add(new PengajuanKredit(3,
//                "Citra Lestari",
//                "083456789012",
//                new BigDecimal("12000000"),
//                new BigDecimal("2000000"),
//                new BigDecimal("100000000"),
//                "Renovasi Rumah",
//                "Lancar"));
//
//        dataList.add(new PengajuanKredit(4,
//                "Dewi Anggraini",
//                "084567890123",
//                new BigDecimal("7500000"),
//                new BigDecimal("900000"),
//                new BigDecimal("40000000"),
//                "Pendidikan",
//                "Tidak Ada Riwayat"));
//
//        dataList.add(new PengajuanKredit(5,
//                "Eko Prasetyo",
//                "085678901234",
//                new BigDecimal("15000000"),
//                new BigDecimal("3000000"),
//                new BigDecimal("150000000"),
//                "Lainnya",
//                "Lancar"));
//
//    }

//    @Override
//    public List<PengajuanKredit> getAllData() {
//        return this.dataList;
//    }

    @Override
    public List<PengajuanKredit> getAllData() {
        return repository.findAll();
    }

    @Override
    public List<PengajuanKredit> searchByNama(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllData();
        }

        List<PengajuanKredit> result = new ArrayList<>();

        for (PengajuanKredit data : getAllData()) {

            if (data.getNamaLengkap()
                    .toLowerCase()
                    .contains(keyword.toLowerCase())) {

                result.add(data);
            }
        }
        return result;
    }

    @Override
    public void tambahPengajuan(PengajuanKredit pengajuanKredit) {
//        pengajuanKredit.setNo(++lastNo);
//        dataList.add(pengajuanKredit);
        repository.save(pengajuanKredit);
    }
}
