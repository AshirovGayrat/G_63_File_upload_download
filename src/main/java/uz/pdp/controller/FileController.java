package uz.pdp.controller;

import org.springframework.core.io.FileSystemResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import uz.pdp.dto.BookDTO;

import java.awt.print.Book;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.UUID;


public class FileController {


    private final Path filePath = Path.of( "/Users/ashirov/IdeaProjects/g63/module_8/lesson_9_file_upload/src/main/resources/files" );



    @GetMapping("/create/book")
    public String createBookPage() {
        return "create_book";
    }


    @PostMapping("/create/book")
    public String createBook( @ModelAttribute BookDTO dto ) throws IOException {

        System.out.println( dto );

        for ( MultipartFile file: dto.getFiles() ) {
            String fileName = UUID.randomUUID() + "." + StringUtils.getFilenameExtension( file.getOriginalFilename() );
            Files.copy( file.getInputStream(), filePath.resolve(fileName), StandardCopyOption.REPLACE_EXISTING);
        }

        return "redirect:/create/book";
    }




    /*@ResponseBody
    @GetMapping("/download/{fileName:.+}")
    public ResponseEntity<FileSystemResource> downloadFile(@PathVariable("fileName") String fileName) {

        System.out.println( fileName );

        FileSystemResource resource = new FileSystemResource(filePath.resolve(fileName));

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header("Content-Disposition", "attachment; filename=" + fileName)
                .body(resource);

    }*/












}
