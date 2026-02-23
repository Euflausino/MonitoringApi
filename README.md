# Metrics Service

API responsável pela **coleta, persistência e exposição de métricas do sistema**, como CPU, memória e disco, utilizando **Java, Spring Boot e Arquitetura Hexagonal**.

---

## 📌 Objetivo

Este projeto tem como objetivo:

- Coletar métricas do sistema operacional.
- Persistir dados históricos para análise.
- Disponibilizar endpoints para consulta.
- Executar coleta automática por meio de **scheduler**.
- Seguir boas práticas arquiteturais com **Hexagonal Architecture (Ports & Adapters)**.

---

## 🧱 Arquitetura

O projeto utiliza **Arquitetura Hexagonal**, separando claramente:

```bash
     src/main/java/com/euflausino/monitoring
     │ 
     ├── application
     │     ├── usecase
     │     ├── ports
     │     └── entity
     ├── adapters
     │       ├── input (controllers)
     │       └── output (repositories, db)
     ├── config (bean config)
     │
     └── MonitoringApplication.java
```


### 📍 Camadas

| Camada | Responsabilidade |
|---------|------------------|
| **domain** | Regras de negócio e contratos |
| **application** | Orquestração dos casos de uso |
| **adapters/input** | Entradas: REST, Scheduler |
| **adapters/output** | Saídas: Banco, APIs externas |
| **infrastructure** | Configurações técnicas |

---

## ⚙️ Tecnologias

- Java 17+
- Spring Boot 3
- Maven
- Banco de Dados: H2
- Hibernate / JPA
- Scheduler próprio (sem `@Scheduled`)
- Oshi (para métricas de hardware)
- Docker (opcional)

---

## 📊 Métricas Coletadas

- CPU
    - Core Física
    - Core Lógica
    - Uso da CPU
- Disco
  - Nome do disco
  - Total
  - Livre
  - Leitura
  - Escrita
- GPU
  - Modelo
  - Tamanho VRAM
- Sistema Operacional
  - Sistema em uso
- Memória ram
    - Total
    - Disponível
    - Swap total
    - Swap usado
- Rede
  - Interface
  - Ip
  - Upload
  - Download
- Timestamp da coleta

---

## 🔁 Fluxo de Funcionamento


### Fluxo detalhado:

1. Scheduler executa periodicamente.
2. Chama o **caso de uso de coleta**.
3. Captura métricas via biblioteca OSHI.
4. Persiste no banco.
5. Dados ficam disponíveis via API REST.

---
## 🐳 Executar com Docker (Opcional)
```
    docker build -t monitoring.
    docker run -p 8080:8080 monitoring
```
## ▶️ Como Executar
```
mvn clean install
mvn spring-boot:run
```
## Aplicação disponível em:
```
http://localhost:8080
```

## 🧪 Testes
```
mvn test
```
Cobertura inclui:
 - Serviços de coleta
 - Casos de uso
 - Controllers REST


## 👨‍💻 Autor
Desenvolvido por Bruno Euflausino