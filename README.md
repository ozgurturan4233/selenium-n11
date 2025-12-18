#  n11 E2E Selenium Automation Framework

Bu proje, **n11 e-ticaret senaryoları** için geliştirilmiş,  
**Selenium + TestNG + Java** tabanlı,  
**Excel & Extent Report destekli** uçtan uca (**E2E**) test otomasyon framework’üdür.

Amaç; **okunabilir, ölçeklenebilir ve raporlanabilir** bir test altyapısı oluşturmaktır.

---

##  Kullanılan Teknolojiler

- **Java 17**
- **Selenium 4**
- **TestNG**
- **WebDriverManager**
- **Apache POI** (Excel raporlama)
- **Extent Reports (Spark)** – HTML rapor
- **AspectJ** (`@Step` annotation ile step bazlı loglama)
- 
## Temel Özellikler

### Step Bazlı Otomasyon
- Tüm aksiyonlar **anlamlı step’ler** ile çalışır
- `@Step` annotation sayesinde **tek merkezden** loglanır

### Excel Raporlama
- Her step **Excel’e otomatik yazılır**
- Başarılı step → **Yeşil**
- Hatalı step → **Kırmızı**
- Dinamik step isimleri desteklenir

### Extent HTML Report
- Test bazlı detaylı HTML rapor
- Step → Pass / Fail / Skip
- Hata durumunda stacktrace desteği

## Raporlar:
- /reports/extent-report.html
- src/test/resources/testdata/step-results ... .xlsx

testng.xml üzerinden çalıştırmaya hazır.