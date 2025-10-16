public class LATIHAN1 {

    public static void main(String[] args) {
        System.out.println("=== a. Deret Bilangan Prima dan Bukan Prima (0–20) ===");
        deretPrima();

        System.out.println("\n=== b. Deret Bilangan Ganjil dan Genap (0–20) ===");
        deretGanjilGenap();

        System.out.println("\n=== c. Huruf Z – A ===");
        hurufZtoA();

        System.out.println("\n=== d. Lagu 'Anak Ayam Turun N' ===");
        anakAyamTurunN(10);
    }

    static void deretPrima() {
        for (int i = 0; i <= 20; i++) {
            if (isPrima(i)) {
                System.out.println(i + " adalah bilangan prima");
            } else {
                System.out.println(i + " bukan bilangan prima");
            }
        }
    }

    static boolean isPrima(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    static void deretGanjilGenap() {
        System.out.print("Bilangan Ganjil: ");
        for (int i = 0; i <= 20; i++) {
            if (i % 2 != 0)
                System.out.print(i + " ");
        }
        System.out.println();

        System.out.print("Bilangan Genap: ");
        for (int i = 0; i <= 20; i++) {
            if (i % 2 == 0)
                System.out.print(i + " ");
        }
        System.out.println();
    }

    static void hurufZtoA() {
        for (char c = 'Z'; c >= 'A'; c--) {
            System.out.print(c + " ");
        }
        System.out.println();
    }

    static void anakAyamTurunN(int n) {
        for (int i = n; i >= 1; i--) {
            if (i > 1) {
                System.out.println("Anak ayam turun lah " + i + ", mati satu tinggal lah " + (i - 1));
            } else {
                System.out.println("Anak ayam turun 1, mati satu tinggal induknya");
            }
        }
    }
}
