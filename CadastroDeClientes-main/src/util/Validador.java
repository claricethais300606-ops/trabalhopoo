package util;

public class Validador {

    public static boolean validarNome(String nome) {
        String regexNome = "^[A-Za-zÀ-ÿ ]+$";
        return nome.matches(regexNome);
    }

    public static boolean validarEmail(String email) {
        String regexEmail = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        return email.matches(regexEmail);
    }

    public static boolean validarTelefone(String telefone) {
        String regexTelefone = "^\\(\\d{2}\\)\\s?\\d{4,5}-\\d{4}$";
        return telefone.matches(regexTelefone);
    }

}