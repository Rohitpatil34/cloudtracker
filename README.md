# CloudTracker

A small full-stack app for tracking simulated cloud instances, built to demonstrate containerization and a basic CI/CD and Kubernetes workflow.

## Tech stack
- Backend: Java 17, Spring Boot 3, Spring Data JPA, Actuator health probes
- Database: MySQL 8
- Frontend: HTML/JS served by nginx (reverse proxy to the API)
- DevOps: Docker (multi-stage builds), Docker Compose, GitHub Actions, Kubernetes, Bash

## Run with Docker Compose
```bash
cp .env.example .env     # optional: set DB_PASSWORD
./scripts/deploy.sh      # or: docker compose up --build
```
Open http://localhost:3000

## API
| Method | Path | Description |
|---|---|---|
| GET | /api/instances | List instances |
| POST | /api/instances | Create (`name`, `region`) |
| PUT | /api/instances/{id}/toggle | Start or stop |
| DELETE | /api/instances/{id} | Delete |

## Kubernetes (minikube)
```bash
# set YOUR_DOCKERHUB_USERNAME in k8s/app.yaml first
minikube start
kubectl apply -f k8s/app.yaml
kubectl get pods
minikube service frontend --url
```

## CI/CD
Every push to `main` builds both images and pushes them to Docker Hub via GitHub Actions. Add the repo secrets `DOCKERHUB_USERNAME` and `DOCKERHUB_TOKEN`.
