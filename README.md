# Sistema IMC — JSP + Servlet + MySQL
Nome dos partecipantes:
Diya Mustafa Mohammad Shami: RA 2501240
Kerby Charles: RA 2500929
Paulo Vinicius da Cruz Faria: RA 2501483
Luiz Henrique Gonçalves da Silva: RA 2501545
Diego Gonçalves Fernandes Faria: RA 2501113

Projeto inicial para Apache Tomcat 10.1, Java 17 e MySQL.

## 1. Pré-requisitos na VM Ubuntu
- Java JDK 17
- Maven 3
- MySQL Server
- Apache Tomcat 10.1

Confira:
```bash
java -version
mvn -version
systemctl status tomcat10
systemctl status mysql
```

## 2. Criar banco e usuário
Entre no MySQL:
```bash
sudo mysql
```
Execute o conteúdo de `database/sistema_imc.sql`.
O script cria o banco e um usuário local `imc_app`. **Altere a senha de exemplo antes de usar em qualquer ambiente real.**

## 3. Configurar conexão
Edite `src/main/java/br/com/faculdade/imc/util/Conexao.java`:
- banco: `sistema_imc`
- usuário: `imc_app`
- senha: substitua `TroqueEstaSenha123!` pela senha definida no SQL.

## 4. Compilar
Na pasta do projeto:
```bash
mvn clean package
```
O arquivo será criado em:
```text
target/sistema-imc.war
```

## 5. Publicar no Tomcat
Copie o WAR para o diretório webapps do Tomcat. Em instalações Ubuntu por pacote:
```bash
sudo cp target/sistema-imc.war /var/lib/tomcat10/webapps/
sudo systemctl restart tomcat10
```
Se seu Tomcat foi instalado manualmente, o diretório `webapps` pode ser diferente.

Acesse:
```text
http://localhost:8080/sistema-imc/
```

## 6. Primeiro acesso
Use "Criar conta" na tela de login. As senhas são armazenadas com hash BCrypt.
Cada usuário só consulta e registra seus próprios dados.

## Observações
- Este é um esqueleto acadêmico funcional, não um sistema pronto para produção.
- A classificação de IMC exibida é uma referência geral para adultos.
- Configure HTTPS, gestão segura de segredos e controles adicionais antes de qualquer uso real.
