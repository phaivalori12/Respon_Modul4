//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Bunga bunga = new Bunga();

        bunga.insert("Mawar", 50);
        bunga.insert("Melati", 30);
        bunga.insert("Anggrek", 70);
        bunga.insert("Lavender", 20);
        bunga.insert("Tulip", 40);
        bunga.insert("Dahlia", 60);
        bunga.insert("Sakura", 80);

        System.out.printf("| %-15s | %-10s |\n", "Nama Bunga", "Nilai");
        System.out.println("| --------------- | ---------- |");
        bunga.inOrder(bunga.root);
        System.out.println("===================");
        System.out.println("Cari Nilai Terbesar");
        System.out.println("===================");
        bunga.cariBesar();
        System.out.println();
        bunga.cariBunga(bunga.root, "Mawar");
        System.out.println();
        System.out.println("===========");
        System.out.println("Nilai Genap");
        System.out.println("===========");
        bunga.genap(bunga.root);
    }
}