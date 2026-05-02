# banking-core-java

Este projeto consiste na implementação de um sistema bancário modular, desenvolvido com os fundamentos do **Java 21 (LTS)**. O objetivo principal é consolidar conhecimentos em Orientação a Objetos, lógica de persistência em memória e arquitetura de software, visando a transição de carreira para o nível **Junior Java Developer**.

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

## 🎯 Objetivo do Projeto
O sistema foi construído para praticar o desenvolvimento de aplicações robustas e escaláveis, simulando operações reais de um ambiente financeiro. O foco foi aplicar padrões que facilitem uma futura migração para ecossistemas **Spring Boot** e infraestrutura **Cloud-Native na AWS**.

## 🏗️ Arquitetura do Sistema
O projeto segue uma estrutura de **Arquitetura em Camadas**, garantindo a separação de responsabilidades e facilitando a manutenção do código:

*   **Model**: Entidades centrais (`Conta`, `Usuario`).
*   **Service**: Lógica de negócio e autenticação (`AuthService`).
*   **Repository**: Persistência em memória utilizando `ArrayList`.
*   **Main (Controller)**: Orquestrador da interface e gerenciamento de sessões.

## 🚀 Tecnologias e Ambiente
*   **Java 21 (LTS)**: Versão estável com suporte de longo prazo.
*   **Amazon Corretto**: Distribuição OpenJDK de alta performance, padrão para ambientes AWS.
*   **Clean Code & SOLID**: Foco em legibilidade e responsabilidade única.

---

## ☁️ Visão Cloud-Native (AWS)
Como um profissional com foco em **Cloud Computing** (AWS SAA-C03), este projeto foi desenhado para evoluir para a nuvem:
*   A escolha do **Amazon Corretto 21** garante total compatibilidade com **AWS Lambda** e **Amazon ECS**.
*   O **BancoRepository** poderá ser futuramente substituído por implementações do **Amazon DynamoDB** ou **Amazon RDS**.

## 💻 Como executar
1. Clone o repositório:

```bash
   git clone [https://github.com/GabrielF0900/banking-core-java.git](https://github.com/GabrielF0900/banking-core-java.git)