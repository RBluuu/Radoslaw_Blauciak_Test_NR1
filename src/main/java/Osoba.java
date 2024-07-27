import java.util.*;

public class Osoba {
    private String imie;
    private String nazwisko;
    private static String miasto;
    private int wiek;

    public Osoba(String imie, String nazwisko, String miasto, int wiek) {
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.miasto = miasto;
        this.wiek = wiek;
    }

    public static int najstarszaKobieta(List<Osoba> osoby) {
        int najstarsza = 0;
        for (Osoba kobiety : osoby) {
            if (kobiety.imie.endsWith("a")) {
                if (kobiety.wiek > najstarsza) {
                    najstarsza = kobiety.wiek;
                }
            }
        }
        return najstarsza;
    }

    public static double sredniaWieku(List<Osoba> osoby) {
        double suma = 0;
        for (Osoba ludzie : osoby) {
            suma += ludzie.wiek;
        }
        return suma / osoby.size();
    }

    public static double sredniaMezczyzn(List<Osoba> osoby) {
        double suma = 0;
        int sumaMezczyzn = 0;
        for (Osoba mezczyzna : osoby) {
            if (!mezczyzna.imie.endsWith("a")) {
                sumaMezczyzn++;
                suma += mezczyzna.wiek;
            }
        }
        return suma / sumaMezczyzn ;
    }

    public static double sredniaKobiet(List<Osoba> osoby) {
        double srednia = 0;
        double sumaKobiet = 0;
        for (Osoba kobieta : osoby) {
            if (kobieta.imie.endsWith("a")) {
                sumaKobiet++;
                srednia += kobieta.wiek;
            }
        }
        return srednia / sumaKobiet;
    }

    //- metode ktora znajdze miasto w ktorym zyje najwiecej ludzi
    public static Map<String, Integer> najpopularniejszeMiasto(List<Osoba> ludzie) {
        Map<String, Integer> mapa = new HashMap<>();
        int ilosc = 0;
        for (Osoba czlowiek : ludzie) {
            if (!mapa.containsKey(czlowiek.miasto)) {
                mapa.put(czlowiek.miasto, 1);
            } else {
                ilosc = mapa.get(czlowiek.miasto);
                mapa.put(czlowiek.miasto, ilosc + 1);
            }
        }
        return mapa;
    }
    public static String max(Map<String, Integer> mapa) {
        int maxValue = Integer.MIN_VALUE;
        String maxKey = null;
        for (Map.Entry<String, Integer> entry : mapa.entrySet()) {
            if (entry.getValue() < maxValue) {
                maxValue = entry.getValue();
                maxKey = entry.getKey();
            }
        }
        return maxKey;
    }





    //- metode ktora zwroci wszystkie rozne miasta z listy osob (rozne tzn: bez powtorzen)
    public static Set<String> listaMiast(List<Osoba> lista) {
        Set<String> miasta = new HashSet<>();
        for (Osoba ludzie : lista) {
            miasta.addAll(Collections.singleton(ludzie.miasto));
        }
        return miasta;
    }










}
