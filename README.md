# Prova 01 - Gestão de Funcionários (LP3)

Aplicação Full Stack desenvolvida para a disciplina de Linguagem de Programação 3. O projeto consiste em um sistema de cadastro de funcionários com integrações externas e validações, utilizando Java Nativo no Backend e tecnologias Web no Frontend.

## 🚀 Funcionalidades

- **CRUD Completo:** Cadastro, listagem e exclusão de funcionários.
- **Validação de CPF:** Lógica implementada no backend para verificar a validade do CPF.
- **Integração ViaCEP:** Busca automática de logradouro, bairro, cidade e estado a partir do CEP.
- **Avatares Dinâmicos:** Integração com a API **Robohash** para gerar avatares únicos baseados no CPF.
- **Arquitetura Limpa:** Separação de responsabilidades em Handlers, Repositories e Models.

## 🛠️ Tecnologias Utilizadas

- **Backend:** Java 21 (Nativo, sem frameworks).
- **Servidor:** `com.sun.net.httpserver.HttpServer`.
- **Frontend:** HTML5, CSS3 (Vanilla) e JavaScript.

## 📦 Como Executar

1. Certifique-se de ter o JDK instalado.
2. Clone este repositório.
3. Navegue até a pasta do projeto e compile:
   ```powershell
   javac -d . src/models/*.java src/repository/*.java src/handlers/*.java src/Servidor.java
   ```
4. Inicie o servidor:
   ```powershell
   java Servidor
   ```
5. Acesse no navegador: `http://localhost:8080`

---
Desenvolvido por Antigravity AI (Pairs com Usuário).
