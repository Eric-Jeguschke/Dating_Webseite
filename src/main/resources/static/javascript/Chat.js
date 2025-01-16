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

document.querySelector('#aufloesenButton')?.addEventListener('click', function (event) {
    event.preventDefault();
    const chatId = document.getElementById("chatId").value;
    if (confirm('Möchten Sie das Match wirklich auflösen?')) {
        fetch(`/api/chat/delete?id=${chatId}`, {
            method: 'DELETE'
        }).then(response => {
            if (response.ok) {
                window.location.href = '/home';
            } else {
                alert('fehler beim auflösen des matches');
            }
        }).catch(error => {
            console.error(error);
        });
    }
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
            alert(`nachricht konnte nicht gesendet werden, status: ${response.status}`);
            sendenButton.disabled = false;
            return;
        }
        await updateMessages(chatId, chatpartnerId);
        const messagesContainer = document.getElementById("Nachrichten");
        messagesContainer.scrollTop = messagesContainer.scrollHeight;
        messageFeld.value = "";
    } catch (error) {
        alert("nachricht konnte nicht gesendet werden");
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
        updateBlur(chatId);

        checkIceBreakerStatus();
    } catch (error) {
        alert("nachrichten konnten nicht abgerufen werden");
    }
}

async function updateBlur(chatId) {
    try {
        const blurResponse = await fetch(`/api/chat/blur/${chatId}`);
        if (!blurResponse.ok) {
            console.error("blur konnte nicht abgerufen werden");
            return;
        }
        const blurValue = await blurResponse.json();
        const profileImage = document.getElementById("blurredProfil");
        profileImage.style.filter = `blur(${blurValue}px)`;
    } catch (error) {
        console.error("fehler beim abrufen des blurs:", error);
    }
}

async function checkIceBreakerStatus() {
    try {
        const response = await fetch("/iceBreakerFrage/checkIceBreakerNew");

        if (!response.ok) {
            console.error("Fehler beim Abrufen des IceBreakers", response);
            return;
        }

        const iceBreakerStatus = await response.text();
        if (iceBreakerStatus === "IceBreakerFrage") {
            window.location.href = "/iceBreakerFrage/show";
        } else if (iceBreakerStatus === "/home") {
            window.location.href = "/home";
        }

    } catch (error) {
        console.error("Fehler bei der Anfrage zu checkIceBreakerNew:", error);
    }
}