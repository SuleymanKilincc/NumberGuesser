// Gerekli olan kütüphaneleri "import" ediyoruz (içeri alıyoruz)
import java.util.Random;
import java.util.Scanner;

public class SayıTahmin {
    public static void main(String[] args) {

        // 1. ADIM: Bilgisayarın rastgele bir sayı tutması
        
        // Random sınıfından yeni bir nesne oluşturuyoruz
        Random random = new Random();
        
        // 1-100 arası bir sayı tutturuyoruz.
        // random.nextInt(100) -> 0'dan 99'a kadar bir sayı verir.
        // Biz +1 ekleyerek bunu 1'den 100'e kadar olan bir aralığa çeviriyoruz.
        int tutulanSayi = random.nextInt(100) + 1;
        
        // 2. ADIM: Gerekli değişkenleri ve Scanner'ı hazırlama
        
        // Kullanıcıdan tahmin almak için Scanner nesnesi
        Scanner scanner = new Scanner(System.in);
        
        int kullaniciTahmini = 0; // Başlangıçta kullanıcının tahmini 0 olsun
        int denemeSayisi = 0;     // Kaç deneme yaptığını saymak için sayaç
        
        System.out.println("1-100 arasında bir sayı tuttum. Haydi, tahmin et!");

        // 3. ADIM: Tahmin döngüsü (while döngüsü)
        
        // Kullanıcının tahmini, tutulan sayıya eşit olmadığı sürece
        // bu döngü çalışmaya devam edecek.
        while (kullaniciTahmini != tutulanSayi) {
            
            // Kullanıcıdan bir tahmin istiyoruz
            System.out.print("Tahmininiz: ");
            kullaniciTahmini = scanner.nextInt();
            
            // Her tahminden sonra deneme sayısını 1 artırıyoruz
            denemeSayisi++;
            
            // 4. ADIM: Tahmini kontrol etme (if / else if)
            
            if (kullaniciTahmini == tutulanSayi) {
                // EĞER BİLDİYSE:
                System.out.println("Tebrikler! Doğru bildiniz!");
                System.out.println(denemeSayisi + " denemede buldunuz.");
            } else if (kullaniciTahmini > tutulanSayi) {
                // EĞER SAYI BÜYÜKSE:
                System.out.println("Daha küçük bir sayı girin.");
            } else {
                // EĞER SAYI KÜÇÜKSE: (Başka ihtimal kalmadığı için 'else' yeterli)
                System.out.println("Daha büyük bir sayı girin.");
            }
            
        } // 'while' döngüsü burada biter (eğer sayı bilinirse)
        
        // Scanner'ı kapatmayı unutmuyoruz
        scanner.close();
    }
}