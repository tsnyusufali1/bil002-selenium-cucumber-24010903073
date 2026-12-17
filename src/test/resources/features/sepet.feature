Feature: Sepet ve Oturum Yönetimi
  Giriş yapmış kullanıcı sepete ürün ekleyip çıkarabilmeli ve çıkış yapabilmeli

  Scenario: Ürün sepete eklenir
    Given kullanıcı standart hesapla giriş yapmıştır
    When kullanıcı sırt çantasını sepete ekler
    Then sepet rozeti "1" göstermeli

  Scenario: Ürün sepetten çıkarılır
    Given kullanıcı standart hesapla giriş yapmıştır
    When kullanıcı sırt çantasını sepete ekler
    And kullanıcı sırt çantasını sepetten çıkarır
    Then sepet rozeti boş olmalı

  Scenario: Kullanıcı güvenli çıkış yapar
    Given kullanıcı standart hesapla giriş yapmıştır
    When kullanıcı çıkış yapar
    Then giriş ekranına dönülmeli
