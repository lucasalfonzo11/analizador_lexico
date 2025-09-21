package fpuna.edu.py;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.err.println("Uso: java Main <entrada> <salida>");
            System.exit(1);
        }

        String entrada = args[0];
        String salida = args[1];

        Lexer lexer = new Lexer();

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(entrada), StandardCharsets.UTF_8));
                BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(salida), StandardCharsets.UTF_8))) {

            String linea;
            while ((linea = br.readLine()) != null) {
                List<Token> tokens = lexer.analizarLinea(linea);
                if (tokens.size() == 1 && tokens.get(0) == Token.ERROR_LEXICO) {
                    bw.write("ERROR_LEXICO");
                } else {
                    for (int i = 0; i < tokens.size(); i++) {
                        bw.write(tokens.get(i).name());
                        if (i < tokens.size() - 1) {
                            bw.write("\t"); // tab entre tokens
                        }
                    }
                }
                bw.newLine();
            }

            // añadir EOF al final del archivo completo
            bw.write(Token.EOF.name());
            bw.newLine();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
