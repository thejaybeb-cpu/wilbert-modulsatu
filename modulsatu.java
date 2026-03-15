import java.util.ArrayList;

public class modulsatu {
    class Penulis {
        String nama;

        Penulis(String nama) {
            this.nama = nama;
        }
    }

    class Buku {
        String judul;
        int tahun;
        Kategori kategori;
        ArrayList<Penulis> penulisList = new ArrayList<>();

        Buku(String judul, int tahun, Kategori kategori) {
            this.judul = judul;
            this.tahun = tahun;
            this.kategori = kategori;
        }
        void tambahPenulis(Penulis p) {
            penulisList.add(p);
        }
        void tampilkan() {
            System.out.println("Judul     : " + judul);
            System.out.println("Tahun     : " + tahun);

            System.out.print("Penulis   : ");
            for (int i = 0; i < penulisList.size(); i++) {
                System.out.print(penulisList.get(i).nama);
                if (i < penulisList.size() - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
            System.out.println("Kategori  : " + kategori.nama);
            System.out.println("--------------------------");
        }
    }

    class Kategori {
        String nama;
        ArrayList<Buku> bukuList = new ArrayList<>();
        Kategori(String nama) {
            this.nama = nama;
        }
        void tambahBuku(Buku b) {
            bukuList.add(b);
        }
        void tampilkanBuku() {
            System.out.println("\n=== KATEGORI " + nama.toUpperCase() + " ===");
            for (Buku b : bukuList) {
                b.tampilkan();
            }
        }
    }

    public static void main(String[] args) {

        modulsatu p = new modulsatu();


        Kategori teknologi = p.new Kategori("Teknologi");
        Kategori filsafat = p.new Kategori("Filsafat");
        Kategori sejarah = p.new Kategori("Sejarah");
        Kategori agama = p.new Kategori("Agama");
        Kategori psikologi = p.new Kategori("Psikologi");
        Kategori politik = p.new Kategori("Politik");
        Kategori fiksi = p.new Kategori("Fiksi");

        //TEKNOLOGI
        Buku b1 = p.new Buku("Pemrograman Jawa", 2020, teknologi);
        b1.tambahPenulis(p.new Penulis("Budi"));
        teknologi.tambahBuku(b1);

        Buku b2 = p.new Buku("AI Dasar", 2021, teknologi);
        b2.tambahPenulis(p.new Penulis("Andi"));
        teknologi.tambahBuku(b2);

        Buku b3 = p.new Buku("Jaringan Komputer", 2019, teknologi);
        b3.tambahPenulis(p.new Penulis("Siti"));
        teknologi.tambahBuku(b3);

        Buku b4 = p.new Buku("Database Modern", 2018, teknologi);
        b4.tambahPenulis(p.new Penulis("Doni"));
        b4.tambahPenulis(p.new Penulis("Dayandra"));
        teknologi.tambahBuku(b4);

        Buku b5 = p.new Buku("Linux Vs Windows", 2022, teknologi);
        b5.tambahPenulis(p.new Penulis("Hendra"));
        b5.tambahPenulis(p.new Penulis("Tuko"));
        teknologi.tambahBuku(b5);

        //FILSAFAT
        Buku f1 = p.new Buku("Pengantar Filsafat", 2010, filsafat);
        f1.tambahPenulis(p.new Penulis("Albert"));
        filsafat.tambahBuku(f1);

        Buku f2 = p.new Buku("Logika Dasar", 2012, filsafat);
        f2.tambahPenulis(p.new Penulis("Imanuel"));
        filsafat.tambahBuku(f2);

        Buku f3 = p.new Buku("Etika Dalam Bernapas", 2011, filsafat);
        f3.tambahPenulis(p.new Penulis("Gordonus"));
        filsafat.tambahBuku(f3);

        Buku f4 = p.new Buku("Pemikiran Era Majapahit", 2013, filsafat);
        f4.tambahPenulis(p.new Penulis("Riko"));
        f4.tambahPenulis(p.new Penulis("Saru"));
        filsafat.tambahBuku(f4);

        Buku f5 = p.new Buku("Sejarah Filsafat", 2014, filsafat);
        f5.tambahPenulis(p.new Penulis("Johanes"));
        f5.tambahPenulis(p.new Penulis("Adventura"));
        filsafat.tambahBuku(f5);

        //SEJARAH
        Buku s1 = p.new Buku("Sejarah Dunia", 2005, sejarah);
        s1.tambahPenulis(p.new Penulis("Darmawan"));
        sejarah.tambahBuku(s1);

        Buku s2 = p.new Buku("Perang Dunia III", 2006, sejarah);
        s2.tambahPenulis(p.new Penulis("Michelle"));
        sejarah.tambahBuku(s2);

        Buku s3 = p.new Buku("Kerajaan Sunda", 2007, sejarah);
        s3.tambahPenulis(p.new Penulis("Rani"));
        sejarah.tambahBuku(s3);

        Buku s4 = p.new Buku("Sejarah Modern", 2008, sejarah);
        s4.tambahPenulis(p.new Penulis("Gita"));
        s4.tambahPenulis(p.new Penulis("Amelius"));
        sejarah.tambahBuku(s4);

        Buku s5 = p.new Buku("Bangkitnya Bangsa Asia", 2009, sejarah);
        s5.tambahPenulis(p.new Penulis("Hartono"));
        s5.tambahPenulis(p.new Penulis("Bankai"));
        sejarah.tambahBuku(s5);

        //AGAMA
        Buku a1 = p.new Buku("Ajaran Agape", 2001, agama);
        a1.tambahPenulis(p.new Penulis("Setiawan"));
        agama.tambahBuku(a1);

        Buku a2 = p.new Buku("Makna Beribadah", 2002, agama);
        a2.tambahPenulis(p.new Penulis("Ratna"));
        agama.tambahBuku(a2);

        Buku a3 = p.new Buku("Doa Bapa Kami", 2003, agama);
        a3.tambahPenulis(p.new Penulis("Yosef"));
        agama.tambahBuku(a3);

        Buku a4 = p.new Buku("Kehidupan yang Kekal", 2004, agama);
        a4.tambahPenulis(p.new Penulis("Citra"));
        a4.tambahPenulis(p.new Penulis("Ramadani"));
        agama.tambahBuku(a4);

        Buku a5 = p.new Buku("Sejarah Alkitab", 2005, agama);
        a5.tambahPenulis(p.new Penulis("Gilang"));
        a5.tambahPenulis(p.new Penulis("Eduardo"));
        agama.tambahBuku(a5);


        //PSIKOLOGI
        Buku p1 = p.new Buku("Psikologi Mahasigma", 2010, psikologi);
        p1.tambahPenulis(p.new Penulis("Helmi"));
        psikologi.tambahBuku(p1);

        Buku p2 = p.new Buku("Mindset Alpha Male", 2012, psikologi);
        p2.tambahPenulis(p.new Penulis("Erwin"));
        psikologi.tambahBuku(p2);

        Buku p3 = p.new Buku("Perilaku Manusiawi", 2013, psikologi);
        p3.tambahPenulis(p.new Penulis("Hana"));
        psikologi.tambahBuku(p3);

        Buku p4 = p.new Buku("Kesehatan Mental Pada Mahasiswa FILKOM", 2014, psikologi);
        p4.tambahPenulis(p.new Penulis("Dewi"));
        p4.tambahPenulis(p.new Penulis("Dowi"));
        psikologi.tambahBuku(p4);

        Buku p5 = p.new Buku("Perkembangan Anak Manusia", 2011, psikologi);
        p5.tambahPenulis(p.new Penulis("Sherly"));
        p5.tambahPenulis(p.new Penulis("Angelina"));
        psikologi.tambahBuku(p5);

        //POLITIK
        Buku po1 = p.new Buku("Politik Indonesia", 2015, politik);
        po1.tambahPenulis(p.new Penulis("Anton"));
        politik.tambahBuku(po1);

        Buku po2 = p.new Buku("Menyelidiki Rahasia Pemerintah", 2016, politik);
        po2.tambahPenulis(p.new Penulis("Karim"));
        politik.tambahBuku(po2);

        Buku po3 = p.new Buku("Kebijakan DPR", 2017, politik);
        po3.tambahPenulis(p.new Penulis("Elisa"));
        politik.tambahBuku(po3);

        Buku po4 = p.new Buku("Geopolitik Indonesia", 2018, politik);
        po4.tambahPenulis(p.new Penulis("Rendi"));
        po4.tambahPenulis(p.new Penulis("Badang"));
        politik.tambahBuku(po4);

        Buku po5 = p.new Buku("Analisis Menteri Lokal", 2019, politik);
        po5.tambahPenulis(p.new Penulis("Mira"));
        po5.tambahPenulis(p.new Penulis("Rumi"));
        politik.tambahBuku(po5);

        //FIKSI
        Buku fi1 = p.new Buku("Sejarah Kerajaan Ngawi", 2003, fiksi);
        fi1.tambahPenulis(p.new Penulis("Arman"));
        fiksi.tambahBuku(fi1);

        Buku fi2 = p.new Buku("Legenda Hutan Riau", 2004, fiksi);
        fi2.tambahPenulis(p.new Penulis("Cindy"));
        fiksi.tambahBuku(fi2);

        Buku fi3 = p.new Buku("Monyet Hijau dari Banyumas", 2005, fiksi);
        fi3.tambahPenulis(p.new Penulis("Willy"));
        fiksi.tambahBuku(fi3);

        Buku fi4 = p.new Buku("Kota Ajaib di Bawah Tanah", 2006, fiksi);
        fi4.tambahPenulis(p.new Penulis("Diana"));
        fi4.tambahPenulis(p.new Penulis("Pasos"));
        fiksi.tambahBuku(fi4);

        Buku fi5 = p.new Buku("Bangkitnya Manusia Kera", 2007, fiksi);
        fi5.tambahPenulis(p.new Penulis("Revan"));
        fi5.tambahPenulis(p.new Penulis("Nihilus"));
        fiksi.tambahBuku(fi5);


        teknologi.tampilkanBuku();
        filsafat.tampilkanBuku();
        sejarah.tampilkanBuku();
        agama.tampilkanBuku();
        psikologi.tampilkanBuku();
        politik.tampilkanBuku();
        fiksi.tampilkanBuku();
    }
}