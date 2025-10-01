# Loan-application-demo
Deploy ready code for loan application

# Loan App (Spring Boot)


## Features
- Create customers
- Create and approve loans
- Postgres-ready
- Dockerfile + Kubernetes manifest included


## Build


### Local (H2)


```bash
mvn spring-boot:run -Dspring-boot.run.profiles=h2
```


### With Postgres (env vars)


Set environment variables or use a .env/CICD secrets:
- DB_HOST
- DB_PORT
- DB_NAME
- DB_USER
- DB_PASSWORD


Build and run:


```bash
mvn clean package
java -jar target/loan-app-1.0.0.jar
```


### Docker


```bash
docker build -t loan-app:1.0.0 .
docker run -e DB_HOST=... -e DB_USER=... -e DB_PASSWORD=... -p 8080:8080 loan-app:1.0.0
```


### Kubernetes


Update image in `k8s/deployment.yml` and apply:


```bash
kubectl apply -f k8s/deployment.yml
```


## Notes
- This is a minimal template. Add authentication, metrics, health checks, monitoring, CI/CD, secrets management for production.
```
