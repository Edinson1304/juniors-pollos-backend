package com.juniors.pollos.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;

@Component
public class ImageUploadUtil {

    @Value("${app.upload-dir:uploads/}")
    private String uploadDir;

    @Value("${app.base-url:http://localhost:8081}")
    private String baseUrl;

    public String guardarImagen(MultipartFile archivo, String subcarpeta) {
        if (archivo == null || archivo.isEmpty()) {
            return null;
        }
        try {
            Path rutaCarpeta = Paths.get(uploadDir).resolve(subcarpeta);
            if (!Files.exists(rutaCarpeta)) {
                Files.createDirectories(rutaCarpeta);
            }

            String extension = obtenerExtension(archivo.getOriginalFilename());
            String nombreUnico = UUID.randomUUID() + extension;
            Path rutaArchivo = rutaCarpeta.resolve(nombreUnico);

            Files.copy(archivo.getInputStream(), rutaArchivo, StandardCopyOption.REPLACE_EXISTING);

            String normalizedBaseUrl = baseUrl.endsWith("/") ? baseUrl.substring(0, baseUrl.length() - 1) : baseUrl;
            return normalizedBaseUrl + "/uploads/" + subcarpeta + "/" + nombreUnico;
        } catch (IOException e) {
            throw new RuntimeException("Error al guardar la imagen: " + e.getMessage());
        }
    }

    private String obtenerExtension(String nombreOriginal) {
        if (nombreOriginal != null && nombreOriginal.contains(".")) {
            return nombreOriginal.substring(nombreOriginal.lastIndexOf("."));
        }
        return ".jpg";
    }
}