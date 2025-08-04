# Apache Kafka Dərsi

## Apache Kafka Nədir?

Apache Kafka, real zamanlı məlumat axınlarını emal etmək üçün istifadə olunan paylanmış bir platformadır. Kafka, yüksək performanslı, dayanıqlı və genişlənə bilən bir sistemdir.

## Kafka-nın Əsas Komponentləri

- **Producer:** Mesajları Kafka mövzularına (topics) göndərən tətbiqlərdir.
- **Consumer:** Mesajları Kafka mövzularından oxuyan tətbiqlərdir.
- **Topic:** Mesajların saxlandığı bir kateqoriyadır. Mövzular bir və ya daha çox partition-a bölünə bilər.
- **Partition:** Mövzunun bir hissəsidir. Hər bir partition sıralanmış və dəyişdirilə bilməyən bir mesajlar ardıcıllığıdır.
- **Broker:** Kafka klasterini təşkil edən serverlərdir. Hər bir broker bir və ya daha çox partition-u saxlayır.
- **Zookeeper:** Kafka klasterinin vəziyyətini idarə etmək üçün istifadə olunur.

## Kafka-nın Üstünlükləri

- **Yüksək Performans:** Kafka, saniyədə milyonlarla mesajı emal edə bilir.
- **Dayanıqlılıq:** Mesajlar diskdə saxlandığı üçün etibarlıdır.
- **Genişlənəbilirlik:** Kafka klasterinə asanlıqla yeni brokerlər əlavə etmək olar.
- **Real Zamanlı Emal:** Kafka, məlumatları real zamanda emal etməyə imkan verir.
