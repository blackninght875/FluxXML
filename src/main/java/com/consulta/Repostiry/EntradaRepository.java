package com.consulta.Repostiry;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.consulta.Model.Entrada;

@Repository
public interface EntradaRepository extends JpaRepository<Entrada, Integer> {

	 // Cuenta cuántos podrían necesitar migración
    @Query(value = """
        SELECT COUNT(1)
        FROM [dbo].[Entradas] e
        WHERE CONVERT(nvarchar(max), e.[Contenido_XML]) IS NOT NULL
          AND LTRIM(RTRIM(CONVERT(nvarchar(max), e.[Contenido_XML]))) <> ''
          AND (
              CONVERT(nvarchar(max), e.[Contenido_XML]) LIKE '%<codificador_seleccion_simple%'
              OR CONVERT(nvarchar(max), e.[Contenido_XML]) LIKE '%<texto%'
          )
          AND CONVERT(nvarchar(max), e.[Contenido_XML]) NOT LIKE '%<direccion%'
        """, nativeQuery = true)
    long countPendientesMigrar();

    // Para ver el XML de un ID (útil para /preview)
    @Query(value = """
        SELECT CONVERT(nvarchar(max), e.[Contenido_XML])
        FROM [dbo].[Entradas] e
        WHERE e.[Id] = :id
        """, nativeQuery = true)
    String findContenidoXmlById(@Param("id") Integer id);

    Optional<Entrada> findTopByOrderByIdDesc();
}
