# 🚀 Reactive Store K8s

> **Microsserviço Cloud-Native** desenvolvido para demonstrar a implementação de uma API Reativa com persistência em PostgreSQL, conteinerização otimizada e orquestração via Kubernetes.

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3-brightgreen?style=for-the-badge&logo=springboot)
![Docker](https://img.shields.io/badge/Docker-Multi_Stage-blue?style=for-the-badge&logo=docker)
![Kubernetes](https://img.shields.io/badge/Kubernetes-Orchestration-326ce5?style=for-the-badge&logo=kubernetes)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Persistence-336791?style=for-the-badge&logo=postgresql)

---

## 📖 Sobre o Projeto

Este projeto foi desenvolvido como parte da avaliação de **Engenharia de Software (Infnet)**. O objetivo principal é resolver o desafio de integrar componentes reativos (WebFlux) com persistência relacional (JDBC) em um ambiente distribuído.

### 🌟 Destaques Técnicos
* **Arquitetura Híbrida:** Utiliza `Schedulers.boundedElastic()` para isolar operações de bloqueio (JDBC) do Event Loop reativo.
* **Infraestrutura como Código:** Deployment completo via manifestos Kubernetes.
* **Eficiência:** Imagem Docker construída em *Multi-Stage Build* (base Alpine), resultando em um artefato leve e seguro.
* **Qualidade:** Testes de integração utilizando **Testcontainers** para garantir fidelidade com o banco de dados real.

---

## 🛠️ Stack Tecnológica

| Componente | Tecnologia | Função |
| :--- | :--- | :--- |
| **Linguagem** | Java 21 (LTS) | Base de execução moderna |
| **Framework** | Spring Boot 3 + WebFlux | Servidor Reativo (Netty) |
| **Dados** | Spring Data JDBC | Persistência simples e eficiente |
| **Banco** | PostgreSQL 15 | Banco de dados relacional |
| **Orquestração** | Kubernetes (K8s) | Gestão de Pods e Serviços |
| **Testes** | JUnit 5 + Testcontainers | Testes de integração com containers reais |

---

## 🚀 Como Executar (Localmente)

### Pré-requisitos
* **Docker Desktop** (com Kubernetes habilitado) ou Minikube.
* **kubectl** configurado.
* **Java 21** e **Maven** (opcional, apenas para rodar testes fora do Docker).

### Passo 1: Construir a Imagem Docker
Na raiz do projeto, execute o build multiestágio:  

```bash
docker build -t reactive-store:latest .
```

### Passo 2. Deploy no Kubernetes
Aplique os manifestos na ordem correta (Banco -> App -> Serviço):  
```bash
# 1. Subir o Banco de Dados
kubectl apply -f k8s/postgres.yaml

# 2. Subir a Aplicação (Deployment)
kubectl apply -f k8s/deployment.yaml

# 3. Expor o Serviço (LoadBalancer)
kubectl apply -f k8s/service.yaml
```

### Passo 3: Inicialização do Banco (Importante ⚠️)
Como o Spring Data JDBC não cria tabelas automaticamente (schema-agnostic), e estamos usando o banco Postgres oficial via Docker, precisamos criar a tabela manualmente na primeira execução.

Execute o comando abaixo para criar a tabela com a sensibilidade a maiúsculas correta (`"PRODUCTS"`):

```bash
kubectl exec -it $(kubectl get pod -l app=postgres -o jsonpath="{.items[0].metadata.name}") -- psql -U postgres -d store -c "CREATE TABLE IF NOT EXISTS \"PRODUCTS\" (id SERIAL PRIMARY KEY, name VARCHAR(255), price NUMERIC(10,2));"
```

---

## 🧪 Testando a API
Com os pods rodando (`kubectl get pods` deve mostrar status `Running`), utilize o `curl` ou Postman.

1. Criar um Produto (POST)
```bash
curl -X POST http://localhost:80/products \
-H "Content-Type: application/json" \
-d '{"name": "Monitor UltraWide", "price": 2500.00}'
```

Resposta esperada:
```bash
{"id":1,"name":"Monitor UltraWide","price":2500.0}
```

2. Listar Produtos (GET)
```bash
curl http://localhost:80/products
```

---

## 🩺 Monitoramento e Saúde
A aplicação expõe endpoints do Spring Actuator utilizados pelo Kubernetes para verificar a saúde dos pods:

**Liveness**: `http://localhost:80/actuator/health/liveness`

**Readiness**: `http://localhost:80/actuator/health/readiness`

---

## 🐛 Troubleshooting Comum
**Erro** `CrashLoopBackOff`: Geralmente causado por timeout na inicialização. Verifique se o `initialDelaySeconds` no `deployment.yaml` é suficiente para o seu ambiente (recomendado: 60s).

**Erro** `relation "PRODUCTS" does not exist`: Você esqueceu o Passo 3 (criação da tabela). O Spring Data JDBC exige que o nome da tabela corresponda exatamente à anotação `@Table("PRODUCTS")`.

## 👨‍💻 Autor
Leandro Medeiros | Engenharia de Software - Instituto Infnet
