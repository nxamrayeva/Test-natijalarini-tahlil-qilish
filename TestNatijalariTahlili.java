public class TestNatijalariTahlili {
    public static void main(String[] args) {
        
        String[] kalit = {"A", "C", "B", "D", "A"};
        String[] talabalar = {"Nilufar", "Munisa", "Durdona", "Sarvinoz", "Dilnoza"};
        String[][] javoblar = {
            {"A", "C", "B", "D", "A"},
            {"A", "B", "B", "D", "C"},
            {"B", "C", "B", "A", "A"},
            {"A", "C", "C", "D", "A"},
            {"D", "B", "A", "D", "B"}
        };

        int savollarSoni = kalit.length;
        int talabalarSoni = talabalar.length;

        
        int[] ballar = new int[talabalarSoni];
        int[] savolStatistikasi = new int[savollarSoni];

        for (int i = 0; i < talabalarSoni; i++) {
            for (int j = 0; j < savollarSoni; j++) {
                if (javoblar[i][j].equals(kalit[j])) {
                    ballar[i]++;
                    savolStatistikasi[j]++;
                }
            }
        }

        System.out.println("=== TALABALAR NATIJALARI ===");
        for (int i = 0; i < talabalarSoni; i++) {
            double foiz = (double) ballar[i] / savollarSoni * 100;
            System.out.printf("%-10s %d/%d  (%.0f%%)%n", talabalar[i], ballar[i], savollarSoni, foiz);
        }

        System.out.println("\n=== SAVOLLAR STATISTIKASI ===");
        for (int j = 0; j < savollarSoni; j++) {
            double foiz = (double) savolStatistikasi[j] / talabalarSoni * 100;
            int notogri = talabalarSoni - savolStatistikasi[j];
            System.out.printf("%d-savol: %d ta to'g'ri, %d ta noto'g'ri (%.0f%%)%n",
                    j + 1, savolStatistikasi[j], notogri, foiz);
        }
        int maxIdx = 0;
        int minIdx = 0;
        for (int j = 1; j < savollarSoni; j++) {
            if (savolStatistikasi[j] > savolStatistikasi[maxIdx]) {
                maxIdx = j;
            }
            if (savolStatistikasi[j] < savolStatistikasi[minIdx]) {
                minIdx = j;
            }
        }
        int engOson = maxIdx + 1;
        int engQiyin = minIdx + 1;
        System.out.println("Eng oson savol: " + engOson + "-savol");
        System.out.println("Eng qiyin savol: " + engQiyin + "-savol");

        int[] tartib = new int[talabalarSoni];
        for (int i = 0; i < talabalarSoni; i++) {
            tartib[i] = i;
        }

        for (int a = 0; a < talabalarSoni - 1; a++) {
            for (int b = 0; b < talabalarSoni - 1 - a; b++) {
                if (ballar[tartib[b]] < ballar[tartib[b + 1]]) {
                    int vaqtincha = tartib[b];
                    tartib[b] = tartib[b + 1];
                    tartib[b + 1] = vaqtincha;
                }
            }
        }

        System.out.println("\n=== TALABALAR REYTINGI ===");
        for (int o = 0; o < talabalarSoni; o++) {
            int idx = tartib[o];
            System.out.printf("%d. %-10s - %d ball%n", o + 1, talabalar[idx], ballar[idx]);
        }

        int ballarYigindisi = 0;
        for (int ball : ballar) {
            ballarYigindisi += ball;
        }
        double ortachaBall = (double) ballarYigindisi / talabalarSoni;
        System.out.printf("%nO'rtacha ball: %.2f%n", ortachaBall);
    }
}