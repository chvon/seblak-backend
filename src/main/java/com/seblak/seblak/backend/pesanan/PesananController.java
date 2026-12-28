package com.seblak.seblak.backend.pesanan;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pesanan")
public class PesananController {

    private final PesananService pesananService;

    public PesananController(PesananService pesananService) {
        this.pesananService = pesananService;
    }

    @GetMapping
    public List<Pesanan> getAllPesanan() {
        return pesananService.getAllPesanan();
    }

    @PostMapping
    public ResponseEntity<Pesanan> createPesanan(@RequestBody PesananRequest request) {
        Pesanan saved = pesananService.prosesPesanan(request);
        return ResponseEntity.ok(saved);
    }
}