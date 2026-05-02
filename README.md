# banking-core-java

Este projeto consiste na implementação de um sistema bancário modular, desenvolvido com os fundamentos do **Java 21 (LTS)**. O objetivo principal é consolidar conhecimentos em Orientação a Objetos, lógica de persistência em memória e arquitetura de software, visando a transição de carreira para o nível **Junior Java Developer**.

## 🎯 Objetivo do Projeto
O sistema foi construído para praticar o desenvolvimento de aplicações robustas e escaláveis, simulando operações reais de um ambiente financeiro. O foco foi aplicar padrões que facilitem uma futura migração para ecossistemas **Spring Boot** e infraestrutura **Cloud-Native na AWS**.

---

## 🏗️ Arquitetura do Sistema
O projeto segue uma estrutura de **Arquitetura em Camadas**, garantindo a separação de responsabilidades e facilitando a manutenção do código:

*   **Model**: Definição das entidades (`Conta`, `Usuario`) que representam o núcleo do negócio.
*   **Service**: Camada de lógica de negócio (`AuthService`), onde as regras de autenticação e validação são processadas.
*   **Repository**: Responsável pela persistência de dados em memória utilizando `ArrayList`, simulando um banco de dados temporário.
*   **Main (Controller)**: Orquestrador da interação com o usuário através do console e gerenciamento de sessões.

---

## 🚀 Tecnologias e Ambiente de Desenvolvimento
*   **Java 21 (LTS)**: Versão estável com suporte de longo prazo.
*   **Amazon Corretto**: Distribuição OpenJDK de alta performance e pronta para produção.
*   **Clean Code**: Código escrito com foco em legibilidade e nomes semânticos.
*   **SOLID**: Princípio de Responsabilidade Única aplicado na divisão de classes.
*   **Injeção de Dependência**: O `AuthService` recebe o `BancoRepository` via construtor, facilitando o desacoplamento.

---

## 🛠️ Funcionalidades Atuais
*   [x] Cadastro de nova conta bancária.
*   [x] Definição de credenciais de acesso vinculadas à conta.
*   [x] Sistema de Autenticação (Login) via `AuthService`.
*   [x] Menu interativo de sessão do cliente (Loop de Sessão).
*   [ ] Operações de Saque e Depósito (Em desenvolvimento).

---

## ☁️ Visão Cloud-Native (AWS)
Como um profissional focado em **Cloud Computing** (AWS SAA-C03), este projeto foi desenhado para evoluir para a nuvem:
*   A escolha do **Amazon Corretto 21** garante total compatibilidade com ambientes **AWS Lambda** e **Amazon ECS**.
*   A camada de **Service** está preparada para ser desacoplada em microserviços.
*   O **BancoRepository** poderá ser futuramente substituído por implementações do **Amazon DynamoDB** ou **Amazon RDS**.

---

## 💻 Como executar
1. Clone o repositório:
   ```bash
   git clone [https://github.com/GabrielF0900/banking-core-java.git](https://github.com/GabrielF0900/banking-core-java.git)