// von Philip Neugebauer und Eric Jeguschke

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
    const art = document.getElementById("beziehungstyp").value;
    const geschlecht = document.getElementById("geschlecht").value;
    const ort = document.getElementById("wohnort").value;
    const alterVon = document.getElementById("alterVon").value;
    const alterBis = document.getElementById("alterBis").value;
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
    // Sende die Anfrage an den Spring-Backend-Controller
    fetch("http://localhost:8080/match/find", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(filter) // Konvertiere das JSON-Objekt in einen String
    })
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

    if (!beziehungstyp || !geschlecht || !wohnort || !alterVon || !alterBis || wohnort === "Bitte Auswählen..."|| beziehungstyp === "Bitte Auswählen..."|| geschlecht === "Bitte Auswählen...") {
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



document.addEventListener("DOMContentLoaded", () => {
    // 2 Sekunden Interval für die Prüfung, ob ein Match vorhanden ist
    setInterval(() => checkMatchStatus(), 2000);

    document.getElementById("FilterForm").addEventListener("submit", (event) => {
        if (!validateForm()) {
            event.preventDefault();
        }
    });
});

async function checkMatchStatus() {
    try {
        const response = await fetch("/hasChatSessionNew");
        if (!response.ok) {
            console.error("Fehler beim Abrufen des IceBreakers", response);
            return;
        }
        const status = await response.text();
        if (status === "true") {
            window.location.href = "/iceBreakerFrage/newIceBreakerHome";
        }

    } catch (error) {
        console.error("Fehler beim Überprüfen des Match-Status:", error);
    }
}
