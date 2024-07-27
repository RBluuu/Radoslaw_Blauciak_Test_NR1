import java.util.Arrays;
import java.util.Scanner;

import static java.lang.String.valueOf;

public class Radoslaw_Blauciak_TEST_NR1 {
    public static void main(String[] args) {
        //Zadanie 01:
        //wypisz wszystkie liczby 3 cyfrowe ktorych suma cyfr dziesiatek i setek jest rowna cyfrze jednosci. np: 314 bo 3+1=4
        System.out.println("Zadanie 01:");
        for (int i = 100; i <= 999; i++) {
            if (i % 10 == ((i / 100) + ((i % 100) / 10))) {
                System.out.print(i + " ");
            }
        }

        System.out.println();

        //Zadanie 02:
        //dla każdej liczby dwucyfrowej wypisz jej ilosc dzielników.
        System.out.println("Zadanie 02:");
        for (int liczbyDwucyfrowe = 10; liczbyDwucyfrowe <= 99; liczbyDwucyfrowe++) {
            int sumaDzielnikow = 0;
            for (int i = 1; i <= 99; i++) {
                if (liczbyDwucyfrowe % i == 0) {
                    sumaDzielnikow++;
                }
            }
            System.out.println("Liczba dzielnikow dla: " + liczbyDwucyfrowe + " = " + sumaDzielnikow);
        }

        System.out.println();

        /*Zadanie 03:
        Poproś użytkownika o podanie 10ciu !roznych! napisów.
        Wpisz je wszystkie do tablicy a następnie:
        - wypisz najdłuższy napis i ile ma znaków.
        - wypisz najkrótszy napis i ile ma znaków.
        - wypisz ile jest palindromów wśród napisów.
        (palindrom to taki wyraz czytany od tyłu jest taki sam jak czytany od przodu np: kajak) [podczas porownania ignoruj wielkosc liter]
        słowa: Radek Ola Rower Kajak Myjnia Niebo Deszcz Koparka Komputer Chlopiec Programista

        za co mozna niezaliczyc testu:
        - za liczenie mediany w pętli
        - za brak weryfikacji czy wprowadzone w zadaniu 3 napisy są różne.

        //jak wczytac slowo po slowie
        //jak sprawdzicz czy takie slowo juz zostalo kiedys wpisane
         */

        System.out.println("Zadanie 03:");
        System.out.println("Podaj 10 ROZNYCH wyrazow:");
        Scanner scanner = new Scanner(System.in);
        String[] wyrazy = new String[3];
        int iloscWyrazow = 3;
        for (int i = 0; i < iloscWyrazow; i++) {
            //zanim zapiszemy do tablicy chcemy sprawdzic czy ten wyraz juz tam jest
            boolean czyMamyPowtorki = true;
            String wyraz = "";
            powtorz:
            while (czyMamyPowtorki) {
                wyraz = scanner.nextLine();
                for (String s : wyrazy) {
                    if (s != null && s.equals(wyraz)) {
                        System.out.println("Wpisalej juz taki wyraz, wpisz jeszcze raz");
                        break powtorz;
                    }
                }
                czyMamyPowtorki = false;
            }
            wyrazy[i] = wyraz;
        }

        System.out.println(Arrays.toString(wyrazy));
        String najdluzszyWyraz = wyrazy[0];
        String najkrotszyWyraz = wyrazy[0];
        int palidromy = 0;
        System.out.println(Arrays.toString(wyrazy));
        for (String wyraz : wyrazy) {
            if (najdluzszyWyraz.length() < wyraz.length()) {
                najdluzszyWyraz = wyraz;
            }
            if (najkrotszyWyraz.length() > wyraz.length()) {
                najkrotszyWyraz = wyraz;
            }
            System.out.print(palidrom(wyraz) + " ");
            if (palidrom(wyraz)) {
                palidromy++;
            }
        }
        System.out.println();
        System.out.println("Najdluzszy wyraz = " + najdluzszyWyraz + ",  Liczba znakow = " + najdluzszyWyraz.length());
        System.out.println("Najkrotszy wyraz = " + najkrotszyWyraz + ",  Liczba znakow = " + najkrotszyWyraz.length());
        System.out.println("Ilosc palidromow = " + palidromy);

        /*
        Zadanie 04:
        Zapytaj użytkownika o liczby rozdzielone spacją, następnie:
        - wypisz medianę wprowadzonych liczb.
        - wypisz liczbę z największą ilością dzielników.
        - wypisz wszystkie liczby pierwsze.
         */
        System.out.println("Zadanie 04:");
        System.out.println("Podaj rozne liczby oddzielone spacja:");
        Scanner scannerLiczb = new Scanner(System.in);
        String[] liczby = scannerLiczb.nextLine().split(" ");
        System.out.println(Arrays.toString(liczby));

        if (liczby.length % 2 == 0) {
            double liczba1 = Integer.parseInt(liczby[liczby.length / 2]);
            double liczba2 = Integer.parseInt(liczby[liczby.length / 2 - 1]);
            System.out.println("Mediana przy parzstej ilosci liczb podanych przez uzytkownika = " + (liczba1 + liczba2) / 2);
        } else {
            System.out.println("Mediana przy nieparzystej ilosci liczb podanych przez uzytkownika = " + liczby[liczby.length / 2]);
        }

        int maxIloscDzielnikow = Integer.parseInt(valueOf(liczby[0]));
        for (int liczbyUzytkownika = 0; liczbyUzytkownika < liczby.length; liczbyUzytkownika++) {
            if (Integer.parseInt(liczby[liczbyUzytkownika]) > maxIloscDzielnikow) {
                maxIloscDzielnikow = Integer.parseInt(liczby[liczbyUzytkownika]);
            }
        }
        System.out.println("Liczba z najwieszka iloscia dzielnikow to = " + maxIloscDzielnikow);

        for (int wszystkieLiczby = 0; wszystkieLiczby < liczby.length; wszystkieLiczby++) {
            int sumaDzielnikowLiczby = 0;

            for (int tylkoPierwsze = 0; tylkoPierwsze == liczby.length; tylkoPierwsze++) {
                System.out.println("!!!!!!!!!!!!!!!!!");
                if (sumaDzielnikowLiczby == 2) {
                    sumaDzielnikowLiczby = liczby.length;
                }
                System.out.println(Arrays.toString(new int[]{sumaDzielnikowLiczby}));
            }

            for (int i = 1; i <= Integer.parseInt(liczby[wszystkieLiczby]); i++) {
                if (Integer.parseInt(liczby[wszystkieLiczby]) % i == 0) {
                    sumaDzielnikowLiczby++;
                }
            }
            System.out.println("Liczba dzielnikow dla: " + liczby[wszystkieLiczby] + " = " + sumaDzielnikowLiczby);

            if (sumaDzielnikowLiczby > 2) {
                System.out.println("Liczba nie jest liczba pierwsza");
            } else if (sumaDzielnikowLiczby == 2) {
                System.out.println("Liczba jest liczba pierwsza");
            } else if (sumaDzielnikowLiczby < 2) {
                System.out.println("Liczba nie jest liczba pierwsza");
            }
        }
    }


    private static boolean palidrom(String imie) {
        imie = imie.toLowerCase();
        int lewa = 0;
        int prawa = imie.length() - 1;
        while (lewa < prawa) {
            if (imie.charAt(lewa) != imie.charAt(prawa)) {
                return false;
            }
            lewa++;
            prawa--;
        }
        return true;
    }
}


