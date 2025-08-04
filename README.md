# Kafka Dərsləri Tətbiqi

Bu tətbiq Spring Boot və Apache Kafka istifadə edərək sadə bir mesajlaşma sisteminin nümayişidir.

## Tətbiqin Arxitekturası

Tətbiq aşağıdakı komponentlərdən ibarətdir:

- **Kafka Producer:** Mesajları Kafka mövzusuna göndərmək üçün məsuliyyət daşıyır.
- **Kafka Consumer:** Mesajları Kafka mövzusundan qəbul etmək üçün məsuliyyət daşıyır.
- **Message Controller:** Mesajları göndərmək üçün REST API endpointini təmin edir.
- **Message:** Göndərilən və qəbul edilən mesajların strukturunu təyin edir.

## Tətbiqin İşə Salınması

Tətbiqi işə salmaq üçün aşağıdakı addımları izləyin:

1. Docker və Docker Compose-u quraşdırın.
2. Layihənin kök qovluğunda `docker-compose up -d` əmrini işə salın.
3. Tətbiqi `gradle bootRun` əmri ilə işə salın.

## Test Etmə

Tətbiqi test etmək üçün aşağıdakı `curl` əmrindən istifadə edə bilərsiniz:

```bash
curl -X POST -H "Content-Type: application/json" -d '{"sender":"test","content":"test"}' http://localhost:8080/api/v1/messages
```
