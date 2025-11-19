public class Bunga {
    NodeBunga root;

    public Bunga (){
        root = null;
    }

    public void insert (String namaBunga, int nilai){
        root = insertRec(root, namaBunga, nilai);
    }

    private NodeBunga insertRec(NodeBunga root, String namaBunga, int nilai){
        if (root == null){
            return new NodeBunga(namaBunga, nilai);
        }

        if (nilai < root.nilai){
            root.left = insertRec(root.left, namaBunga, nilai);
        }else if (nilai > root.nilai){
            root.right = insertRec(root.right, namaBunga, nilai);
        }
        return root;
    }

    public void inOrder (NodeBunga root){
        if (root != null){
            inOrder(root.left);
            System.out.printf("| %15s | %10s |\n", root.namaBunga, root.nilai);
            inOrder(root.right);
        }
    }

    public void cariBesar(){
        NodeBunga cari = cariRekursif(root);
        if (cari != null){
            System.out.println("Bunga dengan nilai terbesar adalah: Bunga " + cari.namaBunga + " (" + cari.nilai+")");
        }
    }

    private NodeBunga cariRekursif (NodeBunga root){
        if (root == null) return null;
        if (root.right != null) {
            return cariRekursif(root.right);
        }
        return root;
    }

    public void genap(NodeBunga root){
        if (root != null) {
            genap(root.left);

            if ((root.nilai/10) % 2 == 0) {
                System.out.println("Bunga " + root.namaBunga + " dengan nilai " + root.nilai);
            }
            genap(root.right);
        }
    }

    public void display() {
        if (root == null) {
            System.out.println("Tak de nilai lahh");
            return;
        }

        System.out.println("Daftar nilai genap:");
        genap(root);
    }


    public void cariBunga(NodeBunga root, String namaBunga){
        if(root == null) return;
        if(root.namaBunga.equalsIgnoreCase(namaBunga)){
            System.out.println("Bunga kesukaan mba rania yaitu " + root.namaBunga);
        }
        cariBunga(root.left, namaBunga);
        cariBunga(root.right, namaBunga);

    }
}
