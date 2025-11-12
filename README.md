# deepsurvey (LojaZap-style starter)

Projeto Spring Boot pronto para executar localmente com MySQL.

## Requisitos
- Java 17+
- Maven
- MySQL (crie o banco `deepsurvey`)

## Criar o banco
No MySQL:
```sql
CREATE DATABASE deepsurvey CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

Usuário e senha usados (conforme solicitado):
- user: root
- password: root

## Como rodar
1. Ajuste `src/main/resources/application.properties` caso sua credencial seja diferente.
2. Rodar no Windows:
```bat
run.bat
```
ou usar:
```bash
mvn spring-boot:run
```

3. Acesse: http://localhost:8080

## Admin
- Painel admin: http://localhost:8080/admin
- No admin você pode adicionar/excluir produtos e configurar o número de WhatsApp (que será salvo no banco e usado no checkout).

