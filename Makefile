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
	@printf "Setup target will install dependencies once apps/backend and apps/frontend are implemented.\n"

dev:
	@printf "Dev target will run local app processes once the MVP is implemented.\n"

test:
	@printf "Test target will run backend and frontend checks once the MVP is implemented.\n"

lint:
	@printf "Lint target will run static checks once the MVP is implemented.\n"

build:
	@printf "Build target will build apps once the MVP is implemented.\n"

docker-up:
	@printf "Docker Compose stack will be available after the local-dev phase.\n"

docker-down:
	@printf "Docker Compose stack will be available after the local-dev phase.\n"

logs:
	@printf "Docker Compose logs will be available after the local-dev phase.\n"
