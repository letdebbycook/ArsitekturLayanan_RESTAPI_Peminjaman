package com.debby.peminjaman.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.debby.peminjaman.model.Peminjaman;
import com.debby.peminjaman.repository.PeminjamanRepository;
import com.debby.peminjaman.vo.Buku;
import com.debby.peminjaman.vo.Anggota;
import com.debby.peminjaman.vo.ResponseTemplate;

@Service

public class PeminjamanService {
    @Autowired
    private PeminjamanRepository peminjamanRepository;

    @Autowired
    private RestTemplate restTemplate;

    public List<Peminjaman> getAllPeminjaman() {
        return peminjamanRepository.findAll();
    }

    public Peminjaman getPeminjamanById(Long id) {
        return peminjamanRepository.findById(id).orElse(null);
    }

    public Peminjaman createPeminjaman(Peminjaman peminjaman) {
        return peminjamanRepository.save(peminjaman);
    }

    public void deletePeminjaman(Long id) {
        peminjamanRepository.deleteById(id);
    }
    public List<ResponseTemplate> getPeminjamanWithAnggotaById(Long id){
        List<ResponseTemplate> responseList = new ArrayList<>();
        Peminjaman peminjaman = getPeminjamanById(id);
        Anggota anggota = restTemplate.getForObject("http://localhost:8084/api/anggota/"
                + peminjaman.getAnggotaId(), Anggota.class);
        Buku buku = restTemplate.getForObject("http://localhost:8085/api/buku/"
                + peminjaman.getBukuId(), Buku.class);
        ResponseTemplate vo = new ResponseTemplate();
        vo.setPeminjaman(peminjaman);
        vo.setAnggota(anggota);
        vo.setBuku(buku);
        responseList.add(vo);
        return responseList;
    }

}