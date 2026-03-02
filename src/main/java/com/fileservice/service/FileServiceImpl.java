package com.fileservice.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

public class FileServiceImpl implements FileService {
    @Override
    public String uploadFile(String path, MultipartFile file) throws IOException {
        // get the  name of file
        String fileName = file.getOriginalFilename();

        // get the path
        String filePath = path + File.separator + fileName;

        // create a file object
        File f = new File(path);
        if (!f.exists()) {
            f.mkdir();
        }

        // copy the file or upload to the filepath
        Files.copy(file.getInputStream(), Paths.get(filePath));

        return fileName;
    }


    @Override
    public InputStream getFile(String path, String fileName) throws IOException {
        String filePath = path + File.separator + fileName;

        return new FileInputStream(filePath);
    }
}
