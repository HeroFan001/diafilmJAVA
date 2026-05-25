public class diafilm {
    public String cim;
    public int ev;
    public int kocka;
    public String szines;

    public diafilm(String sor) {
        String[] tomb = sor.split(";");
        cim = tomb[0];
        ev = Integer.parseInt(tomb[1]);
        kocka = Integer.parseInt(tomb[2]);
        szines = tomb[3];
    }

    public String getCim() { return cim; }
    public int getEv() { return ev; }
    public int getKocka() { return kocka; }
    public String getSzines() { return szines; }
}
