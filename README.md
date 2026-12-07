# Portföy Takip (Android APK projesi)

Portföy, borç ve zekat takibi. Tek sayfalık web uygulaması (`www/index.html`) Capacitor ile Android uygulamasına çevrilir.
APK'yı GitHub kendisi derler, bilgisayarınıza Android Studio kurmanız gerekmez.

## İlk kurulum

1. GitHub'da **özel (private)** yeni bir depo açın (örn. `zekat-takip`). Depo mutlaka private olmalı, çünkü imza anahtarı bu projenin içinde duruyor.
2. Bu klasörün içindekileri depoya yükleyin. Gizli klasör (`.github`) web arayüzünden yüklemede kaybolabildiği için komut satırı önerilir:

   ```
   git init -b main
   git add .
   git commit -m "ilk sürüm"
   git remote add origin https://github.com/KULLANICI_ADINIZ/zekat-takip.git
   git push -u origin main
   ```

3. GitHub'da depoya girin, **Actions** sekmesinde **APK derle** çalışmasını açın. Yaklaşık 5-10 dakika sürer.
4. Çalışma bitince sayfanın altındaki **Artifacts** bölümünden **Portfoy-Takip-APK** dosyasını indirin. Zip içinden `app-release.apk` çıkar.
5. APK'yı telefona aktarın ve kurun. Telefon "bilinmeyen kaynaklardan kurulum" izni isteyebilir, Play Protect uyarısında "yine de yükle" deyin.
6. Uygulamayı ilk açışınızda 4 haneli PIN belirleyin. **Ayarlar** sekmesinden parmak izini açabilirsiniz.

## Güncelleme

`www/index.html` dosyasını yeni sürümle değiştirip `git push` yapın. GitHub yeni APK'yı derler. APK her zaman aynı anahtarla imzalandığı için eskisinin üstüne kurulur, verileriniz silinmez. Sürüm numarası her derlemede otomatik artar.

## Önemli notlar

- **Yedek alın:** Uygulamada Ayarlar → "Yedeği kopyala" ile tüm verinizi kopyalayıp bir not uygulamasında saklayın. Uygulamayı silerseniz veya PIN'i unutursanız veri ancak yedekten geri yüklenir. PIN sıfırlama yoktur.
- **Ekran görüntüsü:** Güvenlik için uygulama içinde ekran görüntüsü alınamaz ve son uygulamalar ekranında içerik görünmez. Kapatmak isterseniz `android/app/src/main/java/com/zekat/takip/MainActivity.java` içindeki `getWindow().setFlags(...)` satırının başına `//` koyup push yapın.
- **İmza anahtarı:** `android/app/zekat.keystore` dosyasını silmeyin ve depoyu herkese açık yapmayın. Başka bir depoya taşırsanız bu dosyayı da taşıyın, yoksa yeni APK eskisinin üstüne kurulmaz.
- **Hisse fiyatı ve kurlar:** APK içinde yerel HTTP kullanıldığı için tarayıcıdaki CORS engeli yoktur, hisse fiyatları otomatik gelmesi beklenir. Gelmezse Kurlar sayfasındaki durum satırındaki yazıyı not edin.
- **Derleme hata verirse:** Actions sayfasında kırmızı adıma tıklayıp hata metnini kopyalayın.
