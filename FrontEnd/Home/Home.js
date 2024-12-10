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