public class LATIHAN2 {

    public static void main(String[] args) {
        tabelPerkalian(4);
    }

    static void tabelPerkalian(int n) {
        if (n > 10) {
            System.out.println("Nilai n maksimal 10!");
            return;
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print((i * j) + "\t");
            }
            System.out.println();
        }
    }
}
