# 🎉 Convida Já

Sistema **RSVP** para gerenciamento de eventos, convidados e convites.

## 📋 Sobre o projeto

O **Convida Já** é um sistema RSVP (*Répondez s'il vous plaît*) para controle de eventos, convidados e convites.

Principais funcionalidades:

- 🎉 Cadastro e gerenciamento de eventos
- 👥 Cadastro e gerenciamento de convidados
- ✉️ Envio de convites por e-mail
- ✅ Controle e confirmação de presença
- 🔐 Controle de acesso dos usuários
- 📊 Consulta e gerenciamento das informações
- 📄 Geração de arquivos para exportação
- ⏰ Execução de rotinas automatizadas

O projeto foi construído com **Clean Architecture**, facilitando sua adaptação para outras tecnologias conforme a necessidade.

## 🏗️ Arquitetura

A utilização de Clean Architecture busca manter as regras de negócio desacopladas das tecnologias externas.

Isso facilita:

- 🔌 Redução do acoplamento
- 🧪 Testes
- 🔄 Substituição de tecnologias
- 📦 Separação de responsabilidades
- 🛠️ Manutenção e evolução do sistema

## 🛠️ Stack utilizada

| Tecnologia | Utilização |
|---|---|
| ☕ Java | Linguagem principal |
| 🌱 Spring | Framework principal |
| 🌐 Spring Web | Camada web |
| 🔐 Spring Security | Autenticação e autorização |
| 🎨 PrimeFaces | Interface gráfica |
| 💾 JPA | Persistência |
| 🗄️ H2 | Banco de dados local |
| 📧 JavaMailSender | Envio de e-mails |
| 📊 Apache POI | Geração de arquivos |
| ⏰ Spring Scheduling | Rotinas agendadas |
| 🏛️ Clean Architecture | Arquitetura do projeto |

## 🚀 Como executar

### 1. 📥 Baixar o repositório

Clone o repositório:

```bash
git clone https://github.com/PedroLuizQuessada/convida-ja
```

Entre no diretório:

```bash
cd convida-ja
```

### 2. 📧 Configurar o envio de e-mails

Crie o arquivo:

```text
src/main/resources/application-javamailsender.properties
```

com:

```properties
email.remetente=convida-ja-noreply@email.com

spring.mail.host=${JAVAMAILSENDER_HOST}
spring.mail.port=${JAVAMAILSENDER_PORT}
spring.mail.username=${JAVAMAILSENDER_USERNAME}
spring.mail.password=${JAVAMAILSENDER_PASSWORD}

spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
spring.mail.properties.mail.smtp.connectiontimeout=50000
spring.mail.properties.mail.smtp.timeout=50000
spring.mail.properties.mail.smtp.writetimeout=50000
```

As variáveis de ambiente abaixo devem estar configuradas:

```text
JAVAMAILSENDER_HOST
JAVAMAILSENDER_PORT
JAVAMAILSENDER_USERNAME
JAVAMAILSENDER_PASSWORD
```

### 3. 🗄️ Configurar o banco de dados

Configure a conexão com o banco no arquivo:

```text
src/main/resources/application-jpa.properties
```

Para execução local, o projeto utiliza um banco **H2**.

O arquivo `h2-2.3.232.jar` será baixado como dependência. No diretório onde esse `.jar` estiver localizado, execute:

```bash
java -cp h2-2.3.232.jar org.h2.tools.Server -tcp -web -tcpAllowOthers -ifNotExists
```

Esse comando inicia um servidor H2 local, tornando possível a execução do projeto na sua máquina.

### 4. 👤 Usuário administrador inicial

Ao subir a aplicação, um usuário **ADMIN** será inserido automaticamente no banco de dados.

As credenciais estão no arquivo:

```text
src/main/resources/application-jpa.properties
```

através das propriedades:

```properties
usuario-seed.email
usuario-seed.senha
```

Utilize os valores dessas propriedades para realizar o primeiro acesso ao sistema.

> 🔐 Evite versionar senhas e outras credenciais sensíveis em repositórios públicos.

## 📧 JavaMailSender

O **JavaMailSender** é utilizado para o envio de e-mails.

As configurações incluem:

- 📮 Servidor SMTP
- 🔌 Porta
- 👤 Usuário
- 🔑 Senha
- 🔐 Autenticação SMTP
- 🔒 STARTTLS
- ⏱️ Timeouts de conexão, leitura e escrita

As configurações ficam no profile:

```text
javamailsender
```

## 📊 Apache POI

O **Apache POI** é utilizado para geração de arquivos, incluindo arquivos compatíveis com Microsoft Excel, como `.xlsx`.

## 🎨 Interface

A interface utiliza **PrimeFaces + Spring Web + Spring Security**.

Entre os componentes utilizados estão:

- 📋 Tabelas
- 🔎 Filtros
- 📑 Paginação
- 🔃 Ordenação
- 📝 Formulários
- 🪟 Dialogs
- 🔘 Botões
- 📅 Seletores de data
- 📋 Menus

## 💾 Persistência

A persistência utiliza **JPA**.

Para execução local, o banco utilizado é o **H2**.

A configuração está no profile:

```text
jpa
```

e no arquivo:

```text
src/main/resources/application-jpa.properties
```

## ⏰ Spring Scheduling

O projeto utiliza **Spring Scheduling** para execução de rotinas programadas automaticamente, permitindo que determinadas operações sejam executadas em intervalos ou horários definidos.

## 🔐 Segurança

O sistema utiliza **Spring Security** para autenticação e autorização.

Os tipos de usuário utilizados são:

```text
ADMIN
GERENTE
OPERADOR
```

Cada tipo pode possuir permissões diferentes dentro do sistema.

## 🏛️ Clean Architecture

A arquitetura foi estruturada para manter as regras de negócio independentes das tecnologias utilizadas nas camadas externas.

Isso facilita futuras adaptações, por exemplo:

```text
PrimeFaces
    ↓
Outra tecnologia de frontend
```

ou:

```text
H2
 ↓
Outro banco de dados
```

sem exigir, necessariamente, alterações nas regras de negócio.

## 📁 Principais arquivos de configuração

### JavaMailSender

```text
src/main/resources/application-javamailsender.properties
```

Contém as configurações relacionadas ao envio de e-mails.

### JPA

```text
src/main/resources/application-jpa.properties
```

Contém as configurações relacionadas ao banco de dados e também as credenciais do usuário ADMIN inicial:

```properties
usuario-seed.email
usuario-seed.senha
```

## 🎯 Objetivo

O **Convida Já** centraliza o gerenciamento de eventos e convidados, oferecendo recursos para:

- 🎉 Criar e gerenciar eventos
- 👥 Gerenciar convidados
- ✉️ Enviar convites
- ✅ Controlar confirmações de presença
- 🔐 Gerenciar usuários e permissões
- 📊 Consultar informações
- 📄 Exportar dados
- ⏰ Automatizar tarefas

A arquitetura adotada busca manter o sistema organizado, desacoplado e preparado para futuras evoluções.

## 📄 Licença

Consulte a licença e as condições de utilização definidas no repositório do projeto.
