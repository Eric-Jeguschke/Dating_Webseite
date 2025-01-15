package com.example.demo.NutzerFilter;

//Autor: Philip Neugebauer

import com.example.demo.NutzerProfil.NutzerProfil;
import jakarta.persistence.*;

@Entity
@Table(name = "filter")
public class NutzerFilter {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int filterID;

    private String beziehungstyp;

    private String geschlecht;
    private int alterVon;
    private int alterBis;
    private String wohnort;

    @OneToOne
    @JoinColumn(name = "nutzer_fk")
    private NutzerProfil nutzer;

    public NutzerFilter() {}

    public int getFilterID() {
        return filterID;
    }

    public void setFilterID(int filterID) {
        this.filterID = filterID;
    }

    public String getBeziehungstyp() {
        return beziehungstyp;
    }

    public void setBeziehungstyp(String setBeziehungstyp) {
        this.beziehungstyp = setBeziehungstyp;
    }

    public String getGeschlecht() {
        return geschlecht;
    }

    public void setGeschlecht(String geschlecht) {
        this.geschlecht = geschlecht;
    }

    public int getAlterVon() {
        return alterVon;
    }

    public void setAlterVon(int alterVon) {
        this.alterVon = alterVon;
    }

    public int getAlterBis() {
        return alterBis;
    }

    public void setAlterBis(int alterBis) {
        this.alterBis = alterBis;
    }

    public String getWohnort() {
        return wohnort;
    }

    public void setWohnort(String wohnort) {
        this.wohnort = wohnort;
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
                "Beziehungstyp: %s \n" +
                "Geschlecht: %s \n" +
                "AlterVon: %s \n" +
                "AlterBis: %s \n" +
                "Wohnort: %s \n" +
                "Nutzer: %s", filterID, beziehungstyp, geschlecht, alterVon, alterBis, wohnort, nutzer);
    }

    public static NutzerFilter filter(String beziehungstyp, String geschlecht, String wohnort, int alterVon, int alterBis, NutzerProfil nutzerProfil) {
        NutzerFilter filter = new NutzerFilter();
        filter.setBeziehungstyp(beziehungstyp);
        filter.setGeschlecht(geschlecht);
        filter.setAlterVon(alterVon);
        filter.setAlterBis(alterBis);
        filter.setWohnort(wohnort);
        filter.setNutzer(nutzerProfil);
        return filter;
    }

}
