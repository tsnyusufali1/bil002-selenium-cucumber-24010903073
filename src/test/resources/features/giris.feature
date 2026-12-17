Feature: Kullanıcı Giriş Akışı
  Kullanıcı geçerli bilgilerle sisteme giriş yapabilmeli, geçersiz bilgilerde hata mesajı görmeli

  Scenario: Geçerli kullanıcı başarıyla giriş yapar
    Given kullanıcı giriş sayfasındadır
    When kullanıcı "standard_user" ve "secret_sauce" bilgileriyle giriş yapar
    Then ürünler sayfası görüntülenmeli

  Scenario Outline: Geçersiz giriş bilgileri reddedilir
    Given kullanıcı giriş sayfasındadır
    When kullanıcı "<kullanici>" ve "<sifre>" bilgileriyle giriş yapar
    Then hata mesajı "<mesaj>" içermeli

    Examples:
      | kullanici       | sifre        | mesaj                                 |
      | locked_out_user | secret_sauce | Sorry, this user has been locked out. |
      | standard_user   | yanlis_sifre | Username and password do not match    |
      |                 | secret_sauce | Username is required                  |
