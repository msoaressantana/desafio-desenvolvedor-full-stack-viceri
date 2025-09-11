<h1>
  <img src="https://github.com/user-attachments/assets/ea44e13d-f789-4c69-81d8-d3e165c301b4" alt="superhero-logo" width="50" height="50" />
  Desafio Desenvolvedor Full Stack Viceri
</h1>


[![Java](https://img.shields.io/badge/Java-8+-orange)](https://www.java.com/) 
[![Angular](https://img.shields.io/badge/Angular-15-red)](https://angular.io/) 
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7-green)](https://spring.io/projects/spring-boot) 
[![H2 Database](https://img.shields.io/badge/H2-Database-blue)](https://www.h2database.com/)

Repositório do desafio Desenvolvedor Full Stack Viceri, onde desenvolvi uma **aplicação web completa** para gerenciamento de super-heróis, com **frontend em Angular**, **backend em Java (Spring Boot)** e **Banco de Dados em H2 Database**.

- Obs: o arquivo NOTAS.txt na raiz do projeto contém as decisões técnicas e de design tomadas por mim durante o desenvolvimento da aplicação de acordo com os requisitos do desafio.

---

## ⚙ Funcionalidades

- **CRUD completo de heróis:** cadastro, listagem, consulta, atualização e exclusão  
- **Validação:** nomes de heróis únicos e campos obrigatórios  
- **Associação de superpoderes** aos heróis  
- **Documentação da API** via Swagger  
- **Testes unitários** cobrindo funcionalidades principais  
- **Tratamento de erros**: IDs inválidos ou duplicidade de nomes  

---

## 🛠 Tecnologias

| Camada | Tecnologias |
|--------|-------------|
| Frontend | Angular |
| Backend | Java 8+ / Spring Boot |
| Banco de Dados | H2 em memória |
| Persistência | JPA / Hibernate |
| Testes | XUnit |
| Documentação | Swagger |

---

## 📂 Estrutura do Projeto

/backend # API Spring Boot

/frontend # Aplicação Angular

- **Backend:** endpoints CRUD, persistência, validação e Swagger  
- **Frontend:** interface para cadastro, listagem, edição e exclusão de heróis

---

## ⚡ Como Rodar Localmente

### Backend
```bash
cd backend
mvn spring-boot:run
```

A aplicação rodará em http://localhost:8080

Para acessar o H2 Console (banco em memória), use: http://localhost:8080/h2-console

- Configurações do H2 Console:

  - JDBC URL: jdbc:h2:mem:testdb (ou conforme definido em application.properties)

  - Username: sa

  - Password: (em branco, se não configurado)

Observações:

O banco é em memória, então os dados se perdem ao reiniciar a aplicação

Para habilitar o console, é necessário ter no application.properties:

```bash
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

### Frontend
```bash
cd frontend
npm install
ng serve
```

Acesse a aplicação em: http://localhost:4200

---

## 📑 Documentação da API (Swagger)

A API possui documentação completa via **Swagger**, que permite visualizar todos os endpoints, métodos HTTP, parâmetros e exemplos de requisição/resposta.

- **URL do Swagger:** `http://localhost:8080/swagger-ui.html`
- Permite testar os endpoints diretamente pelo navegador.
- Mostra detalhadamente os modelos de dados utilizados, incluindo Heróis e Superpoderes.

---

## 🔗 Endpoints Principais

| Método | Endpoint     | Descrição              |
| ------ | ------------ | ---------------------- |
| GET    | /herois      | Listar todos os heróis |
| GET    | /herois/{id} | Consultar herói por ID |
| POST   | /herois      | Cadastrar novo herói   |
| PUT    | /herois/{id} | Atualizar herói por ID |
| DELETE | /herois/{id} | Excluir herói por ID   |

Os superpoderes são listados apenas no cadastro e edição de heróis.

---

## ✅ Observações

- Nomes de heróis são únicos
- IDs inválidos ou operações incorretas retornam mensagens claras de erro
- Lista de superpoderes carregada do banco, podendo associar múltiplos poderes
- A aplicação demonstra integração completa entre frontend e backend, validações, documentação via Swagger e testes unitários

---

## 📌 Conclusão

O desafio demonstra minhas habilidades como desenvolvedor full stack, incluindo:

- Desenvolvimento de frontend e backend integrados
- Implementação de CRUD robusto com validações
- Uso de Swagger para documentação de API
- Testes unitários para garantir qualidade e confiabilidade

---

## 📷 Prints do Sistema

### Lista de heróis

<img width="1918" height="911" alt="image" src="https://github.com/user-attachments/assets/a17438a0-bc74-408e-95fb-2faf7a9208f2" />

### Novo herói

<img width="1919" height="906" alt="image" src="https://github.com/user-attachments/assets/ef0e988f-d55b-401a-914b-3e56a3f6fbd7" />

### Herói criado com sucesso

<img width="1919" height="904" alt="image" src="https://github.com/user-attachments/assets/d8cd12c4-de39-4cb7-b11c-21580e08e3c8" />

### Editar herói

<img width="1918" height="905" alt="image" src="https://github.com/user-attachments/assets/18592870-d840-4635-bcbf-5d4c97b09057" />

### Herói atualizado com sucesso

<img width="1919" height="905" alt="image" src="https://github.com/user-attachments/assets/8d0bf919-59d1-43c2-9cc8-b0f566b84418" />

### Excluir herói

<img width="1919" height="906" alt="image" src="https://github.com/user-attachments/assets/3328974d-54d1-40c0-b184-533ed2493c2c" />

### Herói excluído com sucesso

<img width="1918" height="904" alt="image" src="https://github.com/user-attachments/assets/a5ed8c79-b580-404e-804c-f0508815b147" />

---

## Links Úteis

- Swagger API: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- Documentação Angular: [https://angular.io/](https://angular.io/)
- Spring Boot: [https://spring.io/projects/spring-boot](https://spring.io/projects/spring-boot)
