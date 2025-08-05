public class EsPalindromo {
    public static void main(){
        String frase="dabale arroz a la zorra el abad";
        String alReves="";
        for(char c : frase.toCharArray()){
            alReves=c+alReves;
        }
        System.out.println("Frase al reves" + alReves);
        System.out.println("Frase " + frase);

        frase=frase.replaceAll("\s","");
        alReves=alReves.replaceAll("\s","");

        if(frase.equalsIgnoreCase(alReves)){
            System.out.println("Es palindromo");
        }else{
            System.out.println("No lo son ");
        }
    }
}
