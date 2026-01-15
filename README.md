# SmartLibraryPlus - ORM Tabanlı Kütüphane Sistemi

**Ad – Soyad:** Musa Sefa Yurdakul
**Öğrenci Numarası:** 20230108042
**GitHub Repository Linki:** https://github.com/MusaYurdakul/SmartLibraryPlus

## Proje Hakkında
Bu proje, Java ve Hibernate ORM kullanılarak geliştirilmiş bir konsol tabanlı kütüphane otomasyon sistemidir. Veritabanı olarak SQLite kullanılmıştır.

## Kullanılan Teknolojiler
- Java 17+
- Hibernate ORM 6.4.0
- SQLite JDBC
- Maven

## Özellikler
1. **Kitap İşlemleri:** Ekleme, Listeleme, Durum takibi (AVAILABLE/BORROWED).
2. **Öğrenci İşlemleri:** Ekleme, Listeleme.
3. **Ödünç İşlemleri:**
    - Kitap ödünç verme (Stok kontrolü yapılır).
    - Kitap iade alma (Tarih güncellenir).
    - Geçmiş ve aktif ödünçleri listeleme.

## Kurulum ve Çalıştırma
1. Projeyi klonlayın veya indirin.
2. Maven bağımlılıklarını indirin (`mvn clean install`).
3. `src/main/java/app/Main.java` dosyasını çalıştırın.
4. Program otomatik olarak `smartlibrary.db` dosyasını oluşturacaktır.

## Veritabanı Yapısı
- **Books:** Kitap bilgilerini tutar.
- **Students:** Öğrenci bilgilerini tutar.
- **Loans:** Hangi öğrencinin hangi kitabı ne zaman aldığını tutar.