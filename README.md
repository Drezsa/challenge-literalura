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
![Menu da aplicação](imagens/menu.png)

### Busca de livro por título
![Busca de livro](imagens/buscar-livro.jpg)

### Listagem de livros cadastrados
![Listagem de livros](imagens/listar-livro.jpg)

### Listar autores
![Listar autores](imagens/listar-autores.jpg)

### Autores vivos em determinado ano
![Autores vivos](imagens/autores-vivos.jpg)

### Livros em um determinado idioma
![Livros em um idioma](imagens/determinado-idioma.jpg)

### Estatística por idioma
![Estatística por idioma](imagens/estatistica-idioma.jpg)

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


