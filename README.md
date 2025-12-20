# 📚 Literalura — Catálogo de Livros e Autores

Projeto desenvolvido em **Java com Spring Boot** que consome a API pública **Gutendex** para buscar livros e autores, armazenando os dados num banco de dados relacional e permitindo consultas via linha de comando.

---

## 🎯 Objetivo do Desafio

Desenvolver um catálogo de livros que permita:

- Buscar livros por título através de uma API externa
- Armazenar livros e autores num banco de dados
- Listar livros e autores cadastrados
- Realizar consultas derivadas e estatísticas
- Interagir com o usuário via menu no console

---

## 🚀 Funcionalidades

### 📖 Livros
- Buscar livro por título
- Salvar livros e autores automaticamente no banco
- Listar todos os livros cadastrados
- Listar livros por idioma
- Exibir estatísticas de livros por idioma (Streams e Derived Queries) 

### ✍️ Autores
- Listar todos os autores cadastrados
- Listar autores vivos num determinado ano
- Evitar duplicação de autores (case insensitive)

---

## 📸 Demonstração da Aplicação

### Menu inicial
<img width="673" height="500" alt="menu" src="https://github.com/user-attachments/assets/12a317f9-364e-4627-a660-7c68dda027c1" />

### Busca de livro por título
![buscar-livro](https://github.com/user-attachments/assets/1eaf39cc-c89e-4789-ba68-146c33e90e7f)

### Listagem de livros cadastrados
![listar-livro](https://github.com/user-attachments/assets/67933ce3-6359-47b3-88b9-65c295875e92)

### Listar autores
![listar-autores](https://github.com/user-attachments/assets/9e5dff8d-cfdc-46e2-aee4-b00287cc5c78)

### Autores vivos em determinado ano
![autores-vivos](https://github.com/user-attachments/assets/69a714c5-ed20-463c-9a58-a8b3a45e4c8d)

### Livros em um determinado idioma
![determinado-idioma](https://github.com/user-attachments/assets/40fd81ac-bc65-479e-af2a-372d30bcbb6e)

### Estatística por idioma
![estatistica-idioma](https://github.com/user-attachments/assets/742eacd2-f0ea-4d1b-a57e-814725bb69ce)

---

## 🛠️ Tecnologias Utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Jackson (ObjectMapper)
- Maven
- API Gutendex

---

## 🗄️ Modelagem do Banco de Dados

### 📘 Livro
- id
- título
- idioma
- número de downloads
- autor (ManyToOne)

### ✍️ Autor
- id
- nome
- ano de nascimento
- ano de falecimento
- livros (OneToMany)

Relacionamento:
- Um autor pode ter vários livros
- Um livro possui apenas um autor

---

## 🌐 API Utilizada

**Gutendex**

Endpoint base:
https://gutendex.com/books/

Exemplo de busca Por título:
https://gutendex.com/books/?search=dom%20casmurro

---

### ✨ Autor
**Andreza** - Programa Oracle Next Education (ONE)


