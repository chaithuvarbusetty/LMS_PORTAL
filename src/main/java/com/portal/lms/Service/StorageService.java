package com.portal.lms.Service;



import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import java.util.List;

@Service
public class StorageService {

    public List<String> getAllFiles(Path uploadDir) {
        try {
            return Files.list(uploadDir)
                    .map(path -> path.getFileName().toString())
                    .toList();
        } catch (IOException e) {
            throw new RuntimeException("Unable to list files", e);
        }
    }

}
