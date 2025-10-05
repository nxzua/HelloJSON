package iscteiul.ista;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.*;

public class App {
    private static final String FIRSTNAMES_F_FILE = "data/firstnames_f.json";
    private static final String FIRSTNAMES_M_FILE = "data/firstnames_m.json";
    private static final String SURNAMES_FILE = "data/surnames.json";
    private static final String STUDENTS_CSV_FILE = "data/students.cvs";  // ← cuidado com a extensão .csv
    private static final int INITIAL_NUMBER = 21000;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Gson gson = new Gson();

        try {
            // Pedir ao utilizador o número de alunos
            System.out.print("Quantos alunos quer gerar? ");
            int totalStudents = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            // Carregar nomes dos ficheiros JSON
            List<String> femaleNames = readNameList(gson, FIRSTNAMES_F_FILE);
            List<String> maleNames = readNameList(gson, FIRSTNAMES_M_FILE);
            List<String> surnames = readNameList(gson, SURNAMES_FILE);

            // Unir nomes próprios
            List<String> firstNames = new ArrayList<>();
            firstNames.addAll(femaleNames);
            firstNames.addAll(maleNames);

            // Preparar para gerar nomes únicos
            Set<String> generatedNames = new HashSet<>();
            List<Student> students = new ArrayList<>();
            Random random = new Random();
            int currentNumber = INITIAL_NUMBER;

            while (students.size() < totalStudents) {
                String firstName = firstNames.get(random.nextInt(firstNames.size()));
                String surname = surnames.get(random.nextInt(surnames.size()));
                String fullName = firstName + " " + surname;

                if (!generatedNames.contains(fullName)) {
                    generatedNames.add(fullName);
                    students.add(new Student(fullName, currentNumber++));
                }
            }

            // Escrever para CSV
            try (FileWriter writer = new FileWriter(STUDENTS_CSV_FILE)) {
                for (Student s : students) {
                    writer.write(s.toCSV() + "\n");
                }
            }

            System.out.println("Ficheiro CSV gerado com sucesso em: " + STUDENTS_CSV_FILE);

        } catch (IOException e) {
            System.err.println("Erro ao ler os ficheiros JSON: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.err.println("Por favor introduza um número inteiro.");
        }
    }

    private static List<String> readNameList(Gson gson, String filePath) throws IOException {
        try (FileReader reader = new FileReader(filePath)) {
            Type listType = new TypeToken<List<String>>() {}.getType();
            return gson.fromJson(reader, listType);
        }
    }
}