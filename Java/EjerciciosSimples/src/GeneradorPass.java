public class GeneradorPass {
    public static void main() {
        String caracteres="abcdefghijklmnñopqrstuvwxyz0123456789";
        String pass="";
        int cantCaracteresPass=10;
        int contador=0;
        while (contador < cantCaracteresPass){
            contador++;
            double aleatorio=Math.random();
            aleatorio=Math.floor(aleatorio * caracteres.length());
            int numero= (int) aleatorio; // como en php
            pass+=caracteres.charAt(numero);
        }
        System.out.println("pass: " + pass);
    }
}
