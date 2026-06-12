import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        for (boolean spielen = true; spielen;) {

            System.out.print("Welchen Roboter willst du?\n1, 2, 3 oder 4\n");

            Integer was = Integer.parseInt(scanner.nextLine());
            if (was == 1) {

                System.out.println("Vorstellenroboter\n");

                System.out.println("Wie heißt du?");
                String name = scanner.nextLine();

                System.out.println("Hallo " + name + "!");

                System.out.print("Wie halt bist du?\n");
                Integer alter = Integer.parseInt(scanner.nextLine());

                if (alter == 18) {
                    System.out.print(alter + ", Voljährig");

                } else if (alter < 18 && alter > 14) {
                    System.out.print(alter + ", bald Voljhärig");

                } else if (alter <= 14) {
                    System.out.print(alter + ", noch so jung");

                } else {
                    throw new Exception("zu alt");

                }

                System.out.print(" \nWas sind deine Hoppys?\n");
                String hobbys = scanner.nextLine();

                System.out.print(hobbys + " Toll!\n");

                System.out.print(name + "," + alter + " Jahre alt" + " und als Hobbys " + hobbys
                        + ". Ein toller Mensch bist du!");

                System.out.print("\nWillst du nochmal spielen? Ja oder Nein\n");
                String nochmal = scanner.nextLine();
                if (nochmal.equalsIgnoreCase("Ja")) {
                    spielen = true;
                } else if (nochmal.equalsIgnoreCase("Nein")) {
                    spielen = false;
                    System.out.print("Schade, bis zum nächsten Mal!");
                } else {
                    throw new Exception("Ich habe gesagt Ja oder Nein.");
                }

            }

            else if (was == 2) {
                System.out.print("Notenausrechnungsroboter(Schweizersystem)\n");
                System.out.print("Wie lautet die Gesamtpunktzahl?\n");
                int gesamtpunkzahl = Integer.parseInt(scanner.nextLine());
                System.out.print("Wie lautet deine Punktzahl\n");
                double punktzahlNeu = Double.parseDouble(scanner.nextLine());
                System.out.print("Deine Note lautet:\n" + (((punktzahlNeu / gesamtpunkzahl) * 5) + 1)

                );

                System.out.print("\nWillst du nochmal spielen? Ja oder Nein\n");
                String nochmal = scanner.nextLine();
                if (nochmal.equalsIgnoreCase("Ja")) {
                    spielen = true;
                } else if (nochmal.equalsIgnoreCase("Nein")) {
                    spielen = false;
                    System.out.print("Schade, bis zum nächsten Mal!");
                } else {
                    throw new Exception("Ich habe gesagt Ja oder Nein.");
                }

            } else if (was == 3) {

                System.out.print("Matheroboter\n");
                int punkte = 0;

                System.out.print("was gibt 2*2?\n");
                int loesung_2x2 = 0;
                int versuche2x2 = 3;
                do {

                    loesung_2x2 = Integer.parseInt(scanner.nextLine());

                    if (loesung_2x2 != 4) {
                        System.out.print("Falsch, versuch es nochmal\n");
                        versuche2x2--;
                        System.out.print("Du hast noch " + versuche2x2 + " Versuche\n");
                    } else {
                        System.out.print("Richtig, gut gemacht!\n");
                        punkte++;
                    }

                } while (loesung_2x2 != 4 && versuche2x2 != 0);
                System.out.print("was gibt 5*5?\n");

                int loesung_5x5 = 0;
                int versuche5x5 = 3;
                do {

                    loesung_5x5 = Integer.parseInt(scanner.nextLine());

                    if (loesung_5x5 != 25) {
                        System.out.print("Falsch, versuch es nochmal\n");
                        versuche5x5--;
                        System.out.print("Du hast noch " + versuche5x5 + " Versuche\n");
                    } else {
                        System.out.print("Richtig, gut gemacht!\n");
                        punkte++;
                    }

                } while (loesung_5x5 != 25 && versuche5x5 != 0);

                System.out.print("was gibt 6*6?\n");

                int loesung_6x6 = 0;
                int versuche6x6 = 3;
                do {

                    loesung_6x6 = Integer.parseInt(scanner.nextLine());

                    if (loesung_6x6 != 36) {
                        System.out.print("Falsch, versuch es nochmal\n");
                        versuche6x6--;
                        System.out.print("Du hast noch " + versuche6x6 + " Versuche\n");
                    } else {
                        System.out.print("Richtig, gut gemacht!\n");
                        punkte++;
                    }

                } while (loesung_6x6 != 36 && versuche6x6 != 0);
                System.out.print("was gibt 8*9?\n");

                int loesung_8x9 = 0;
                int versuche8x9 = 3;
                do {

                    loesung_8x9 = Integer.parseInt(scanner.nextLine());

                    if (loesung_8x9 != 72) {
                        System.out.print("Falsch, versuch es nochmal\n");
                        versuche8x9--;
                        System.out.print("Du hast noch " + versuche8x9 + " Versuche\n");
                    } else {
                        System.out.print("Richtig, gut gemacht!\n");
                        punkte++;
                    }

                } while (loesung_8x9 != 72 && versuche8x9 != 0);
                System.out.print("was gibt 5*(6+4*3)?\n");

                int loesung_Klammerrechnung = 0;
                int versucheKlammerrechnung = 3;
                do {

                    loesung_Klammerrechnung = Integer.parseInt(scanner.nextLine());

                    if (loesung_Klammerrechnung != 90) {
                        System.out.print("Falsch, versuch es nochmal\n");
                        versucheKlammerrechnung--;
                        System.out.print("Du hast noch " + versucheKlammerrechnung + " Versuche\n");
                    } else {
                        System.out.print("Richtig, gut gemacht!\n");
                        punkte++;
                    }

                } while (loesung_Klammerrechnung != 90 && versucheKlammerrechnung != 0);

                if (punkte == 1) {
                    System.out.print("Du hat " + punkte + " Punkt von 5 Punkten");
                } else {
                    System.out.print("Du hat " + punkte + " Punkte von 5 Punkten");
                }

                System.out.print("\nWillst du nochmal spielen? Ja oder Nein\n");
                String nochmal = scanner.nextLine();
                if (nochmal.equalsIgnoreCase("Ja")) {
                    spielen = true;
                } else if (nochmal.equalsIgnoreCase("Nein")) {
                    spielen = false;
                    System.out.print("Schade, bis zum nächsten Mal!");
                } else {
                    throw new Exception("Ich habe gesagt Ja oder Nein.");
                }
            } else if (was == 4) {

                System.out.print("Zahlenratenroboter\n");

                int zufallszahl = (int) (Math.random() * 100) + 1;
                int versuche = 10;
                int tipp = 0;

                System.out.print("Ich habe mir eine Zahl zwischen 1 und 100 ausgedacht. Kannst du sie erraten?\n");

                while (tipp != zufallszahl && versuche > 0) {
                    tipp = Integer.parseInt(scanner.nextLine());
                    if (tipp < zufallszahl) {
                        System.out.print("Zu niedrig! Versuch es nochmal.\n");
                    } else {
                        System.out.print("Zu hoch! Versuch es nochmal.\n");
                    }
                    versuche--;
                    System.out.print("Du hast noch " + versuche + " Versuche\n");
                    if (versuche == 0) {
                        System.out.print("Leider verloren! Die Zahl war: " + zufallszahl);
                        break;
                    }

                }
                if (tipp == zufallszahl) {
                    System.out.print("Glückwunsch! Du hast die Zahl erraten!");

                }

                System.out.print("\nWillst du nochmal spielen? Ja oder Nein\n");
                String nochmal = scanner.nextLine();
                if (nochmal.equalsIgnoreCase("Ja")) {
                    spielen = true;
                } else if (nochmal.equalsIgnoreCase("Nein")) {
                    spielen = false;
                    System.out.print("Schade, bis zum nächsten Mal!");
                } else {
                    throw new Exception("Ich habe gesagt Ja oder Nein.");
                }
            }

            else {
                throw new Exception("Ich habe gesagt 1, 2, 3 oder 4.");

            }

        }

    }
}