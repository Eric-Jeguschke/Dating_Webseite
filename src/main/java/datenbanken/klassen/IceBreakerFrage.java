package datenbanken.klassen;

import jakarta.persistence.*;

@Entity
@Table(name = "IceBreakerFrage")
public class IceBreakerFrage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int iceBreakerFrageID;

    private String frage;
    private String antwort;

    @ManyToOne
    private Chatnachrichten chatnachrichten;

    public IceBreakerFrage() {}

    public String getFrage() {
        return frage;
    }

    public void setFrage(String frage) {
        this.frage = frage;
    }

    public String getAntwort() {
        return antwort;
    }

    public void setAntwort(String antwort) {
        this.antwort = antwort;
    }

    public Chatnachrichten getChatnachrichten() {
        return chatnachrichten;
    }

    public void setChatnachrichten(Chatnachrichten chatnachrichten) {
        this.chatnachrichten = chatnachrichten;
    }

    @Override
    public String toString() {
        return String.format("ID: %d \n" +
                "Frage: %s \n" +
                "Antwort: %s \n" +
                "Chatnachricht: %s \n", iceBreakerFrageID, frage, antwort, chatnachrichten);
    }

    public static IceBreakerFrage iceBreakerFrage(String frage, String antwort, Chatnachrichten chatnachrichten) {
        IceBreakerFrage iceBreakerFrage = new IceBreakerFrage();
        iceBreakerFrage.setFrage(frage);
        iceBreakerFrage.setAntwort(antwort);
        iceBreakerFrage.setChatnachrichten(chatnachrichten);
        return iceBreakerFrage;
    }
}
