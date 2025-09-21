package fpuna.edu.py;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Lexer {

    private static final Pattern TOKEN_REGEX = Pattern.compile(
        "\\{|" +                // L_LLAVE
        "\\}|" +                // R_LLAVE
        "\\[|" +                // L_CORCHETE
        "\\]|" +                // R_CORCHETE
        "\\,|" +                // COMA
        "\\:|" +                // DOS_PUNTOS
        "\"(.*?)\"|" +          // STRING
        "[0-9]+(\\.[0-9]+)?([eE][+-]?[0-9]+)?|" +  // NUMBER
        "(true|TRUE)|(false|FALSE)|(null|NULL)"     // reservadas
    );

    public List<Token> analizarLinea(String linea) {
        List<Token> tokens = new ArrayList<>();
        Matcher matcher = TOKEN_REGEX.matcher(linea);

        int lastMatchEnd = 0;
        while (matcher.find()) {
            // verificar texto no reconocido (ignorando espacios en blanco)
            if (matcher.start() > lastMatchEnd) {
                String intermedio = linea.substring(lastMatchEnd, matcher.start());
                // Solo considerar error si hay caracteres que no sean espacios en blanco
                if (!intermedio.trim().isEmpty()) {
                    tokens.clear();
                    tokens.add(Token.ERROR_LEXICO);
                    return tokens;
                }
            }

            String lexema = matcher.group();
            if (lexema.equals("{")) tokens.add(Token.L_LLAVE);
            else if (lexema.equals("}")) tokens.add(Token.R_LLAVE);
            else if (lexema.equals("[")) tokens.add(Token.L_CORCHETE);
            else if (lexema.equals("]")) tokens.add(Token.R_CORCHETE);
            else if (lexema.equals(",")) tokens.add(Token.COMA);
            else if (lexema.equals(":")) tokens.add(Token.DOS_PUNTOS);
            else if (lexema.matches("^\".*\"$")) tokens.add(Token.LITERAL_CADENA);
            else if (lexema.matches("^[0-9].*")) tokens.add(Token.LITERAL_NUM);
            else if (lexema.equals("true") || lexema.equals("TRUE")) tokens.add(Token.PR_TRUE);
            else if (lexema.equals("false") || lexema.equals("FALSE")) tokens.add(Token.PR_FALSE);
            else if (lexema.equals("null") || lexema.equals("NULL")) tokens.add(Token.PR_NULL);

            lastMatchEnd = matcher.end();
        }

        // verificar basura al final (ignorando espacios en blanco)
        if (lastMatchEnd < linea.length()) {
            String resto = linea.substring(lastMatchEnd);
            if (!resto.trim().isEmpty()) {
                tokens.clear();
                tokens.add(Token.ERROR_LEXICO);
            }
        }

        return tokens;
    }
}
