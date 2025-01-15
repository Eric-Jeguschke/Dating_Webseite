// Autor: Paul Kretzschmar

document.addEventListener("DOMContentLoaded", () => {
    const chatId = document.getElementById("chatId").value;
    const chatpartnerId = document.getElementById("chatpartnerId").value;
    const sendenButton = document.getElementById("sendButton");
    updateMessages(chatId, chatpartnerId);
    document.getElementById("Form").addEventListener("submit", (event) => {
        sendMessage(event, sendenButton, chatpartnerId);
    });
    // einfache lösung mit intervallen
    setInterval(() => updateMessages(chatId, chatpartnerId), 2000);
    // coolere lösung mit websocket, um nachrichten direkt zu empfangen (funktioniert noch nicht)
    const socket = new WebSocket(`ws://localhost:8080/chat/${chatId}`);
    socket.addEventListener("message", (event) => {
        updateMessages(chatId, chatpartnerId);
    });
});

async function sendMessage(event, sendenButton, chatpartnerId) {
    event.preventDefault();
    sendenButton.disabled = true;
    const chatIdFeld = document.getElementById("chatId");
    const messageFeld = document.getElementById("Textfeld");
    if (!chatIdFeld || !messageFeld) {
        console.error("irgendwas fehlt");
        sendenButton.disabled = false;
        return;
    }
    const chatId = chatIdFeld.value;
    const message = messageFeld.value.trim();
    if (!chatId || !message || message.length > 500) {
        console.error("irgendwas fehlt, oder zu lang");
        sendenButton.disabled = false;
        return;
    }
    try {
        const response = await fetch("/api/chat/send", {
            method: 'POST',
            headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
            body: new URLSearchParams({ id: chatId, message: message })
        });
        if (!response.ok) {
            console.error("Fehler beim Senden:", response.status);
            alert(`Nachricht konnte nicht gesendet werden. Status: ${response.status}`);
            sendenButton.disabled = false;
            return;
        }
        await updateMessages(chatId, chatpartnerId);
        messageFeld.value = "";
    } catch (error) {
        alert("Nachricht konnte nicht gesendet werden.");
    } finally {
        sendenButton.disabled = false;
    }
}

async function updateMessages(chatId, chatpartnerId) {
    try {
        const response = await fetch(`/api/chat/messages?id=${chatId}`);
        if (!response.ok) {
            alert("nachrichten konnten nicht gefetched werden");
            return;
        }
        const messages = await response.json();
        const messagesContainer = document.getElementById("Nachrichten");
        messagesContainer.innerHTML = "";
        messages.forEach(nachricht => {
            const messageElement = document.createElement("div");
            if (nachricht.sender === 0) {
                messageElement.className = "nachricht-center";
            } else if (nachricht.sender == chatpartnerId) {
                messageElement.className = "nachricht-left";
            } else {
                messageElement.className = "nachricht-right";
            }
            const textElement = document.createElement("p");
            textElement.innerHTML = nachricht.message.replace(/\n/g, "<br>");
            messageElement.appendChild(textElement);
            messagesContainer.appendChild(messageElement);
        });
        messagesContainer.scrollTop = messagesContainer.scrollHeight;
    } catch (error) {
        alert("nachrichten konnten nicht abgerufen werden");
    }
}