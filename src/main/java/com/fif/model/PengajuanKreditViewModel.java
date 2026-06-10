package com.fif.model;

import org.zkoss.bind.annotation.Command;
import org.zkoss.bind.annotation.Init;
import org.zkoss.bind.annotation.NotifyChange;
import org.zkoss.zk.ui.Executions;
import org.zkoss.zkplus.spring.SpringUtil;
import org.zkoss.zk.ui.select.annotation.VariableResolver;
import org.zkoss.zk.ui.select.annotation.WireVariable;
import org.zkoss.zul.ListModelList;

import java.util.List;

@VariableResolver(org.zkoss.zkplus.spring.DelegatingVariableResolver.class)
public class PengajuanKreditViewModel {

    @WireVariable
    private PengajuanKreditRepository repository;

    private PengajuanKredit pengajuanKredit = new PengajuanKredit();

    private ListModelList<PengajuanKredit> daftarPengajuan =
            new ListModelList<>();
    private String keyword;

    @Init
    public void init() {

        Object bean = SpringUtil.getBean("pengajuanKreditRepository");

        System.out.println(bean);

        repository = (PengajuanKreditRepository) bean;

        daftarPengajuan.clear();
        daftarPengajuan.addAll(repository.findAll());
    }

    @Command
    @NotifyChange("daftarPengajuan")
    public void search() {
        daftarPengajuan.clear();

        if (keyword == null || keyword.trim().isEmpty()) {
            daftarPengajuan.addAll(repository.findAll());
            return;
        }

        String keywordClean = keyword.trim();
        List<PengajuanKredit> hasilPencarian = repository.findByNamaLengkapContainingIgnoreCase(keywordClean);
        daftarPengajuan.addAll(hasilPencarian);
    }

    @Command
    public void save() {

        System.out.println("SAVE CLICKED");
        System.out.println(pengajuanKredit.getNamaLengkap());
        System.out.println(pengajuanKredit.getNoTelepon());
        System.out.println(pengajuanKredit.getTujuan());
        System.out.println(pengajuanKredit.getNamaLengkap());

        repository.save(pengajuanKredit);

        Executions.sendRedirect("pengajuan-credit.zul");
    }

    @Command
    public void addNew() {
        Executions.sendRedirect("step1.zul");
    }

    @Command
    public void back() {
        Executions.sendRedirect("pengajuan-credit.zul");
    }

    // --- Getter & Setter ---

    public PengajuanKredit getPengajuanKredit() {
        return pengajuanKredit;
    }

    public void setPengajuanKredit(PengajuanKredit pengajuanKredit) {
        this.pengajuanKredit = pengajuanKredit;
    }

    public ListModelList<PengajuanKredit> getDaftarPengajuan() {
        return daftarPengajuan;
    }

    public void setDaftarPengajuan(ListModelList<PengajuanKredit> daftarPengajuan) {
        this.daftarPengajuan = daftarPengajuan;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }
}