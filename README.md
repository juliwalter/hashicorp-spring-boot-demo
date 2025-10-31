# HashiCorp Vault Example

This is a minimal example demonstrating how to integrate HashiCorp Vault into a Spring Boot application for managing
secrets.

## Runtime Dependencies

This project uses HashiCorp Vault to store secrets for the Spring Boot server. A Docker Compose file is provided in the
docker subdirectory. To start Vault, run:

```bash
cd docker
docker compose up -d
```

Vault will now be running, and the application is ready to start.

## Start application

If you're using `IntelliJ IDEA` you can simply use the `App` run configuration provided in the repository. Otherwise use

``` bash
mvn clean spring-boot:run
```

## Configure HashiCorp Vault

HashiCorp Vault provides a secret management in the [user interface](http://localhost:8201/ui). To access the secret
management authenticate with token `root-token` and navigate to `Secret Engines` and select `kv/myapp`. Inside this
secret store one can find 4 preconfigured secrets

* credentialsService1.password
* credentialsService1.username
* credentialsService2.password
* credentialsService2.username

the Spring Boot Application is aware of. Feel free to change the values to the given keys as the Spring Boot Server
fetches the current state of the secrets frequently by
executing [CredentialRefreshingTask.java](src/main/java/com/example/task/CredentialRefreshingTask.java) as a timer task. 

## Check secrets in the App

One can check live which config state the application holds by using the endpoint provided by the [ConfigurationController.java](src/main/java/com/example/controller/ConfigurationController.java). 

``` bash
curl -G http://localhost:8080/config -d id=1
```