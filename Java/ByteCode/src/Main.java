public class Main {
    public static void main(String[] args) {
        System.out.println("Halo Word");
        NonStatic ns = new NonStatic();
        NonStatic ns2 = new NonStatic();
        NonStatic ns3 = new NonStatic();
    }
    static {
        System.out.println("Primero va el static");
    }
}