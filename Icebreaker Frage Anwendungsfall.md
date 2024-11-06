#### Anwendungsfall:
KAN-27 Icebreaker Frage

#### Kurzbeschreibung:
Eine zufällige gesprächsanregende Frage taucht für beide Chatpartner auf. Verschiedene Antworten können gewählt werden  

#### Akteur:
Benutzer in der Rolle User1 und User2. Beides Chatpartner

#### Vorbedingung:
User 1 und User 2 wurden von der App gematched.

#### Nachbedingung:
IceBreaker-Frage mit Antworten beider Chatpartner erscheint am Ende des Chats (unter der letzten Nachricht).  

#### Normalverlauf:
1. User 1 und User 2 wird eine IceBreaker-Frage mit Antwortmöglichkeiten gestellt

2. User 1 wählt Antwortmöglichkeit aus und bestätigt ausgewählte Option

3. User 1 sieht den Chatverlauf, mit Anmerkung, dass auf Antwort von User 2 gewartet wird

4. User 2 wählt Antwortmöglichkeit aus und bestätigt ausgewählte Option

5. IceBreaker-Frage und Antworten beider User erscheint als unterste Nachricht

#### Alternativablauf:
1. User 1 und User 2 wird eine IceBreaker-Frage mit Antwortmöglichkeiten gestellt

2. User 1 wählt Antwortmöglichkeit aus und bestätigt ausgewählte Option

3. User 1 sieht den Chatverlauf, mit Anmerkung, dass auf Antwort von User 2 gewartet wird

4. User 2 wählt keine Antwortmöglichkeit aus.

5. User 1 beendet den Chat

6. Icebreakerfrage und Chat wird für User 2 beendet

#### Qualitätsanforderung:
- Anzeige der IceBreaker-Frage im Chat nach der Beantwortung von beiden Usern innerhalb von 5 Sekunden

- IceBreaker-Fragen sind gesprächsanregend

#### Priorität: 2  (0 ist höchste Priorität)
Höhere Priorität: Match zwischen zwei Usern, mit anderer Person chatten