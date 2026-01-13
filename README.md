# City Units – Alpha & Beta Services

## 📌 Översikt
Detta projekt består av två Spring Boot-tjänster:

- **Alpha** – REST API som hanterar stadens enheter (units)
- **Beta** – Extern tjänst som dagligen uppdaterar antal besökare via Alpha-API

Projektet är skrivet i **Java 17** med **Spring Boot** och använder **H2 in-memory databas**.

---

## 🅰️ Alpha Service

### Funktioner
- Lista alla enheter
- Hämta specifik enhet
- Hämta enheter per kategori
- Uppdatera antal besökare

### Endpoints
| Metod | Endpoint |
|-----|---------|
GET | `/alpha/api/units`
GET | `/alpha/api/units/{id}`
GET | `/alpha/api/units/category/{name}`
PUT | `/alpha/api/units/{id}/visitors?visitors=123`

### Kör Alpha
```bash
cd alpha
mvn spring-boot:run

Alpha körs på:
http://localhost:8080/alpha	
du får se 
Välkommen till AlphaApplication!

http://localhost:8080/alpha/api/units 
du får se 
[{"id":1,"name":"Valhallabadet","address":"Badgatan 3","visitors":201,"categories":[{"id":2,"name":"Simskola"},{"id":1,"name":"Simhall"}]},{"id":2,"name":"Rosens fritidsgård","address":"Fritidsgårdsgatan 1","visitors":0,"categories":[{"id":3,"name":"Fritidsgård"}]}]

🅱️ Beta Service
Funktion

Körs schemalagt (cron)
Hämtar alla enheter från Alpha
Slumpar antal besökare (0–1000)
Uppdaterar varje enhet via Alpha API

Konfiguration
visitor.update.cron=0 0 3 * * *
alpha.api.url=http://localhost:8080

Kör Beta
cd beta
mvn spring-boot:run

🛠 Teknik

Java 17
Spring Boot
Spring Data JPA
H2 Database
Maven
REST
Scheduler
