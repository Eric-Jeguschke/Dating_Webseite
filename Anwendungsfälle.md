### Anwendungsfall 1:
KAN-25 neuer Chat

#### Kurzbeschreibung:
User startet neuen Chat mit einer anderen Person und beide beantworten die gleiche Icebreaker-Frage.

#### Akteur:
Benutzer in der Rolle User 1 und Chatpartner in der Rolle User 2

#### Vorbedingung:
User 1 und User 2 wurden von der App gematched

#### Nachbedingung:
User 1 und User 2 können miteinander chatten mit eingeblendeter IceBreaker-Frage am Anfang des Chats

#### Normalverlauf:
1. User 1 und User 2 wird eine IceBreaker-Frage mit Antwortmöglichkeiten gestellt
2. User 1 wählt Antwortmöglichkeit aus (Reihenfolge 2 und 3 ist beliebig)
3. User 2 wählt Antwortmöglichkeit aus
4. Beide bestätigen die ausgewählte Option
5. System startet neuen Chat mit IceBreaker-Frage und Antworten beider User als erste Nachricht

#### Alternativablauf:
1. User 1 or User 2 wählt innerhalb von 2 Minuten keine Antwortmöglichkeit aus
2. Meldung M1 wird angezeigt: „Mindestens ein User hat keine Antwortmöglichkeit gewählt“
3. Match wird aufgelöst

#### Qualitätsanforderung:
- IceBreaker-Frage wird bei beiden Usern gleichzeitg angezeigt. Zeitdifferenz < 5 Sekunden
- Anzeige der IceBreaker-Frage im Chat nach der Beantwortung von beiden Usern innerhalb von 5 Sekunden
- IceBreaker-Fragen sind gesprächsanregend

#### Priorität: 2 (0 ist höchste Priorität)
Höhere Priorität: Match zwischen zwei Usern, mit anderer Person chatten
  
  
### Anwendungsfall 2:
KAN-28 Match finden

#### Kurzbeschreibung:
Algorithmus sucht ein Match für den Benutzer

#### Akteur:
Benutzer in der Rolle User 1

#### Vorbedingung:
User hat ein Profil erstellt und Filter eingestellt

#### Nachbedingung:
Ein neuer Chat wird für den User erstellt

#### Normalverlauf:
1. User klickt auf den Button "Match finden"
2. System sucht nach anderen Usern im Status "Match finden"
3. System findet User, die den Filtern von User 1 entsprechen
4. System prüft, ob User 1 den Filtern der gefundenen User entspricht
5. Bei der ersten Übereinstimmung hat das System ein Match gefunden
6. User 1 und der gefundene User werden von System gematched

#### Alternativablauf:
1. User klickt auf den Button "Match finden"
2. System sucht nach anderen Usern im Status "Match finden"
3. System findet keine User, die den Filtern von User 1 entsprechen
4. Meldung M2 wird angezeigt: „Momentan gibt es keine passenden Matches für dich. Probiere es später  
   erneut oder erweitere deine Filter.“

#### Qualitätsanforderung:
- Such-Algorithmus muss zuverlässig funktionieren
- möglichst geringe Laufzeit 

#### Priorität: 0