# 📺 Plataforma de Streaming com Observer Pattern

Sistema desenvolvido em Java que simula uma plataforma de streaming semelhante à Netflix, utilizando o padrão de projeto **Observer** para notificar usuários automaticamente quando novos conteúdos são adicionados.

---

## 🎯 Objetivo

Implementar uma plataforma onde os usuários possam escolher quais gêneros desejam acompanhar e receber notificações sempre que um novo filme ou série for adicionado ao gênero selecionado.

---

## 🏗️ Padrão de Projeto Utilizado

### Observer

O padrão Observer permite que objetos sejam notificados automaticamente quando ocorre uma alteração em outro objeto.

No projeto:

- **Plataforma** → Subject (Objeto observado)
- **Usuário** → Observer (Observador)
- **Conteúdo** → Informação enviada na notificação

Quando um novo conteúdo é adicionado, todos os usuários inscritos naquele gênero recebem uma notificação automaticamente.

---

## 📂 Estrutura do Projeto

```text
src/
├── model/
│   ├── Usuario.java
│   ├── Conteudo.java
│   └── Genero.java
│
├── observer/
│   ├── Observer.java
│   └── Subject.java
│
├── service/
│   └── Plataforma.java
│
└── Main.java
```

---

## 📋 Funcionalidades

- Cadastro de usuários
- Cadastro de conteúdos
- Inscrição em gêneros específicos
- Notificações automáticas
- Gerenciamento de múltiplos usuários
- Filtro de notificações por gênero

---

## 🎬 Gêneros Disponíveis

- Ação
- Comédia
- Terror
- Anime
- Ficção Científica

---

## 🧩 Principais Classes

### Usuario

Representa os usuários da plataforma.

Responsável por:

- Armazenar nome do usuário
- Armazenar gêneros inscritos
- Receber notificações

---

### Conteudo

Representa um filme ou série.

Atributos:

- Título
- Gênero

---

### Genero

Enumeração contendo os gêneros disponíveis na plataforma.

---

### Observer

Interface responsável por receber notificações.

```java
update(Conteudo conteudo)
```

---

### Subject

Interface responsável por gerenciar observadores.

```java
registrarObserver()
removerObserver()
notificarObservers()
```

---

### Plataforma

Classe principal do sistema.

Responsável por:

- Registrar usuários
- Adicionar conteúdos
- Enviar notificações

---

## 🚀 Exemplo de Funcionamento

### Usuários

| Usuário | Gêneros |
|----------|----------|
| João | Ação |
| Maria | Anime |
| Carlos | Terror |
| Ana | Comédia |
| Pedro | Ação |

### Novo conteúdo adicionado

```text
John Wick (AÇÃO)
```

### Usuários notificados

```text
João
Pedro
```

---

### Novo conteúdo adicionado

```text
Naruto (ANIME)
```

### Usuários notificados

```text
Maria
```

---

## ▶️ Como Executar

### Clonar o repositório

```bash
git clone https://github.com/seu-usuario/plataforma-streaming-observer.git
```

### Entrar na pasta do projeto

```bash
cd plataforma-streaming-observer
```

### Compilar

```bash
javac *.java
```

### Executar

```bash
java Main
```

Ou execute diretamente pela sua IDE preferida:

- IntelliJ IDEA
- Eclipse
- VS Code

---

## 📊 UML

O projeto é composto pelas seguintes entidades:

- Plataforma
- Usuario
- Conteudo
- Genero
- Observer
- Subject

A arquitetura segue o padrão Observer, permitindo que os usuários sejam notificados automaticamente quando novos conteúdos são adicionados.

---

## 📚 Conceitos Aplicados

- Programação Orientada a Objetos (POO)
- Encapsulamento
- Interfaces
- Enumerações
- Collections Framework
- Design Pattern Observer

---

## 👨‍💻 Autor

Victor Hugo Marques Leite

Projeto desenvolvido para fins acadêmicos como demonstração prática do padrão de projeto Observer em Java.

---

## 📄 Licença

Este projeto possui finalidade educacional e pode ser utilizado livremente para estudos e aprendizado.
