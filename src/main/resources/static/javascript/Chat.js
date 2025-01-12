async function sendMessage(event) {
    event.preventDefault();
    const chatIdField = document.getElementById("chatId");
    const messageField = document.getElementById("Textfeld");
    if (!chatIdField || !messageField) {
        console.error("irgendwas fehlt");
        return;
    }
    const chatId = chatIdField.value;
    const message = messageField.value.trim();
    if (!chatId || !message) {
        alert("irgendwas fehlt vol.2");
        return;
    }
    try {
        const response = await fetch("/api/chat/send", {
            method: 'POST',
            headers: {
                'Content-Type': 'application/x-www-form-urlencoded'
            },
            body: new URLSearchParams({
                id: chatId,
                message: message
            })
        });
        if (!response.ok) {
            console.error("fehler beim senden der nachricht vol.2");
            alert("nachricht konnte nicht gesendet werden vol.2");
            return;
        }
        await updateMessages(chatId);
        messageField.value = "";
    } catch (error) {
        console.error("fehler beim senden der nachricht");
        alert("nachricht konnte nicht gesendet werden");
    }
}

async function updateMessages(chatId) {
    try {
        const response = await fetch("/api/chat/messages?id=${chatId}");
        if (!response.ok) {
            console.error("fehler beim updaten der nachrichten");
            alert("nachrichten konnten nicht abgerufen werden.");
            return;
        }
        const messages = await response.json();
        const messagesContainer = document.getElementById("Nachrichten");
        if (!messagesContainer) {
            console.error("Nachrichten-Container (#Nachrichten) nicht gefunden.");
            return;
        }
        messagesContainer.innerHTML = '';
        messages.forEach(message => {
            const messageDiv = document.createElement("div");
            messageDiv.className =
                message.sender === '1'
                    ? 'nachricht-right'
                    : message.sender === '2'
                        ? 'nachricht-left'
                        : 'nachricht-center';
            const messageText = document.createElement("p");
            messageText.textContent = message.show || "keine nachricht verfügbar";
            messageDiv.appendChild(messageText);
            messagesContainer.appendChild(messageDiv);
        });
        messagesContainer.scrollTop = messagesContainer.scrollHeight;
    } catch (error) {
        console.error("fehler beim updaten der nachrichten");
        alert("nachrichten konnten nicht abgerufen werden.");
    }
}