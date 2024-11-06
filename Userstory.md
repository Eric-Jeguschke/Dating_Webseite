## Userstories

#### User Story Vorlage:  
Als (Persona) möchte ich (Wunsch) haben, um (Nutzen) zu erzielen.

#### Userstory 1:  
Sophia ist 19, studiert ITD und ist neu in der Stadt und ohne Anbindung.  
Sie möchte neue Freunde außerhalb Ihres Studienganges kennenlernen.  
Außerdem legt viel wert auf Gespräche und weniger aufs Aussehen.  
Die App wurde ihr von anderen Freunden empfohlen, die jetzt woanders wohnen.  
Sie ist etwas unkreativ und die IceBreaker helfen, um trotzdem interessante Gespräche zu führen.  

##### Steckbrief zu Sophia:
Name:   Sophia
Role:   Student

#### Userstory 2:  
Philipe  ist 18 und ein Azubi in einer IT-Firma. Er möchte gerne eine Freundin finden,  
aber von seinen 15 Arbeitskollegen gibt es nur 2 Mädchen in seinem Alter, die bereits einen Freund haben.  
Er hat bereits schon Erfahrung mit Tinder gemacht. Dort hat er schon viele Girls geliked, aber dennoch kein Match bekommen.  
Deswegen sucht er eine neue App, die weniger oberflächlich ist.  
Er sucht im Browser nach einer App, die besser als Tinder ist und kommt auf einen Artikel von der Bild.  
In diesem wird die neu veröffentlichte IceBreaker-WebSeite vorgestellt.  
Er findet es an der WebSeite schön, dass seine Bilder nicht von jeder Person gesehen werden kann,  
sondern nur von Personen, die er schon besser kennt.

#### Userstory 3:  
Eden ist 28 und arbeitet in Hamburg.  
Er kommt mit den Leuten in seiner Firma nicht so gut klar (großer Altersunterschied).  
Seine Freunde haben weniger Zeit (Kinder bekommen).  
Sucht Online-Bekanntschaften (Treffen optional) (Egal ob freundschaftlich oder romantisch)   
und möchte seine Zeit mit interessanten Gesprächen mit neuen Leuten verbringen.

#### Userstory 1 verbessert:  
Als 19 jährige Studentin möchte ich interessante Gespräche mithilfe von Icebreakern über alle  
mögliche Themen führen, um neue Freunde außerhalb meines Studiengangs zu finden und mich in der  
neuen Stadt besser zu vernetzen.  

#### Userstory 2 verbessert:  
Als 18 jähriger Azubi in einer IT-Firma möchte ich eine App, bei der man mein Profilbild nicht  
direkt sieht und ich dadurch intensivere Gespräche mit einer Chatpartnerin führen kann.  

#### Userstory 3 verbessert:  
Als 28 jähriger Arbeitender in Hamburg möchte ich einen Chat nach Alter und Entfernung suchen,  
um außerhalb meiner Arbeit neue Leute in meinem Alter in Hamburg kennenzulernen.  

## Anwendungsfall 1:

#### Anwendungsfall:  
KAN-25 neuer Chat

#### Kurzbeschreibung:  
User startet neuen Chat mit einer anderen Person und beide beantworten die gleiche Icebreaker-Frage.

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
5. System startet neuen Chat mit IceBreaker-Frage und Antworten beider User als erste Nachricht  

#### Alternativablauf:  
1. User 1 or User 2 wählt innerhalb von 2 Minuten keine Antwortmöglichkeit aus  
2. Meldung M1 wird angezeigt: „Mindestens ein User hat keine Antwortmöglichkeit gewählt“  
3. Match wird aufgelöst  

#### Qualitätsanforderung:  
- IceBreaker-Frage wird bei beiden Usern gleichzeitg angezeigt. Zeitdifferenz < 5 Sekunden  
- Anzeige der IceBreaker-Frage im Chat nach der Beantwortung von beiden Usern innerhalb von 5 Sekunden  
- IceBreaker-Fragen sind gesprächsanregend  

#### Priorität: 2  (0 ist höchste Priorität)  
Höhere Priorität: Match zwischen zwei Usern, mit anderer Person chatten