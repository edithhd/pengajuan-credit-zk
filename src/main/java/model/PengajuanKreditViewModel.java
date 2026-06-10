package model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.zkoss.bind.annotation.Command;
import org.zkoss.bind.annotation.Init;
import org.zkoss.bind.annotation.NotifyChange;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zk.ui.select.annotation.VariableResolver;
import org.zkoss.zk.ui.select.annotation.WireVariable;
import org.zkoss.zkplus.spring.SpringUtil;
import org.zkoss.zul.ListModelList;

import java.util.List;
@Component
@VariableResolver(org.zkoss.zkplus.spring.DelegatingVariableResolver.class)
public class PengajuanKreditViewModel {
    private final PengajuanKreditService pengajuanKreditService = (PengajuanKreditService) SpringUtil.getBean("pengajuanKreditService");
    private PengajuanKredit pengajuanKredit;
    private List<PengajuanKredit> daftarPengajuan = new ListModelList<>();
    private String keyword;

    public void setPengajuanKredit(PengajuanKredit pengajuanKredit) {
        this.pengajuanKredit = pengajuanKredit;
    }

    @Init
    public void init() {
        this.pengajuanKredit = new PengajuanKredit();
        search();
//        daftarPengajuan = service.getAllData();
    }

    @Command
    @NotifyChange("daftarPengajuan")
    public void search() {
        List<PengajuanKredit> searchResult;
        if(keyword == null || keyword.trim().isEmpty()) {
//            searchResult = pengajuanKreditRepository.findAll();
//        } else {
//            searchResult = pengajuanKreditRepository.findByNamaLengkapContainingIgnoreCase(keyword);
        }
    }

    public List<PengajuanKredit> getDaftarPengajuan() {
        daftarPengajuan = pengajuanKreditService.getAllData();
        return daftarPengajuan;
    }

    public void setDaftarPengajuan(
            List<PengajuanKredit> daftarPengajuan) {
        this.daftarPengajuan = daftarPengajuan;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    @Command
    public void addNew() {
        Executions.sendRedirect("step1.zul");
    }

    @Command
    public void back() {
        Executions.sendRedirect("pengajuan-credit.zul");
    }

    @Command
    public void save() {
        pengajuanKreditService.tambahPengajuan(pengajuanKredit);
        this.pengajuanKredit = new PengajuanKredit();
        Executions.sendRedirect("pengajuan-credit.zul");
    }



}
