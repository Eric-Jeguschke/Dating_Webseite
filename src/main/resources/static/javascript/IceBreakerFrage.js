// von Eric Jeguschke
window.onload = function () {
    var oldUrl = document.referrer;

    if (oldUrl.includes("/chat")) {
        document.getElementById("popupMatchFound").style.visibility = "hidden";
    } else {
        document.getElementById('popUpIceBreaker-Frage').style.visibility = "hidden";
    }

    // Das ist ein Event-Listener
    document.getElementById("weiterButton").onclick = function () {
        document.getElementById("popupMatchFound").style.visibility = "hidden";
        document.getElementById("popUpIceBreaker-Frage").style.visibility = "visible";  // Popup sichtbar machen
    };
}