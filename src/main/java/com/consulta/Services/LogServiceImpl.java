package com.consulta.Services;

import org.springframework.stereotype.Service;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

@Service
public class LogServiceImpl implements LogService {

    private static final String LOG_FILE_PATH = "logs/migration.log";

    @Override
    public String getMigrationLogs() throws IOException {
        try {
            java.util.List<String> lines = Files.readAllLines(Paths.get(LOG_FILE_PATH), StandardCharsets.UTF_8);
            java.util.Collections.reverse(lines); // Reverse the order of lines
            return String.join(System.lineSeparator(), lines); // Join them back with system's line separator
        } catch (IOException e) {
            // Si el archivo no existe aún, retornar un string vacío en lugar de un error.
            return "No se han registrado migraciones todavía.";
        }
    }

    @Override
    public Integer getLastMigratedId() throws IOException {
        try {
            // Read all lines from the log file
            java.util.List<String> lines = Files.readAllLines(Paths.get(LOG_FILE_PATH), StandardCharsets.UTF_8);

            // Iterate from the end to find the last valid ID
            for (int i = lines.size() - 1; i >= 0; i--) {
                String line = lines.get(i);
                // Expected format: YYYY-MM-DD HH:mm:ss - ID: {id}
                if (line.contains(" - ID: ")) {
                    try {
                        String idPart = line.substring(line.indexOf(" - ID: ") + " - ID: ".length()).trim();
                        return Integer.parseInt(idPart);
                    } catch (NumberFormatException e) {
                        // Log error if ID part is not a valid number, but continue searching
                        System.err.println("Error parsing ID from log line: " + line + " - " + e.getMessage());
                    }
                }
            }
            return null; // No valid ID found
        } catch (IOException e) {
            // If the file does not exist yet, return null
            return null;
        }
    }

    @Override
    public long countMigratedRecords() throws IOException {
        try {
            // Read all lines from the log file and return the size
            return Files.readAllLines(Paths.get(LOG_FILE_PATH), StandardCharsets.UTF_8).size();
        } catch (IOException e) {
            // If the file does not exist yet, return 0
            return 0;
        }
    }
}
