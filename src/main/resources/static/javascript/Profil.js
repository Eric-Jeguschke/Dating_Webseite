// von Eric Jeguschke

function validateForm() {
    let vorname = document.getElementById("vorname").value;
    let nachname = document.getElementById("nachname").value;
    let alter = document.getElementById("alter").value;
    let wohnort = document.getElementById("wohnort").value;
    let geschlecht = document.getElementById("geschlecht").value;
    let fileInput = document.getElementById("file");

    if (!vorname || !nachname || !alter || !wohnort || !geschlecht || wohnort === "Bitte Auswählen..." || geschlecht === "Bitte Auswählen...") {
        alert("Bitte füllen Sie alle Felder aus!");
        return false;
    }

    if (isNaN(alter)) {
        alert("Bitte geben Sie eine gültige Zahl für Alter ein!");
        return false;
    }

    alter = parseInt(alter);

    if (!Number.isInteger(alter)) {
        alert("Komma, for Real?");
        return false;
    }

    return true;
}
