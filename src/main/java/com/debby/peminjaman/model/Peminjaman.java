package com.debby.peminjaman.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Peminjaman {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long anggotaId;
    private Long bukuId;
    private String tanggal_pinjam;
    private String tanggal_kembali;

    public String getAnggotaId() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public String getBukuId() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}