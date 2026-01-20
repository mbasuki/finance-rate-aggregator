/////Finance IDR Rate Aggregator/////

Aplikasi Spring Boot REST API untuk mengagregasi data keuangan (mata uang IDR) dari Frankfurter Public API. Aplikasi ini dirancang dengan pola arsitektur tertentu untuk memastikan skalabilitas dan pemisahan tanggung jawab yang jelas.

/////Personalization//////
- GitHub Username: mbasuki
- Spread Calculation:
Sum of Unicode/ASCII values: 748 (m=109, b=98, a=97, s=115, u=117, k=107, i=105)
Spread Factor Formula: (Sum % 1000) / 100000.0
Final Spread Factor: 0.00748


/////Setup & Run Instructions/////
Prerequisites
Java 17 or higher
Maven (included in STS)
Spring Tools Suite (STS) or IntelliJ IDEA

/////How to Run/////
1. Clone the repository (atau buka proyek di STS).
2. Import project sebagai "Existing Maven Project".
3. Pastikan file src/main/resources/application.yml terkonfigurasi dengan benar.
4. Via STS: Klik kanan pada project > Run As > Spring Boot App.
5. Via Command Line:
mvn clean installmvn spring-boot:run

Aplikasi akan berjalan di port 8080. Saat startup, DataInitializerRunner akan otomatis mengambil data dari API dan menyimpannya di memori sebelum menerima request.

/////How to Run Tests/////
Untuk menjalankan unit test dan integration test, gunakan perintah Maven berikut di terminal atau melalui STS (Run As > Maven Test):

mvn test
Pastikan semua test "Passed" sebelum melakukan commit.
Endpoint Usage
API ini mengekspos satu endpoint polymorphic untuk tiga tipe data.

A. Latest IDR Rates (Dengan Kalkulasi Spread)
Mendapatkan kurs IDR terbaru terhadap mata uang lain beserta field kustom usdBuySpreadIdr.


curl localhost:8080/api/finance/data/latest_idr_rates
Hasil test 1

{"base":"IDR","date":"2026-01-19","rates":{"AUD":8.8E-5,"BRL":3.2E-4,"CAD":8.2E-5,"CHF":4.7E-5,"CNY":4.1E-4,"CZK":0.00123,"DKK":3.8E-4,"EUR":5.1E-5,"GBP":4.4E-5,"HKD":4.6E-4,"HUF":0.01956,"ILS":1.9E-4,"INR":0.00535,"ISK":0.00741,"JPY":0.0093,"KRW":0.08679,"MXN":0.00104,"MYR":2.4E-4,"NOK":5.9E-4,"NZD":1.0E-4,"PHP":0.0035,"PLN":2.1E-4,"RON":2.6E-4,"SEK":5.4E-4,"SGD":7.6E-5,"THB":0.00184,"TRY":0.00255,"USD":5.9E-5,"ZAR":9.7E-4},"usdBuySpreadIdr":17075.932203389828}

1.  GitHub username=mbasuki

2. Hitung jumlah ASCII/Unicode value:
748
(Detail: m=109, b=98, a=97, s=115, u=117, k=107, i=105. Total: 109+98+97+115+117+107+105 = 748)

3. Rumus Spread Factor (Hasil Perhitungan):
0.00748
(Detail perhitungan: (748 % 1000) / 100000.0 = 748 / 100000.0 = 0.00748)

4. Final Formula:
USD_BuySpread_IDR = (1 / Rate_USD) * (1 + SpreadFactor)
(Contoh  (1 / 0.000059) * (1 + 0.00748) = 17075.93)

saya taruh dikode src/main/java/com/example/finance/strategy/LatestIdrRatesStrategy.java

dikode dibawah ini
 private Double calculateSpread(Double rateUsd) {
        int sum = githubUsername.chars().sum();   //nomor 2
        double spreadFactor = (sum % 1000) / 100000.0; //nomor 3
        if (rateUsd == null || rateUsd == 0) return 0.0; //nomor 4
        return (1 / rateUsd) * (1 + spreadFactor);
    }



B. Historical IDR-USD Data
Mendapatkan kurs IDR ke USD untuk rentang waktu tertentu.

curl localhost:8080/api/finance/data/historical_idr_usd
Hasil test 2


{"end_date":"2024-01-05","rates":{"2023-12-29":{"USD":6.5E-5},"2024-01-02":{"USD":6.4E-5},"2024-01-03":{"USD":6.4E-5},"2024-01-04":{"USD":6.4E-5},"2024-01-05":{"USD":6.4E-5}},"start_date":"2023-12-29"}

C. Supported Currencies
Mendapatkan daftar seluruh kode mata uang yang didukung API.

curl localhost:8080/api/finance/data/supported_currencies
Hasil test 2

{"AUD":"Australian Dollar","BRL":"Brazilian Real","CAD":"Canadian Dollar","CHF":"Swiss Franc","CNY":"Chinese Renminbi Yuan","CZK":"Czech Koruna","DKK":"Danish Krone","EUR":"Euro","GBP":"British Pound","HKD":"Hong Kong Dollar","HUF":"Hungarian Forint","IDR":"Indonesian Rupiah","ILS":"Israeli New Sheqel","INR":"Indian Rupee","ISK":"Icelandic Króna","JPY":"Japanese Yen","KRW":"South Korean Won","MXN":"Mexican Peso","MYR":"Malaysian Ringgit","NOK":"Norwegian Krone","NZD":"New Zealand Dollar","PHP":"Philippine Peso","PLN":"Polish Złoty","RON":"Romanian Leu","SEK":"Swedish Krona","SGD":"Singapore Dollar","THB":"Thai Baht","TRY":"Turkish Lira","USD":"United States Dollar","ZAR":"South African Rand"}

/////Architectural Rationale/////
Berikut adalah penjelasan mengapa arsitektur tertentu dipilih untuk implementasi ini:

1. Polymorphism Justification (Strategy Pattern)
Kami menggunakan Strategy Pattern untuk menangani tiga tipe sumber daya (latest, historical, currencies) alih-alih menggunakan blok kondisional (switch atau if/else) di dalam Service atau Controller.

Kelebihan: Pola ini menerapkan prinsip Open/Closed. Menambahkan tipe data baru (misalnya crypto_rates) hanya mensyaratkan pembuatan class Strategy baru dan meregistrasikannya sebagai Bean Spring. Kita tidak perlu mengubah kode Controller atau logika yang sudah ada. Ini meningkatkan maintainability dan mengurangi risiko regresi bug.
2. Client Factory (FactoryBean)
Klien eksternal (WebClient) dibuat menggunakan implementasi kustom dari FactoryBean<T>.

Kelebihan: FactoryBean memberikan kontrol yang lebih terperinci terhadap pembuatan objek yang kompleks dibandingkan @Bean standar. Dalam kasus ini, FactoryBean memisahkan logika inisialisasi (mengambil base URL dari konfigurasi, mengatur timeout, builder pattern) dari konfigurasi bean yang sebenarnya. Ini membuat kode lebih modular dan memudahkan pengujian (mocking) di masa depan jika konfigurasi klien menjadi lebih rumit.
3. Startup Runner Choice (ApplicationRunner)
Data dimuat ke memori saat startup menggunakan ApplicationRunner.

Kelebihan: Kami memilih ApplicationRunner daripada @PostConstruct karena siklus hidup Spring yang lebih stabil. @PostConstruct dieksekusi saat bean diinisialisasi, yang mungkin terjadi sebelum seluruh konteks aplikasi siap, menyebabkan potensi masalah jika dependensi lain belum tersedia. ApplicationRunner memberikan callback terpisah setelah konteks sepenuhnya dimuat (context refreshed), memastikan koneksi jaringan aman dilakukan dan aplikasi siap menerima traffic segera setelah data selesai diunduh.


