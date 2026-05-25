import java.io.*;
import java.util.*;

public class Main {

    void main() {
        // 0) Beolvasás
        List<diafilm> Diafilmek = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File("diafilm.csv"), "UTF-8")) {
            scanner.nextLine(); // fejléc kihagyása
            while (scanner.hasNextLine()) {
                String sor = scanner.nextLine();
                if (!sor.isBlank()) Diafilmek.add(new diafilm(sor));
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("0) " + Diafilmek.size() + " diafilm adata beolvasva");

        int feketeFeher = 0;
        for (diafilm d : Diafilmek) {
            if (!d.szines.equalsIgnoreCase("I")) feketeFeher++;
        }
        System.out.println("   Közülük " + feketeFeher + " még fekete-fehér");

        // 1) Legrégebbi
        diafilm legregebbi = Diafilmek.get(0);
        for (diafilm d : Diafilmek) {
            if (d.ev < legregebbi.ev) legregebbi = d;
        }
        System.out.println("\n1) A legrégebbi diafilm: " + legregebbi.cim + " (" + legregebbi.ev + ")");
        System.out.println("   De ugyanebben az évben készült még:");
        for (diafilm d : Diafilmek) {
            if (d.ev == legregebbi.ev && !d.cim.equals(legregebbi.cim)) {
                System.out.println("   - " + d.cim + " (" + d.ev + ")");
            }
        }

        // 2) Átlagos kockaszám 2000 előtt / 2000+
        int osszKocka2000Elott = 0, db2000Elott = 0;
        int osszKocka2000Utan = 0, db2000Utan = 0;
        for (diafilm d : Diafilmek) {
            if (d.ev < 2000) {
                osszKocka2000Elott += d.kocka;
                db2000Elott++;
            } else {
                osszKocka2000Utan += d.kocka;
                db2000Utan++;
            }
        }
        double atlag2000Elott = (double) osszKocka2000Elott / db2000Elott;
        double atlag2000Utan = (double) osszKocka2000Utan / db2000Utan;
        System.out.printf("%n2) A 2000 előtt készült diafilmek átlagos kockaszáma: %.1f%n", atlag2000Elott);
        System.out.printf("   A később készült diafilmeknél az átlag: %.1f%n", atlag2000Utan);

        // 3) Évtizedenkénti statisztika
        System.out.println("\n3) Az egyes évtizedekben készült diafilmek száma:");
        Map<Integer, Integer> evtizedStat = new TreeMap<>();
        for (diafilm d : Diafilmek) {
            int evtized = (d.ev / 10) * 10;
            evtizedStat.put(evtized, evtizedStat.getOrDefault(evtized, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> e : evtizedStat.entrySet()) {
            System.out.println("   " + e.getKey() + "-" + (e.getKey() + 9) + " : " + e.getValue() + " darab");
        }

        // 4) Legtöbb kocka évenként
        Map<Integer, Integer> evKockaStat = new TreeMap<>();
        for (diafilm d : Diafilmek) {
            evKockaStat.put(d.ev, evKockaStat.getOrDefault(d.ev, 0) + d.kocka);
        }
        // rendezés érték szerint csökkenő
        List<Map.Entry<Integer, Integer>> evKockaLista = new ArrayList<>(evKockaStat.entrySet());
        evKockaLista.sort((a, b) -> b.getValue() - a.getValue());

        System.out.println("\n4) A legtöbb kocka (" + evKockaLista.get(0).getValue()
                + " db) készítésének éve: " + evKockaLista.get(0).getKey());
        System.out.println("   A második legtöbb kocka (" + evKockaLista.get(1).getValue()
                + " db) éve: " + evKockaLista.get(1).getKey());

        // 5) 200x.txt
        List<diafilm> ketellenultek = new ArrayList<>();
        for (diafilm d : Diafilmek) {
            if (d.ev >= 2000 && d.ev <= 2009) ketellenultek.add(d);
        }
        ketellenultek.sort(Comparator.comparing((diafilm d) -> d.cim));

        try (PrintWriter pw = new PrintWriter(
                new OutputStreamWriter(new FileOutputStream("200x.txt"), "UTF-8"))) {
            for (diafilm d : ketellenultek) {
                pw.println(d.cim + ";" + d.ev + ";" + d.kocka + ";" + d.szines);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("\n5) A 200x évben megjelent diák adatai elmentve (200x.txt)");
    }
}
