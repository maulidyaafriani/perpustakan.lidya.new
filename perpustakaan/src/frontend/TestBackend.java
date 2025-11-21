package frontend;

import backend.*;

public class TestBackend {
    public static void main(String[] args) {
        testKategori();
        testAnggota();
        testBuku();
    }

    public static void testKategori() {
        System.out.println("=== TEST CRUD KATEGORI ===");
        
        // Test 1: Insert data baru
        System.out.println("\n1. TEST INSERT:");
        Kategori kat1 = new Kategori("Novel", "Koleksi buku novel");
        Kategori kat2 = new Kategori("Referensi", "Buku referensi ilmiah");
        Kategori kat3 = new Kategori("Komik", "Komik anak-anak");
        
        kat1.save();
        kat2.save();
        kat3.save();
        
        // Test 2: Get by ID
        System.out.println("\n2. TEST GET BY ID:");
        Kategori katTest = new Kategori().getById(kat1.getIdkategori());
        System.out.println("Data ditemukan: " + katTest.getNama() + " - " + katTest.getKeterangan());
        
        // Test 3: Update data
        System.out.println("\n3. TEST UPDATE:");
        kat2.setKeterangan("Koleksi buku referensi ilmiah terbaru");
        kat2.save();
        
        // Test 4: Get All data
        System.out.println("\n4. TEST GET ALL:");
        for(Kategori k : new Kategori().getAll()) {
            System.out.println("ID: " + k.getIdkategori() + " | Nama: " + k.getNama() + " | Ket: " + k.getKeterangan());
        }
        
        // Test 5: Search data
        System.out.println("\n5. TEST SEARCH:");
        for(Kategori k : new Kategori().search("novel")) {
            System.out.println("Hasil search: " + k.getNama() + " - " + k.getKeterangan());
        }
        
        // Test 6: Delete data
        System.out.println("\n6. TEST DELETE:");
        kat3.delete();
        
        // Tampilkan data akhir
        System.out.println("\n7. DATA AKHIR KATEGORI:");
        for(Kategori k : new Kategori().getAll()) {
            System.out.println("ID: " + k.getIdkategori() + " | Nama: " + k.getNama() + " | Ket: " + k.getKeterangan());
        }
        
        System.out.println("=== SELESAI TEST KATEGORI ===\n");
    }

    public static void testAnggota() {
        System.out.println("=== TEST CRUD ANGGOTA ===");
        
        // Test 1: Insert data baru
        System.out.println("\n1. TEST INSERT ANGGOTA:");
        Anggota ang1 = new Anggota("Budi Santoso", "Jl. Merdeka No. 123", "08123456789");
        Anggota ang2 = new Anggota("Sari Dewi", "Jl. Sudirman No. 45", "08567890123");
        Anggota ang3 = new Anggota("Ahmad Fauzi", "Jl. Gatot Subroto No. 67", "08789012345");
        
        ang1.save();
        ang2.save();
        ang3.save();
        
        // Test 2: Get by ID
        System.out.println("\n2. TEST GET BY ID ANGGOTA:");
        Anggota angTest = new Anggota().getById(ang1.getIdanggota());
        System.out.println("Data ditemukan: " + angTest.getNama() + " - " + angTest.getAlamat());
        
        // Test 3: Update data
        System.out.println("\n3. TEST UPDATE ANGGOTA:");
        ang2.setAlamat("Jl. Sudirman No. 45A (Updated)");
        ang2.setTelepon("0856-7890-123");
        ang2.save();
        
        // Test 4: Get All data
        System.out.println("\n4. TEST GET ALL ANGGOTA:");
        for(Anggota a : new Anggota().getAll()) {
            System.out.println("ID: " + a.getIdanggota() + " | Nama: " + a.getNama() + 
                             " | Alamat: " + a.getAlamat() + " | Telp: " + a.getTelepon());
        }
        
        // Test 5: Search data
        System.out.println("\n5. TEST SEARCH ANGGOTA:");
        for(Anggota a : new Anggota().search("budi")) {
            System.out.println("Hasil search: " + a.getNama() + " - " + a.getAlamat());
        }
        
        // Test 6: Delete data
        System.out.println("\n6. TEST DELETE ANGGOTA:");
        ang3.delete();
        
        // Tampilkan data akhir
        System.out.println("\n7. DATA AKHIR ANGGOTA:");
        for(Anggota a : new Anggota().getAll()) {
            System.out.println("ID: " + a.getIdanggota() + " | Nama: " + a.getNama() + 
                             " | Alamat: " + a.getAlamat() + " | Telp: " + a.getTelepon());
        }
        
        System.out.println("=== SELESAI TEST ANGGOTA ===\n");
    }

    public static void testBuku() {
        System.out.println("=== TEST CRUD BUKU ===");
        
        // Test 1: Ambil kategori untuk buku
        System.out.println("\n1. MENGAMBIL DATA KATEGORI:");
        Kategori novel = new Kategori().getById(1); // Ambil kategori Novel
        Kategori referensi = new Kategori().getById(2); // Ambil kategori Referensi
        
        if(novel.getIdkategori() == 0 || referensi.getIdkategori() == 0) {
            System.out.println("ERROR: Kategori tidak ditemukan! Pastikan sudah ada data kategori.");
            return;
        }
        
        System.out.println("Kategori Novel: " + novel.getNama());
        System.out.println("Kategori Referensi: " + referensi.getNama());
        
        // Test 2: Insert data buku baru
        System.out.println("\n2. TEST INSERT BUKU:");
        Buku buku1 = new Buku(novel, "Laskar Pelangi", "Bentang Pustaka", "Andrea Hirata");
        Buku buku2 = new Buku(novel, "Bumi Manusia", "Hasta Mitra", "Pramoedya Ananta Toer");
        Buku buku3 = new Buku(referensi, "Metode Penelitian", "Pustaka Pelajar", "Prof. Dr. Sugiyono");
        
        buku1.save();
        buku2.save();
        buku3.save();
        
        // Test 3: Get by ID
        System.out.println("\n3. TEST GET BY ID BUKU:");
        Buku bukuTest = new Buku().getById(buku1.getIdbuku());
        System.out.println("Data ditemukan: " + bukuTest.getJudul() + " - " + bukuTest.getPenulis());
        
        // Test 4: Update data
        System.out.println("\n4. TEST UPDATE BUKU:");
        buku2.setJudul("Bumi Manusia (Edisi Baru)");
        buku2.setPenerbit("Lentera Dipantara");
        buku2.save();
        
        // Test 5: Get All data
        System.out.println("\n5. TEST GET ALL BUKU:");
        for(Buku b : new Buku().getAll()) {
            System.out.println("ID: " + b.getIdbuku() + 
                             " | Kategori: " + b.getKategori().getNama() +
                             " | Judul: " + b.getJudul() + 
                             " | Penulis: " + b.getPenulis() +
                             " | Penerbit: " + b.getPenerbit());
        }
        
        // Test 6: Search data
        System.out.println("\n6. TEST SEARCH BUKU:");
        for(Buku b : new Buku().search("pelangi")) {
            System.out.println("Hasil search: " + b.getJudul() + " - " + b.getPenulis());
        }
        
        // Test 7: Delete data
        System.out.println("\n7. TEST DELETE BUKU:");
        buku3.delete();
        
        // Tampilkan data akhir
        System.out.println("\n8. DATA AKHIR BUKU:");
        for(Buku b : new Buku().getAll()) {
            System.out.println("ID: " + b.getIdbuku() + 
                             " | Kategori: " + b.getKategori().getNama() +
                             " | Judul: " + b.getJudul() + 
                             " | Penulis: " + b.getPenulis() +
                             " | Penerbit: " + b.getPenerbit());
        }
        
        System.out.println("=== SELESAI TEST BUKU ===\n");
    }
}