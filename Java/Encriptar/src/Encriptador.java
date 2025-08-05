public class Encriptador {
    private Integer clave = 1;

    public void setClave(Integer clave) {
        this.clave = clave;
    }

    public String encriptar(String texto) {
        String res = "";
        for (int i = 0; i < texto.length(); i++) {
            int codigoAscii = texto.charAt(i);
            codigoAscii *= clave;
            res += codigoAscii + "_";
        }
        return res;
    }

    public String desencriptar(String texto) {
        String res = "";
        String[] numeros = texto.split("_");
        for (int i = 0; i < numeros.length; i++) {
            String numeroStr = numeros[i];
            int numero = Integer.parseInt(numeroStr);
            numero = numero / this.clave;
            char caracter = (char) numero;
            String letra = Character.toString(caracter);
            res+=letra;
        }

        return res;
    }
}
