import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Welcher Roboter willst du?\n1, 2 oder 3\n");

        int was = readInt(scanner);
        if (was == 1) {
            handleVorstellen(scanner);
        } else if (was == 2) {
            handleNoten(scanner);
        } else if (was == 3) {
            handleMath(scanner);
        } else {
            throw new Exception("Ich habe gesagt 1, 2 oder 3.");
        }

        scanner.close();
    }

    private static int readInt(Scanner scanner) {
        while (true) {
            String line = scanner.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.print("Bitte gib eine ganze Zahl ein:\n");
            }
        }
    }

    private static double readDouble(Scanner scanner) {
        while (true) {
            String line = scanner.nextLine();
            try {
                return Double.parseDouble(line.trim());
            } catch (NumberFormatException e) {
                System.out.print("Bitte gib eine Zahl ein (z.B. 12.5):\n");
            }
        }
    }

    private static void handleVorstellen(Scanner scanner) throws Exception {
        System.out.println("Vorstellungsroboter\n");

        System.out.println("Wie heißt du?");
        String name = scanner.nextLine();

        System.out.println("Hallo " + name + "!");

        System.out.print("Wie alt bist du?\n");
        int alter = readInt(scanner);

        if (alter == 18) {
            System.out.print(alter + ", Volljährig\n");
        } else if (alter < 18 && alter > 14) {
            System.out.print(alter + ", bald Volljährig\n");
        } else if (alter <= 14) {
            System.out.print(alter + ", noch so jung\n");
        } else {
            throw new Exception("zu alt");
        }

        System.out.print("\nWas sind deine Hobbys?\n");
        String hobbys = scanner.nextLine();

        System.out.print(hobbys + " Toll!\n");

        System.out.print(name + ", " + alter + " Jahre alt und als Hobbys " + hobbys + ". Ein toller Mensch bist du!\n");
    }

    private static void handleNoten(Scanner scanner) {
        System.out.print("Notenausrechnungsroboter (Schweizersystem)\n");
        System.out.print("Wie lautet die Gesamtpunktzahl?\n");
        int gesamtpunktzahl = readInt(scanner);
        System.out.print("Wie lautet deine Punktzahl\n");
        double punktzahlNeu = readDouble(scanner);
        double note = ((punktzahlNeu / gesamtpunktzahl) * 5) + 1;
        System.out.print("Deine Note lautet:\n" + note + "\n");
    }

    private static void handleMath(Scanner scanner) {
        System.out.print("Matheroboter\n");
        int punkte = 0;

        System.out.print("Was gibt 2*2?\n");
        int loesung_2x2 = 0;
        int versuche2x2 = 3;
        do {
            loesung_2x2 = readInt(scanner);
            if (loesung_2x2 != 4) {
                System.out.print("Falsch, versuch es nochmal\n");
                versuche2x2--;
                System.out.print("Du hast noch " + versuche2x2 + " Versuche\n");
            } else {
                System.out.print("Richtig, gut gemacht!\n");
                punkte++;
            }
        } while (loesung_2x2 != 4 && versuche2x2 != 0);

        System.out.print("Was gibt 5*5?\n");
        int loesung_5x5 = 0;
        int versuche5x5 = 3;
        do {
            loesung_5x5 = readInt(scanner);
            if (loesung_5x5 != 25) {
                System.out.print("Falsch, versuch es nochmal\n");
                versuche5x5--;
                System.out.print("Du hast noch " + versuche5x5 + " Versuche\n");
            } else {
                System.out.print("Richtig, gut gemacht!\n");
                punkte++;
            }
        } while (loesung_5x5 != 25 && versuche5x5 != 0);

        System.out.print("Was gibt 6*6?\n");
        int loesung_6x6 = 0;
        int versuche6x6 = 3;
        do {
            loesung_6x6 = readInt(scanner);
            if (loesung_6x6 != 36) {
                System.out.print("Falsch, versuch es nochmal\n");
                versuche6x6--;
                System.out.print("Du hast noch " + versuche6x6 + " Versuche\n");
            } else {
                System.out.print("Richtig, gut gemacht!\n");
                punkte++;
            }
        } while (loesung_6x6 != 36 && versuche6x6 != 0);

        System.out.print("Was gibt 8*9?\n");
        int loesung_8x9 = 0;
        int versuche8x9 = 3;
        do {
            loesung_8x9 = readInt(scanner);
            if (loesung_8x9 != 72) {
                System.out.print("Falsch, versuch es nochmal\n");
                versuche8x9--;
                System.out.print("Du hast noch " + versuche8x9 + " Versuche\n");
            } else {
                System.out.print("Richtig, gut gemacht!\n");
                punkte++;
            }
        } while (loesung_8x9 != 72 && versuche8x9 != 0);

        System.out.print("Was gibt 5*(6+4*3)?\n");
        int loesung_Klammerrechnung = 0;
        int versucheKlammerrechnung = 3;
        do {
            loesung_Klammerrechnung = readInt(scanner);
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
            System.out.print("Du hast " + punkte + " Punkt von 5 Punkten\n");
        } else {
            System.out.print("Du hast " + punkte + " Punkte von 5 Punkten\n");
        }
    }
}
