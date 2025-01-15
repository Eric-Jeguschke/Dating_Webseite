function bildInDatenbank(nutzerID) {
    const formData = new FormData();
    const fileInput = document.getElementById("file");

    if (fileInput.files.length > 0) {
        formData.append("file", fileInput.files[0]);
    }

    fetch("http://localhost:8080/upload/nutzerBild", {
        method: "POST",
        body: formData, nutzerID // Sende das FormData-Objekt
    })
        .then(response => response.json())
        .then(data => {
            console.log("Antwort vom Server:", data);
            alert("Bild erfolgreich hochgeladen!");
        })
        .catch(error => {
            console.error("Fehler:", error);
            alert("Fehler beim Hochladen des Bildes.");
        });
}