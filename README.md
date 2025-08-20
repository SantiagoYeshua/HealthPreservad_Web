# HealthPreservad - Sistema de Gerenciamento de Saúde

## Descrição

O HealthPreservad é um sistema web desenvolvido em Java com Spring MVC para gerenciamento de dados de saúde pessoal. O sistema permite que usuários registrem e acompanhem suas atividades físicas, dados físicos (altura, peso, pressão arterial, glicemia) e registros de alimentação.

## Tecnologias Utilizadas

- **Java 17**
- **Spring MVC 5.3.23**
- **Hibernate 5.6.12**
- **MySQL 8.0.33**
- **Maven** (gerenciamento de dependências)
- **JSP** (páginas web)
- **JSTL** (tags customizadas)
- **CSS3** (estilização)
- **JavaScript** (interatividade)
- **JUnit 5** (testes unitários)
- **Mockito** (mocks para testes)

## Arquitetura e Princípios SOLID

O projeto foi desenvolvido seguindo os princípios SOLID:

### 1. Single Responsibility Principle (SRP)
- Cada classe tem uma única responsabilidade
- Serviços separados para cada entidade (UserService, ActivityService, etc.)
- Controllers específicos para cada funcionalidade

### 2. Open/Closed Principle (OCP)
- Uso de interfaces para serviços, permitindo extensão sem modificação
- Estrutura aberta para novas implementações

### 3. Liskov Substitution Principle (LSP)
- Implementações podem ser substituídas por suas interfaces
- Polimorfismo adequado entre interfaces e implementações

### 4. Interface Segregation Principle (ISP)
- Interfaces específicas e focadas (UserService, ActivityService, etc.)
- Evita dependências desnecessárias

### 5. Dependency Inversion Principle (DIP)
- Dependência de abstrações (interfaces) ao invés de implementações concretas
- Injeção de dependência com Spring

## Estrutura do Projeto

```
healthpreservad-spring-mvc/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/healthpreservad/
│   │   │       ├── controller/          # Controllers MVC
│   │   │       ├── model/               # Entidades JPA
│   │   │       ├── repository/          # Repositórios de dados
│   │   │       └── service/             # Serviços de negócio
│   │   ├── resources/
│   │   │   └── application.properties   # Configurações
│   │   └── webapp/
│   │       ├── WEB-INF/
│   │       │   ├── views/               # Páginas JSP
│   │       │   ├── spring-servlet.xml   # Configuração Spring
│   │       │   └── web.xml              # Configuração Web
│   │       └── css/                     # Arquivos CSS
│   └── test/
│       └── java/                        # Testes unitários
├── pom.xml                              # Configuração Maven
└── README.md                            # Documentação
```

## Funcionalidades

### 1. Autenticação
- **Login**: Autenticação com email e senha
- **Registro**: Cadastro de novos usuários
- **Logout**: Encerramento de sessão
- **Validação**: Verificação de dados de entrada

### 2. Gerenciamento de Dados Físicos
- Cadastro de altura, peso, pressão arterial e glicemia
- Listagem de histórico pessoal
- Exclusão de registros
- Validação de dados

### 3. Gerenciamento de Atividades
- Registro de atividades físicas
- Controle de duração e calorias queimadas
- Histórico de atividades
- Operações CRUD completas

### 4. Gerenciamento de Alimentação
- Registro de refeições e calorias
- Histórico de alimentação
- Controle nutricional básico
- Operações CRUD completas

## Configuração do Banco de Dados

### Pré-requisitos
- MySQL 8.0.33 ou superior
- Usuário com privilégios de criação de banco

### Configuração
1. Execute o script `db_script.sql` no MySQL
2. Configure as credenciais em `application.properties`:
   ```properties
   db.url=jdbc:mysql://localhost:3306/healthpreservad_db
   db.username=root
   db.password=sua_senha
   ```

## Como Executar no NetBeans

### Pré-requisitos
- NetBeans IDE 12 ou superior
- JDK 17
- MySQL 8.0.33
- Apache Tomcat 9 ou superior

### Passos para Execução

1. **Importar o Projeto**
   - Abra o NetBeans
   - File → Open Project
   - Selecione a pasta `healthpreservad-spring-mvc`

2. **Configurar o Banco de Dados**
   - Execute o script `db_script.sql` no MySQL
   - Ajuste as configurações em `src/main/resources/application.properties`

3. **Configurar o Servidor**
   - Clique com botão direito no projeto
   - Properties → Run
   - Server: Apache Tomcat
   - Context Path: `/healthpreservad`

4. **Executar o Projeto**
   - Clique com botão direito no projeto
   - Run
   - O navegador abrirá automaticamente em `http://localhost:8080/healthpreservad`

## Estrutura das Páginas

### 1. Login (`/login`)
- Formulário de autenticação
- Opção de registro de novo usuário
- Validação de credenciais

### 2. Dashboard (`/dashboard`)
- Menu principal com opções:
  - Dados Físicos
  - Atividades
  - Alimentação
  - Sair

### 3. Dados Físicos (`/physical-data`)
- Formulário para adicionar dados
- Tabela com histórico
- Operações de exclusão

### 4. Atividades (`/activities`)
- Formulário para registrar atividades
- Listagem de atividades
- Controle de CRUD

### 5. Alimentação (`/food-intake`)
- Registro de refeições
- Histórico nutricional
- Gerenciamento de dados

## Testes Unitários

O projeto inclui testes unitários abrangentes:

### Cobertura de Testes
- **UserServiceImplTest**: Testa operações de usuário
- **ActivityServiceImplTest**: Testa operações de atividades
- **AuthControllerTest**: Testa autenticação

### Executar Testes
```bash
mvn test
```

### Tecnologias de Teste
- **JUnit 5**: Framework de testes
- **Mockito**: Criação de mocks
- **Spring Test**: Testes de integração

## Segurança

### Medidas Implementadas
- Validação de sessão em todas as páginas
- Verificação de propriedade de dados (usuário só vê seus dados)
- Validação de entrada nos formulários
- Sanitização de dados

### Melhorias Futuras
- Criptografia de senhas (BCrypt)
- Tokens CSRF
- Autenticação JWT
- Rate limiting

## Validações

### Frontend (JavaScript)
- Validação de formulários
- Confirmação de exclusões
- Verificação de tipos de dados

### Backend (Bean Validation)
- Anotações de validação nas entidades
- Validação automática nos controllers
- Mensagens de erro personalizadas

## Responsividade

O sistema é responsivo e funciona em:
- **Desktop**: Layout completo
- **Tablet**: Adaptação de tabelas
- **Mobile**: Interface otimizada

## Contribuição

### Estrutura de Desenvolvimento
1. Clone o repositório
2. Configure o ambiente local
3. Execute os testes
4. Implemente melhorias
5. Execute testes novamente
6. Submeta pull request

### Padrões de Código
- Seguir princípios SOLID
- Documentar métodos públicos
- Escrever testes para novas funcionalidades
- Manter consistência de nomenclatura

## Licença

Este projeto é desenvolvido para fins educacionais e demonstração de conceitos de desenvolvimento web com Spring MVC.

## Contato

Para dúvidas ou sugestões sobre o projeto, consulte a documentação técnica ou os comentários no código-fonte.

