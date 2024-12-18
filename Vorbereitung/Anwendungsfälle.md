## Anwendungsfall 1:
KAN-25 neuer com.example.demo.Chat

#### Kurzbeschreibung:
User startet neuen com.example.demo.Chat mit einer anderen Person und beide beantworten die gleiche Icebreaker-Frage.

#### Akteur:
Benutzer in der Rolle User 1 und Chatpartner in der Rolle User 2.

#### Vorbedingung:
User 1 und User 2 wurden von der App gematched.

#### Nachbedingung:
User 1 und User 2 können miteinander chatten mit eingeblendeter IceBreaker-Frage am Anfang des Chats.

#### Normalverlauf:
1. User 1 und User 2 wird eine IceBreaker-Frage mit Antwortmöglichkeiten gestellt
2. User 1 wählt Antwortmöglichkeit aus (Reihenfolge 2 und 3 ist beliebig)
3. User 2 wählt Antwortmöglichkeit aus
4. Beide bestätigen die ausgewählte Option
5. System startet neuen com.example.demo.Chat mit IceBreaker-Frage und Antworten beider User als erste Nachricht

#### Alternativablauf:
1. User 1 or User 2 wählt innerhalb von 2 Minuten keine Antwortmöglichkeit aus
2. Meldung M1 wird angezeigt: „Mindestens ein User hat keine Antwortmöglichkeit gewählt“
3. com.example.demo.Match wird aufgelöst

#### Qualitätsanforderung:
- IceBreaker-Frage wird bei beiden Usern gleichzeitg angezeigt. Zeitdifferenz < 5 Sekunden
- Anzeige der IceBreaker-Frage im com.example.demo.Chat nach der Beantwortung von beiden Usern innerhalb von 5 Sekunden
- IceBreaker-Fragen sind gesprächsanregend

#### Priorität: 2  (0 ist höchste Priorität)
Höhere Priorität: com.example.demo.Match zwischen zwei Usern, mit anderer Person chatten

## Anwendungsfall 2:
KAN-28 com.example.demo.Match finden

#### Kurzbeschreibung:
User sucht neues com.example.demo.Match

#### Akteur:
Benutzer in der Rolle User 1

#### Vorbedingung:
User hat ein Profil erstellt und Filter eingestellt

#### Nachbedingung:
Ein neuer com.example.demo.Chat wird für den User erstellt

#### Normalverlauf:
1. User klickt auf den Button "com.example.demo.Match finden"
2. System sucht nach anderen Usern im Status "com.example.demo.Match finden"
3. System findet User, die den Filtern von User 1 entsprechen
4. System prüft, ob User 1 den Filtern der gefundenen User entspricht
5. Bei der ersten Übereinstimmung hat das System ein com.example.demo.Match gefunden
6. User 1 und der gefundene User werden von System gematched

#### Alternativablauf:
1. User klickt auf den Button "com.example.demo.Match finden"
2. System sucht nach anderen Usern im Status "com.example.demo.Match finden"
3. System findet keine User, die den Filtern von User 1 entsprechen
4. Meldung M2 wird angezeigt: „Momentan gibt es keine passenden Matches für dich. Probiere es später  
   erneut oder erweitere deine Filter.“
5. User 1 bleibt im Status "com.example.demo.Match finden" und kann die Suche manuell abbrechen

#### Qualitätsanforderung:
Such-Algorithmus muss zuverlässig funktionieren
möglichst geringe Laufzeit

#### Priorität: 2

## Anwendungsfall 3:
KAN-29 Profil Erstellen

#### Kurzbeschreibung:
User ist neu auf der Website und legt sich ein Steckbrief an mit persönlichen Daten, Hobbys, etc., die andere User sehen können.

#### Akteur:
Benutzer in der Rolle User 1

#### Vorbedingung:
User 1 betritt die Website und drückt auf "Profil erstellen"

#### Nachbedingung:
User 1 hat ein Profil erstellt, in dem Daten über ihn stehen und die andere Benutzer einsehen können

#### Normalverlauf:
1. User 1 klickt auf "Profil erstellen"
2. User 1 füllt den vorgegebenen pflicht Steckbrief aus (Bild/er, Alter, Geschlecht, Beziehungsart)
3. User 1 kann die optionalen Felder ausfüllen (Hobbys, Interessen, Pronomen, Beruf, ...)
4. Sobald User 1 mit Schritt 3 und 4 fertig ist, drückt er auf "Erstellen" und hat damit sein Nutzerprofil erstellt

#### Alternativablauf:
1. Der Benutzer hat keine Alternative, da man ohne Nutzerprofil nicht mit Anderen schreiben kann und damit auch in der App nicht weit kommt
2. Der Benutzer kann unzulässige Zeichen eingeben
   -> Meldung M3 wird angezeigt "Unzulässige Zeichen"
   -> Profil wird nicht erstellt, bis der User dies ändert

#### Qualitätsanforderung:
Unzulässige Zeichen erkennen, als Folge die Erstellung nicht zulassen

#### Priorität: 1
Höhere Priorität: Ohne Nutzerprofil ist kein Matchen möglich.

## Anwendungsfall 4:
KAN-29  Nutzerbildenthüllung

#### Kurzbeschreibung:
Im Laufe des Chats wird das Nutzerbild beider User enthüllt

#### Akteur:
Benutzer in der Rolle User 1 und Chatpartner in der Rolle User 2.

#### Vorbedingung:
User 1 und User 2 wurden von der App gematched.

#### Nachbedingung:
Bild von User 1 und User 2 ist besser erkennbar.

#### Normalverlauf:
1. User 1 und User 2 schreiben in den com.example.demo.Chat.
2. Bilder von beiden Usern werden succesive schärfer.

#### Alternativablauf:
1. Überwiegend User 1 (oder User 2) schreibt in den com.example.demo.Chat
2. Bilder verändern sich nicht.

#### Qualitätsanforderung:
- Bildänderung wird gleichzeitg bei beiden Usern angezeigt. Zeitdifferenz < 5 Sekunden

#### Priorität: 3  (0 ist höchste Priorität)

## Anwendungsfall 5:
KAN-27 Icebreaker Frage

#### Kurzbeschreibung:
Eine zufällige Gesprächsanregende Frage taucht für beide Chatpartner auf. Verschiedene Antworten können gewählt werden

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

5. IceBreaker-Frage und Antworten beider User erscheint als erste Nachricht

#### Alternativablauf:
1. User 1 und User 2 wird eine IceBreaker-Frage mit Antwortmöglichkeiten gestellt

2. User 1 wählt Antwortmöglichkeit aus und bestätigt ausgewählte Option

3. User 1 sieht den Chatverlauf, mit Anmerkung, dass auf Antwort von User 2 gewartet wird

4. User 2 wählt keine Antwortmöglichkeit aus.

5. User 1 beendet den com.example.demo.Chat

6. Icebreaker-Frage und com.example.demo.Chat wird für User 2 beendet

#### Qualitätsanforderung:
- Anzeige der IceBreaker-Frage im com.example.demo.Chat nach der Beantwortung von beiden Usern innerhalb von 5 Sekunden

- IceBreaker-Fragen sind gesprächsanregend

#### Priorität: 2