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
            alert("nachricht konnte nicht gesendet werden");
            return;
        }
        await updateMessages(chatId);
        messageField.value = "";
    } catch (error) {
        alert("nachricht konnte nicht gesendet werden");
    }
}

async function updateMessages(chatId) {
    try {
        const response = await fetch(`/api/chat/messages?id=${chatId}`);
        if (!response.ok) {
            alert("nachrichten konnten nicht abgerufen werden");
            return;
        }
        const newMessagesHtml = await response.text();
        const messagesContainer = document.getElementById("Nachrichten");
        if (!messagesContainer) {
            alert("Nachrichten-Container (#Nachrichten) nicht gefunden");
            return;
        }
        messagesContainer.innerHTML += newMessagesHtml;
        messagesContainer.scrollTop = messagesContainer.scrollHeight;
    } catch (error) {
        alert("nachrichten konnten nicht abgerufen werden");
    }
}