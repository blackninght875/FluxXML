package com.consulta.Services;

import java.io.IOException;

public interface LogService {
    String getMigrationLogs() throws IOException;
    Integer getLastMigratedId() throws IOException;
    long countMigratedRecords() throws IOException;
}
