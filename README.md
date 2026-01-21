# Coupon API

Projeto Spring Boot para cadastro e gerenciamento de cupons com **H2**, **Swagger** e suporte a **Docker**.  
Implementa validações de domínio: normalização do código, desconto mínimo, expiração e soft delete.  
Inclui testes unitários e configuração pronta para rodar localmente ou em container.

---

## Tecnologias

- **Java 17+**  
- **Spring Boot** (Web, Data JPA, Validation)  
- **H2** banco em memória  
- **springdoc OpenAPI** (Swagger UI)  
- **Maven**  
- **Docker** e **Docker Compose**

---

## Requisitos

- JDK 17 ou superior instalado  
- Maven ou wrapper Maven (`./mvnw`)  
- Docker e Docker Compose para execução em container (opcional)  
- Conta no GitHub para publicar o repositório (opcional)

---

## Executar localmente

**Build**
```bash
./mvnw clean package
---

##Swagger UI:
-  http://localhost:8080/swagger-ui.html
