package com.consulta.Services;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface EntradaMigrationService {
	 /** Migra un registro por id. Retorna true si se migró algo (viejo->nuevo) */
    boolean migrateById(Integer id);

    /** Migra todos los registros con formato viejo. Retorna cantidad migrada. */
    int migrateAll();

    /**
     * Migra registros a partir de IDs leídos de un archivo CSV.
     * @param file El archivo CSV que contiene los IDs.
     * @return La cantidad de registros migrados.
     * @throws IOException Si ocurre un error al leer el archivo.
     */
    int migrateFromCsv(MultipartFile file) throws IOException;
}
