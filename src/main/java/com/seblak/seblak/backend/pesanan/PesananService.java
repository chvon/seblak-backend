package com.seblak.seblak.backend.pesanan;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PesananService {

    private final PesananRepository pesananRepository;
    private final DetailPesananRepository detailPesananRepository;

    public PesananService(
            PesananRepository pesananRepository,
            DetailPesananRepository detailPesananRepository) {
        this.pesananRepository = pesananRepository;
        this.detailPesananRepository = detailPesananRepository;
    }

    public List<Pesanan> getAllPesanan() {
        return pesananRepository.findAll();
    }

    @Transactional
    public Pesanan prosesPesanan(PesananRequest request) {
        Pesanan pesanan = request.getPesanan();
        if (pesanan.getStatusPesanan() == null || pesanan.getStatusPesanan().isEmpty()) {
            pesanan.setStatusPesanan("DITERIMA");
        }
        Pesanan saved = pesananRepository.save(pesanan);

        List<DetailPesanan> details = request.getDetails();
        if (details != null) {
            for (DetailPesanan detail : details) {
                detail.setIdPesanan(saved.getIdPesanan());
                detailPesananRepository.save(detail);
            }
        }
        return saved;
    }
}