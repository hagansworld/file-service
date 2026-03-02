package com.fileservice.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public interface FileService {
    /**
     * Uploads a file to the specified path.
     *
     * @param path The destination path where the file will be stored.
     * @param file The file to be uploaded (MultipartFile).
     * @return A string representing the file's location or name after upload.
     * @throws IOException If an error occurs during the file upload process.
     */
    String uploadFile(String path, MultipartFile file ) throws IOException;


    /**
     * Retrieves a file as an InputStream from the specified path.
     *
     * @param path The directory where the file is stored.
     * @param fileName The name of the file to retrieve.
     * @return An InputStream of the requested file.
     * @throws  IOException If the file cannot be found at the given location.
     */

    InputStream getFile(String path, String fileName) throws IOException;

}
