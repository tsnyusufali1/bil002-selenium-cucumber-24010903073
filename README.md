# BIL 002 Kısım 2 — Selenium + Cucumber UI Test Otomasyonu

**Öğrenci:** Yusuf Ali Tosun (24010903073)
**Test Edilen Site:** https://www.saucedemo.com

## Neden bu site?
Ücretsiz, kararlı, CAPTCHA/2FA içermeyen ve resmi demo hesapları sunan bir otomasyon deneme sitesidir.

## Test Edilen Akışlar
1. **Giriş akışı (`giris.feature`):** Geçerli giriş (pozitif) + kilitli kullanıcı, yanlış şifre ve boş kullanıcı adı (`Scenario Outline` — negatif).
2. **Sepet ve çıkış akışı (`sepet.feature`):** Ürünü sepete ekleme, sepetten çıkarma ve menüden çıkış yapma.

## Çalıştırma
```bash
mvn test
```

Headless (tarayıcı penceresi olmadan) çalıştırmak için:
```bash
mvn test -Dheadless=true
```
