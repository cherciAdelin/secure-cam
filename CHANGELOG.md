# Changelog

## [1.0.0] - 2026-12-08
### Adăugat
* Stream video MJPEG live vizibil în browser, protejat prin HTTPS (TLS) și autentificare cu utilizator și parolă.
* Suport dual pentru sursa video: cameră web laptop (`LAPTOP`) și mod fără hardware (`SIMULATED`).
* Detecție de mișcare bazată pe diferența de luminozitate între cadre, cu salvare automată JPG și alertă Webhook.
* Generare de link-uri temporare cu expirare automată în timpul redării.
* Limitare a încercărilor de autentificare (blocare IP pentru 60s după 5 parole greșite).
* Configurare CI (GitHub Actions) și containerizare Docker (`Dockerfile` + `docker-compose.yml`).