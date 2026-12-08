# SecureCam — Cameră de supraveghere cu stream securizat

Aplicație Java (Spring Boot) care oferă un flux video MJPEG live securizat prin HTTPS, autentificare cu utilizator și parolă, detecție de mișcare cu salvare automată a capturilor, notificări prin Webhook, link-uri de acces temporare și protecție împotriva atacurilor de tip brute-force.

---

## Funcționalități principale

* **Achiziție video multi-sursă (`LAPTOP` / `SIMULATED`):** Preluare cadre live de la camera web a laptopului prin `webcam-capture` sau generare sintetică de cadre pentru rulare fără hardware (în Docker / CI).
* **Stream video MJPEG live:** Transmisie continuă peste HTTP/HTTPS redată nativ în browser.
* **Securitate și control acces:**
  * Comunicație criptată prin **HTTPS (TLS)** folosind certificat PKCS12.
  * Autentificare cu utilizator și parolă.
  * **Protecție Brute-Force:** Blocarea temporară a adreselor IP după 5 încercări consecutive eșuate de autentificare.
  * **Link-uri temporare:** Generare de URL-uri cu token UUID valabile un număr configurabil de secunde, cu oprire automată a fluxului la expirare.
* **Detecție de mișcare și alerte:** Analiză periodică a diferențelor de luminozitate între cadre consecutive, salvare automată a imaginilor în `./captures` și trimitere asincronă de notificări HTTP `POST` către un Webhook configurat.

---

## Rulare cu Docker (Mod Simulat — fără cameră fizică)

Implicit, containerul Docker pornește în modul `SIMULATED`, fără a necesita acces la camera web fizică:

```bash
docker compose up --build
```

* **URL aplicație:** `https://localhost:8443/` *(acceptați avertismentul browserului pentru certificatul self-signed)*
* **Credențiale implicite:** utilizator `admin`, parolă `admin123`
* **Capturi salvate:** imaginile generate la detecția de mișcare sunt persistate local în folderul `./captures`.

---

## Rulare locală cu camera laptopului

1. Deschideți `src/main/resources/application.properties` și verificați configurarea:
   ```properties
   camera.mode=LAPTOP
   motion.captures-dir=captures
   motion.webhook-url=
   ```
   *(Opțional, completați `motion.webhook-url` cu un URL de Discord Webhook sau `webhook.site` pentru a primi alerte la detectarea mișcării).*
2. Porniți aplicația din IntelliJ IDEA, Eclipse sau orice alt IDE (`Main.java` / `MainApp.java`) sau din terminal cu Maven:
   ```bash
   mvn spring-boot:run
   ```
3. Accesați `https://localhost:8443/` în browser.

---

## Verificare și teste automate

Proiectul include teste unitare JUnit, compilare strictă fără warning-uri și analiză statică prin SpotBugs:

```bash
mvn clean verify spotbugs:check
```

---

## Cum am folosit AI

* **La ce m-a ajutat:** Structurarea configurării `Spring Security` împreună cu filtrul custom pentru limitarea încercărilor de login, formatarea header-elor protocolului MJPEG, configurarea multi-stage pentru `Dockerfile` și definirea pipeline-ului de CI în GitHub Actions.
* **Unde a greșit / ce a trebuit ajustat manual:**
  * Varianta inițială a algoritmului de detecție a mișcării parcurgea fiecare pixel al imaginii cu un prag de diferență prea ridicat, ceea ce încetinea stream-ul pe camera reală a laptopului; am optimizat verificarea parcurgând imaginea din 4 în 4 pixeli și am calibrat pragul de luminozitate și intervalul de cooldown.
  * La expirarea unui link temporar, browserul păstra ultimul cadru înghețat pe ecran; am modificat `StreamController` astfel încât serverul să trimită explicit un cadru final de notificare înainte de închiderea conexiunii.