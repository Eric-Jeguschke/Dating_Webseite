package com.example.demo.NutzerFilter;

//Autor: Philip Neugebauer

import com.example.demo.NutzerProfil.NutzerProfil;
import jakarta.persistence.*;

@Entity
@Table(name = "Filter")
public class NutzerFilter {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int filterID;

    private String geschlecht;
    private String alterRange;
    private int entfernugn;

    @OneToOne
    @JoinColumn(name = "nutzer_fk")
    private NutzerProfil nutzer;

    public NutzerFilter() {}

    public String getGeschlecht() {
        return geschlecht;
    }

    public void setGeschlecht(String geschlecht) {
        this.geschlecht = geschlecht;
    }

    public String getAlterRange() {
        return alterRange;
    }

    public void setAlterRange(String alterRange) {
        this.alterRange = alterRange;
    }

    public int getEntfernugn() {
        return entfernugn;
    }

    public void setEntfernugn(int entfernugn) {
        this.entfernugn = entfernugn;
    }

    public NutzerProfil getNutzer() {
        return nutzer;
    }

    public void setNutzer(NutzerProfil nutzer) {
        this.nutzer = nutzer;
    }

    @Override
    public String toString() {
        return String.format("ID: %d \n" +
                "Geschlecht: %s \n" +
                "Alterrange: %s \n" +
                "Entfernung: %s \n" +
                "Nutzer: %s", filterID, geschlecht, alterRange, entfernugn, nutzer);
    }

    public static NutzerFilter filter(String geschlecht, String alterRange, int entfernung, NutzerProfil nutzer) {
        NutzerFilter filter = new NutzerFilter();
        filter.setGeschlecht(geschlecht);
        filter.setAlterRange(alterRange);
        filter.setEntfernugn(entfernung);
        filter.setNutzer(nutzer);
        return filter;
    }

}
