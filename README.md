# Sistema Collegialis

Sistema para gestão de processos acadêmicos e colegiados.

## ⚙️ Configuração Obrigatória
1. Crie um banco de dados no PostgreSQL com o nome: `pewebedois`
2. A senha do banco deve ser configurada no arquivo: `src/main/resources/application.properties`
3. Execute o projeto: `./mvnw spring-boot:run`

## ✅ Funcionalidades Entregues (Etapa 1)
- Login (Spring Security)
- Aluno: Abrir Processo e Consultar Processos
- Coordenador: Distribuir Processos para Relator
- Professor: Consultar Processos Atribuídos
- Banco de Dados PostgreSQL configurado

## 👥 Usuários para Teste
- **Admin/Coordenador:** admin / admin
- **Aluno:** aluno / aluno