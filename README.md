# 🏦 banking-core-java

Este projeto consiste na implementação de um sistema bancário modular, desenvolvido com os fundamentos do **Java 21 (LTS)** e focado em padrões de arquitetura de alta escala. O objetivo principal foi consolidar conhecimentos em Orientação a Objetos e **Encapsulamento Estrito**, simulando o core de uma aplicação financeira resiliente.

Este repositório é parte da minha trilha de especialização para o nível **Junior Java Developer**, integrando conceitos de desenvolvimento backend com infraestrutura **Cloud-Native**.

## 📸 Visualização do Sistema
Confira abaixo o fluxo de funcionamento do sistema no terminal:

### 1. Teste de Login e Validação
![Teste de Login](./public/imagens_do_sistema_funcionando/teste%20de%20login.jpeg)

### 2. Interface do Menu Principal
![Menu do Cliente](./public/imagens_do_sistema_funcionando/menu%20do%20cliente.jpeg)

### 3. Finalização de Sessão
![Encerrando Sistema](./public/imagens_do_sistema_funcionando/encerrando.jpeg)

### 4. Fluxo de Cadastro de Novas Contas
![Cadastro de Conta](./public/imagens_do_sistema_funcionando/cadastro%20de%20conta.jpeg)

### 5. Execução de Ações Bancárias
![Ações do Menu](./public/imagens_do_sistema_funcionando/acoes%20do%20menu%20do%20cliente.jpeg)

---

## 🏗️ Arquitetura do Sistema
O projeto segue uma **Arquitetura em Camadas (Layered Architecture)**, garantindo a separação de responsabilidades e facilitando a transição para frameworks como **Spring Boot**:

* **Model**: Entidades centrais (`Conta`, `Usuario`) com estado protegido via modificadores de acesso `private`.
* **Service**: Camada de lógica de negócio e autenticação segura (`AuthService`).
* **Repository**: Abstração de persistência em memória utilizando `ArrayList`, preparada para integração com bancos de dados.
* **Main (Controller)**: Orquestrador da interface e gerenciamento de sessões de usuário.

## 🛠️ Destaques da Refatoração Técnica
Recentemente, o projeto passou por uma refatoração focada em **Segurança e Robustez**:
* **Encapsulamento Estrito**: Migração de atributos públicos para privados, utilizando métodos acessores (`Getters` e `Setters`) para controle total do estado dos objetos.
* **Prevenção de NPE (NullPointerException)**: Implementação de verificações de nulidade no fluxo de autenticação, garantindo que a aplicação seja resiliente a dados inconsistentes.
* **Lógica de Negócio Defensiva**: Implementação de validações na operação de saque diretamente na camada de controle, impedindo transações com valores negativos ou superiores ao saldo disponível.

---

## 🚀 Tecnologias e Ambiente
* **Java 21 (LTS)**: Utilização de recursos modernos da linguagem para garantir performance e suporte a longo prazo.
* **Amazon Corretto**: Distribuição OpenJDK de alta performance, padrão para ambientes produtivos na AWS.
* **Git & Conventional Commits**: Histórico de versões organizado de forma semântica para facilitar o rastreio de melhorias.

## ☁️ Visão Cloud-Native (AWS)
Como um profissional com foco em **Cloud Computing** (AWS SAA-C03), este sistema foi desenhado sob a ótica do **Well-Architected Framework**:
* **Compute**: Total compatibilidade com **AWS Lambda** e **Amazon ECS (Docker)** devido ao uso do Amazon Corretto 21.
* **Storage**: A camada de `Repository` foi desenhada para uma migração transparente para **Amazon DynamoDB** (NoSQL) ou **Amazon RDS** (SQL).
* **Segurança**: O modelo de autenticação modular facilita a integração futura com **AWS IAM** ou **Amazon Cognito**.

---

## 💻 Como executar
1. Certifique-se de ter o JDK 21 (preferencialmente Amazon Corretto) instalado.
2. Clone o repositório:
   ```bash
   git clone [https://github.com/GabrielF0900/banking-core-java.git](https://github.com/GabrielF0900/banking-core-java.git)