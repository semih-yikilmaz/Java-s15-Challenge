#  Java OOP Design

### Proje Kurulumu

Projeyi öncelikle forklayın ve clone edin.
Daha sonra projeyi IntellijIDEA kullanarak açınız. README.md dosyasını dikkatli bir şekilde okuyarak istenenleri yapmaya çalışın.
Proje sayımız ilerledikçe proje yönetimimizi kolaylaştırmak adına projelerimizi belli klasör kalıplarında saklamak işimizi kolaylaştırmak adına iyi bir alışkanlıktır.
Örnek bir Lokasyon: Workintech/Sprint_1/Etud.

### Hedeflerimiz:

### Library System

 * ![](challenge1.png)
 * Bir kütüphane sistemi modelimiz mevcut.
 * Bu modeli programlamak istiyoruz. Nesne Tabanlı bir uygulama geliştirmek zorundayız.
 * Tamamen özgür bir şekilde istediğiniz türde bir dizayn yapabilirsiniz.
 * Öğrendiğimiz konuları uygulamak hedeflenmektedir.
 * Amacımız bir Kütüphane Otomasyonu dizayn etmek. Ekteki Sınıfları ve aralarındaki ilişkileri kurarak bu sistemi nasıl dizayn edebiliriz?
 * Kendi eklemek istediğiniz özellikleri eklemekten asla çekinmeyiniz.

### Sistemde mutlaka Olmasını İstediklerimiz Nelerdir?

* Bütün projeniz object oriented design kullanılarak tasarlanmalı ve kodlanmalı.
* Sınıflarınız arasındaki tüm hiyaraşik yapıyı çizili bir biçimde göstermelisiniz.
* Projenizde anlamlı paketler oluşturmalı be paketlemeye dikkat etmelisiniz.
* Oluşturduğunuz tüm sınıflar Encapsulation kurallarına uygun yazılmalı.
* Composition uygulaması mutlaka olmalı.
* En az bir tane Inheritance ilişkisi kurmalısınız.
* En az bir tane Abstract class ya da Interface tanımlayarak bunları implements/extends eden sınıflarınız olmalı.
* Projenizde polymorphism uygulamaları olmalı ve yazdığınız metodlar olabildiğince esnek çalışmalı.
* Sisteminizde en az bir list ve bir adet set veri yapısı kullanmalısınız ve anlamlı bir problemi çözüyor olmalı.
* Veri saklamak için mapleri kullanmalısınız.
* Minimum 10 sınıfınız olmalı ve bunların arasındaki ilişkiyi düzgün bir şekilde tanımlamalısınız.

### Sistemde Minimum Neler Yapılabilmelidir?
Bütün sistemi bir konsol uygulaması olarak dizayn etmelisiniz.(Scanner sınıfı kullanılabilir)
* Sisteme yeni kitap eklenebilir.
* Sistemden id, isim veya yazar bilgisine göre bir kitap seçilebilir
* Sistemde var olan bir kitabın bilgileri güncellenebilir.
* Sistemde var olan bir kitap silinebilir.
* Sistemde var olan bir kategorideki tüm kitaplar listelenebilir.
* Sistemde var olan bir yazarın tüm kitapları listelenebilir
* Bir kullanıcı sistemde eğer kitap kütüphanede varsa ve başkası tarafından alınmadıysa bir kitabı ödünç alabilir. Bu durum yaşanırsa hangi kitabın hangi kullanıcıda olduğunun bilgisi tutulmalıdır.
* Aynı şekilde kullanıcı kitap geri teslimde edebilir.
* Sistemden bir kitap alındığında kitabı alan kullanıcıya bir fatura kesilmelidir. Kitabı geri iade ettiğinde kullanıcıya ücreti geri iade edilmelidir.
* Kullanıcıların 5 kitap limiti olmalı ve bu kitap limitine ulaştıklarında daha fazla kitap alamamalılar.  


---

## Geliştirilen Kütüphane Otomasyonu

Java 17 ve nesne yönelimli programlama prensipleri
kullanılarak geliştirilmiş konsol tabanlı bir
kütüphane yönetim sistemidir.

### Kullanılan Teknolojiler ve Konseptler

- Java 17
- Object-Oriented Programming (OOP)
- Encapsulation
- Inheritance
- Abstraction
- Polymorphism
- Composition
- Java Collections (List, Set, Map)
- Enum
- LocalDate
- BigDecimal
- Scanner

### Proje Yapısı

```text
com.workintech.library
├── enums
│   ├── AcademicTitle
│   └── BookStatus
├── model
│   ├── Person
│   ├── Author
│   ├── Reader
│   ├── Student
│   ├── Faculty
│   ├── Librarian
│   ├── Book
│   ├── Category
│   ├── Library
│   ├── Loan
│   └── Invoice
├── service
│   ├── BookService
│   ├── LoanService
│   └── InvoiceService
└── Main.java
```

### Sistem Özellikleri

- Kitap ekleme, güncelleme ve silme
- ID ve kitap ismine göre arama
- Yazar ve kategoriye göre kitap listeleme
- Kitap ödünç alma ve iade etme
- Kitap durumunun ve ödünç geçmişinin takibi
- Kullanıcı türüne göre kitap limiti kontrolü
- Gecikme cezası hesaplama
- Otomatik fatura oluşturma
- Fatura ödeme
- Tekrarlanan kayıt ve işlem kontrolleri

### Kütüphane Kuralları

| Kural | Student | Faculty |
| --- | --- | --- |
| Maksimum kitap limiti | 5 | 10 |
| Ödünç alma süresi | 15 gün | 30 gün |
| Günlük gecikme cezası | 5 TL | 5 TL |

### Tasarım Kararları

Orijinal kütüphane modeli referans alınarak
aşağıdaki tasarım kararları uygulanmıştır:

- Model ve service katmanları birbirinden ayrılmıştır.
- Öğrenci ve akademisyenler için farklı kitap limitleri
  ve ödünç alma süreleri belirlenmiştir.
- Ödünç alma sırasında ücret tahsilatı ve iade sırasında
  geri ödeme yerine gecikme cezasına dayalı bir
  faturalandırma sistemi geliştirilmiştir.
- Kitap kategorileri dinamik olarak tanımlanabilmektedir.
- Parasal hesaplamalarda BigDecimal kullanılmıştır.
- Veriler Java Collections kullanılarak bellekte
  saklanmaktadır.

### Projeyi Çalıştırma

1. Repository'yi clone edin.
2. Projeyi IntelliJ IDEA ile açın.
3. Project SDK olarak Java 17 seçin.
4. Main.java sınıfını çalıştırın.
5. Konsol menüsünden yapmak istediğiniz işlemi seçin.

Sistem, örnek kitaplar, yazarlar, okuyucular ve
gecikme cezası sistemini göstermek için örnek bir
gecikmiş ödünç kaydı ile başlatılmaktadır.

### UML Class Diagram

Geliştirilen sistemin güncel sınıf diyagramı:

![Library UML Diagram](library-uml.png)
