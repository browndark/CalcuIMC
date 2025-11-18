package com.bruno.calcuimc.util;
import com.bruno.calcuimc.model.Pessoa;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ArquivoUtil {

    // Nome padrão do arquivo
    public static final String NOME_ARQUIVO = "dados_pessoas.txt";

    // Salva a lista de pessoas no arquivo em formato CSV: nome,altura,peso
    public static void salvarPessoas(List<Pessoa> pessoas) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(NOME_ARQUIVO))) {
            for (Pessoa p : pessoas) {
                writer.write(p.getNome() + "," + p.getAltura() + "," + p.getPeso());
                writer.newLine();
            }
        }
    }

    // Carrega a lista de pessoas a partir do arquivo CSV
    public static List<Pessoa> carregarPessoas() throws IOException {
        List<Pessoa> pessoas = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(NOME_ARQUIVO))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                // Esperado: nome,altura,peso
                String[] partes = linha.split(",");
                if (partes.length == 3) {
                    String nome = partes[0];
                    double altura = Double.parseDouble(partes[1]);
                    double peso = Double.parseDouble(partes[2]);

                    Pessoa p = new Pessoa(nome, altura, peso);
                    pessoas.add(p);
                }
            }
        }

        return pessoas;
    }
}
