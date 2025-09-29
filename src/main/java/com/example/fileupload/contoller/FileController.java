package com.example.fileupload.controller;

import com.example.fileupload.service.FileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/files")
public class FileController {

    @Autowired
    private FileStorageService storageService;

    @PostMapping("/upload")
    public ResponseEntity<List<String>> upload(@RequestParam("files") List<MultipartFile> files)
            throws IOException {
        List<String> saved = files.stream()
                .map(file -> {
                    try {
                        return storageService.saveFile(file);
                    } catch (IOException e) {
                        throw new RuntimeException("Failed to store " + file.getOriginalFilename(), e);
                    }
                })
                .collect(Collectors.toList());
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/download/{filename}")
    public ResponseEntity<Resource> download(@PathVariable String filename)
            throws MalformedURLException {
        Path file = storageService.load(filename);
        Resource resource = new UrlResource(file.toUri());
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + resource.getFilename() + "\"")
                .body(resource);
    }
}
