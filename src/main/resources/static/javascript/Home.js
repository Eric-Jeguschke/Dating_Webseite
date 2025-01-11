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
    const alterVon = document.getElementById("Ort").textContent;
}