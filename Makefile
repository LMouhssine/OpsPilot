SHELL := /bin/sh

.PHONY: help setup dev test lint build docker-up docker-down logs

help:
	@printf "OpsPilot commands:\n"
	@printf "  make setup       Install or prepare local dependencies\n"
	@printf "  make dev         Run local development services\n"
	@printf "  make test        Run backend and frontend tests\n"
	@printf "  make lint        Run linters and static checks\n"
	@printf "  make build       Build backend and frontend\n"
	@printf "  make docker-up   Start Docker Compose stack\n"
	@printf "  make docker-down Stop Docker Compose stack\n"
	@printf "  make logs        Tail Docker Compose logs\n"

setup:
	cd apps/frontend && npm ci
	cd apps/backend && mvn -B -DskipTests package

dev:
	docker compose up --build

test:
	cd apps/backend && mvn test
	cd apps/frontend && npm run test

lint:
	cd apps/frontend && npm run lint

build:
	cd apps/backend && mvn -B package
	cd apps/frontend && npm run build

docker-up:
	docker compose up --build -d

docker-down:
	docker compose down

logs:
	docker compose logs -f
