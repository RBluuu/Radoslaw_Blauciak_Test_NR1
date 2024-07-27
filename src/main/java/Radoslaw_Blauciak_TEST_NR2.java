import java.io.*;
import java.util.*;

public class Radoslaw_Blauciak_TEST_NR2 {
    public static void main(String[] args) throws IOException {
        /*
        Zadanie 01:
        Dany jest plik figury.txt który wygląda mniej wiecej tak:
        KWADRAT;10
        KWADRAT;20
        PROSTOKAT;10;30
        KOLO;10
        KOLO;20
        PROSTOKAT;40;50
        KWADRAT;60

        nalezy wczytac figury z tego pliku oraz stworzyc z nich liste/tablice figur w programie.
        nastepnie nalezy przeiterowac po tej liscie/tablicy i wypisac:
        - ile jest kwadratow
        - dla kazdej figury wypisac jej pole oraz obwod.
        Zadanie 02:
        Stworz sobie klase Osoba (imie, nazwisko, miasto, wiek)
        - metoda co zwraca najstarsza kobiete (imie konczy sie na 'a')
        - metode ktora zwraca sredni wiek wszystkich osob
        - metode ktora zwraca sredni wiek mezczyzn
        - metode ktora zwrca sredni wiek kobiet
        - metode ktora znajdze miasto w ktorym zyje najwiecej ludzi
        - metode ktora zwroci wszystkie rozne miasta z listy osob (rozne tzn: bez powtorzen)
         */
        System.out.println("Zadanie nr2:");
        Osoba radek = new Osoba("Radek", "Blauciak", "Gorzow Wlkp.", 29);
        Osoba anna = new Osoba("Anna", "Kowalska", "Warszawa", 59);
        Osoba joanna = new Osoba("Joanna", "Nowak", "Krakow.", 54);
        Osoba daria = new Osoba("Daria", "Kowalczyk", "Warszawa.", 18);
        Osoba michalina = new Osoba("Michalina", "Kaczmarek", "Krakow", 29);
        Osoba barbara = new Osoba("Barbara", "Lisowska", "Krakow", 99);
        Osoba dariusz = new Osoba("Dariusz", "Gorski", "Wroclaw", 66);
        Osoba michal = new Osoba("Michal", "Bednarek", "Gansk", 36);
        Osoba arkadiusz = new Osoba("Arkadiusz", "Bielik", "Gorzow Wlkp.", 33);
        Osoba mariusz = new Osoba("Mariusz", "Ostalowski", "Sopot", 35);
        System.out.println();

        System.out.println("Metoda co zwraca najstarsza kobiete (imie konczy sie na 'a')");
        System.out.println("Najstarsza kobieta ma = " + Osoba.najstarszaKobieta(List.of(radek,anna,joanna,daria,michalina,barbara,dariusz,michal,arkadiusz,mariusz)));
        System.out.println();

        System.out.println("Metode ktora zwraca sredni wiek wszystkich osob");
        System.out.println("Srednia wieku wszystkich osob to = " + Osoba.sredniaWieku(List.of(radek,anna,joanna,daria,michalina,barbara,dariusz,michal,arkadiusz,mariusz)));
        System.out.println();

        System.out.println("Metode ktora zwraca sredni wiek mezczyzn");
        System.out.println("Srednia wieku mezczyzn to = " + Osoba.sredniaMezczyzn(List.of(radek,anna,joanna,daria,michalina,barbara,dariusz,michal,arkadiusz,mariusz)));
        System.out.println();

        System.out.println("Metoda ktora zwraca sredni wiek kobiet");
        System.out.println("Srednia wieku kobieto to = " + Osoba.sredniaKobiet(List.of(radek,anna,joanna,daria,michalina,barbara,dariusz,michal,arkadiusz,mariusz)));
        System.out.println();

        System.out.println("Metode ktora znajdze miasto w ktorym zyje najwiecej ludzi");
        Map<String, Integer> miasta = Osoba.najpopularniejszeMiasto(List.of(radek,anna,joanna,daria,michalina,barbara,dariusz,michal,arkadiusz,mariusz));
        System.out.println(miasta);
        System.out.println();

        System.out.println("Metode ktora zwroci wszystkie rozne miasta z listy osob (rozne tzn: bez powtorzen)");
        System.out.println("Lista miast bez powtorzen = " + Osoba.listaMiast(List.of(radek,anna,joanna,daria,michalina,barbara,dariusz,michal,arkadiusz)));
        //System.out.println(Osoba.bezduplikatow(List.of(radek,anna,joanna,daria,michalina,barbara,dariusz,michal,arkadiusz,mariusz)));
        System.out.println();


        //String miasto = Osoba.max(miasta);
        //System.out.println(miasto);

        /*
        Dany jest plik figury.txt który wygląda mniej wiecej tak:
        KWADRAT;10
        KWADRAT;20
        PROSTOKAT;10;30
        KOLO;10
        KOLO;20
        PROSTOKAT;40;50
        KWADRAT;60

        nalezy wczytac figury z tego pliku oraz stworzyc z nich liste/tablice figur w programie.
        nastepnie nalezy przeiterowac po tej liscie/tablicy i wypisac:
        - ile jest kwadratow
        - dla kazdej figury wypisac jej pole oraz obwod.
         */

        System.out.println("Zadanie nr1: ");
        String info = ("Sprawdz prosze jeszcze raz....");
        File plik = new File("src/main/java/figury.txt");

        try (BufferedWriter figury = new BufferedWriter(new FileWriter(plik))) {
            figury.write("KWADRAT" + ";" + 10);
            figury.newLine();
            figury.write("KWADRAT" + ";" + 20);
            figury.newLine();
            figury.write("PROSTOKAT" + ";" + 10 + ";" + 30);
            figury.newLine();
            figury.write("PROSTOKAT" + ";" + 10 + ";" + 30);
            figury.newLine();
            figury.write("KOLO" + ";" + 10);
            figury.newLine();
            figury.write("KOLO" + ";" + 20);
            figury.newLine();
            figury.write("PROSTOKAT" + ";" + 40 + ";" + 50);
            figury.newLine();
            figury.write("KWADRAT" + ";" + 60);
            figury.newLine();
        } catch (IOException e) {
            System.out.println(info);
        }

        try(BufferedReader figury = new BufferedReader(new FileReader(plik))) {
            String line = null;
            while ((line = figury.readLine()) != null ) {
                System.out.println(line);
            }
        } catch (IOException e) {
                System.out.println(info);
        }

        System.out.println("Lista z pliku figury");
        List<String> figury = new ArrayList<>();
        Scanner sc = new Scanner(new FileReader(plik));
        figury.add(sc.next());
        figury.add(sc.next());
        figury.add(sc.next());
        figury.add(sc.next());
        figury.add(sc.next());
        figury.add(sc.next());
        figury.add(sc.next());
        figury.add(sc.next());
        System.out.println(figury);

        //- ile jest kwadratow
        //- dla kazdej figury wypisac jej pole oraz obwod.
        String figura = "KWADRAT";
        try(BufferedReader sumaKwadratow = new BufferedReader(new FileReader(plik))) {
            String linia;
            int suma = 0;
            while ((linia = sumaKwadratow.readLine()) != null) {
                if (linia.contains(figura)) {
                    suma++;
                }
            }
            System.out.println("Ilosc kwadratow to = " + suma);

        } catch (IOException e) {
            System.out.println(info);
        }



















    }


}

