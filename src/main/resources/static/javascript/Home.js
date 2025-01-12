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
    const art = document.getElementById("Beziehungstyp").textContent;
    const geschlecht = document.getElementById("Geschlecht").textContent;
    const ort = document.getElementById("Ort").textContent;
    const alterVon = document.getElementById("AlterVon").textContent;
    const alterBis = document.getElementById("AlterBis").textContent;
    const filter = {
        alterVon: alterVon,
        alterBis: alterBis,
        geschlecht: geschlecht,
        wohnort: ort,
        nutzer: {
            nutzerID: nutzerID // Die Nutzer-ID, die an die Funktion übergeben wurde
        }
    };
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
}

let timerInterval;
let seconds = 0; // Zählvariable für Sekunden

function startTimer() {
    // Verstecke den Button und zeige den Timer an
    document.getElementById('ChatButton').style.display = 'none';
    document.getElementById('timerContainer').style.display = 'block';

    // Timer startet
    timerInterval = setInterval(function() {
        seconds++;
        let minutes = Math.floor(seconds / 60); // Minuten berechnen
        let remainingSeconds = seconds % 60; // Übrige Sekunden berechnen

        // Formatierung auf "00:00"
        let formattedMinutes = minutes < 10 ? '0' + minutes : minutes;
        let formattedSeconds = remainingSeconds < 10 ? '0' + remainingSeconds : remainingSeconds;

        // Timer aktualisieren
        document.getElementById('timer').textContent = formattedMinutes + ':' + formattedSeconds;
    }, 1000); // Jede Sekunde (1000ms) wird der Timer aktualisiert
}