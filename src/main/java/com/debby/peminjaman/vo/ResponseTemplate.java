package com.debby.peminjaman.vo;

import com.debby.peminjaman.model.Peminjaman;

public class ResponseTemplate {
    Peminjaman peminjaman;
    Anggota anggota;
    Buku buku;

    public ResponseTemplate() {
    }

    public ResponseTemplate(Peminjaman peminjaman, Anggota anggota, Buku buku) {
        this.peminjaman = peminjaman;
        this.anggota = anggota;
        this.buku = buku;
    }

    public Peminjaman getPeminjaman() {
        return peminjaman;
    }

    public Anggota getAnggota() {
        return anggota;
    }

    public Buku getBuku() {
        return buku;
    }

    public void setPeminjaman(Peminjaman peminjaman) {
        this.peminjaman = peminjaman;
    }

    public void setAnggota(Anggota anggota) {
        this.anggota = anggota;
    }

    public void setBuku(Buku buku) {
        this.buku = buku;
    }
}
