public class LibraryInterfaceDemo {

    public static void main(String[] args) {

        // -------- Test Case 1: KidUser --------
        System.out.println("---- Kid User Test ----");

        KidUser kid1 = new KidUser(10, "Kids");
        kid1.registerAccount();
        kid1.requestBook();

        KidUser kid2 = new KidUser(18, "Fiction");
        kid2.registerAccount();
        kid2.requestBook();


        // -------- Test Case 2: AdultUser --------
        System.out.println("\n---- Adult User Test ----");

        AdultUser adult1 = new AdultUser(5, "Kids");
        adult1.registerAccount();
        adult1.requestBook();

        AdultUser adult2 = new AdultUser(23, "Fiction");
        adult2.registerAccount();
        adult2.requestBook();
    }
}