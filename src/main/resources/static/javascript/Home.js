function getChat() {
    if (hasChat()) {

    }
}

function hasChat() {
    return false
}

function updateSlider(slider, sliederValue, anhang) {
    const s = document.getElementById(slider);
    const sV = document.getElementById(sliederValue);
    sV.textContent = s.value + anhang;
}

function matchSuchen(nutzerID) {
    const art = document.getElementById("Beziehungstyp").value;
    const geschlecht = document.getElementById("Geschlecht").value;
    const ort = document.getElementById("Ort").value;
    const alterVon = document.getElementById("AlterVon").value;
    const alterBis = document.getElementById("AlterBis").value;
    const filter = {
        beziehungstyp: art,
        geschlecht: geschlecht,
        alterVon: alterVon,
        alterBis: alterBis,
        wohnort: ort,
        nutzer: {
            nutzerID: nutzerID // Die Nutzer-ID, die an die Funktion übergeben wurde
        }
    };
    // Sicherstellen, dass der Listener nur einmal hinzugefügt wird
    const button = document.getElementById('MatchSuchen');
    if (!button.dataset.listenerAdded) {
        button.addEventListener('click', async () => {
            fetch("http://localhost:8080/match/find", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(filter) // JSON-Daten senden
            })
                .then(response => {
                    if (!response.ok) {
                        throw new Error("Fehler beim Senden der Anfrage: " + response.statusText);
                    }
                    return response.text(); // Erwartet Text-Antwort vom Server
                })
                .then(data => {
                    console.log("Antwort vom Server:", data); // Server-Antwort in der Konsole
                    alert(data); // Zeige die Antwort dem Nutzer
                })
                .catch(error => {
                    console.error("Fehler:", error); // Fehler im Client loggen
                    alert("Es ist ein Fehler aufgetreten: " + error.message);
                });
        })
    }
}

function startTimer() {
    let timerInterval;
    let seconds = 0;

    document.getElementById("MatchSuchen").style.display = "none";
    document.getElementById("timerContainer").style.display = "block";

    timerInterval = setInterval(function() {
        seconds++;
        // Variablen definieren
        let minutes = Math.floor(seconds / 60);
        let remainingSeconds = seconds % 60;

        // Formatierung auf "00:00"
        let formattedMinutes = minutes < 10 ? "0" + minutes : minutes;
        let formattedSeconds = remainingSeconds < 10 ? "0" + remainingSeconds : remainingSeconds;

        // Timer aktualisieren
        document.getElementById("timer").textContent = formattedMinutes + ":" + formattedSeconds;
    }, 1000); // Alle 1000ms (1 Sekunde) wird der Timer aktualisiert
}

function validateForm() {
    let beziehungstyp = document.getElementById("Beziehungstyp").value;
    let geschlecht = document.getElementById("Geschlecht").value;
    let wohnort = document.getElementById("Ort").value;
    let alterVon = document.getElementById("AlterVon").value;
    let alterBis = document.getElementById("AlterBis").value;

    if (!beziehungstyp || !geschlecht || !wohnort || !alterVon || !alterBis) {
        alert("Bitte füllen Sie alle Felder aus!");
        return false;
    }

    if (isNaN(alterVon) || isNaN(alterBis)) {
        alert("Bitte geben Sie gültige Zahlen für 'alterVon' und 'alterBis' ein!");
        return false;
    }

    alterV = parseInt(alterVon);
    alterB = parseInt(alterBis);

    if (!Number.isInteger(alterV) || !Number.isInteger(alterB)) {
        alert("Bitte geben Sie eine gültige ganze Zahlen für 'Alter von' und 'Alter bis' ein!");
        return false;
    }

    if (alterV > alterB) {
        alert("'vonAlter' darf nicht größer sein als 'bisAlter'!");
        return false;
    }

    startTimer();
    return true;
}