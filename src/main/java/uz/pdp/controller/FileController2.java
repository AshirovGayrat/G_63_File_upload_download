package uz.pdp.controller;

import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import uz.pdp.dao.UploadsDao;
import uz.pdp.entity.Uploads;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Controller
public class FileController2 {


    private final Path path = Path.of( "/Users/ashirov/IdeaProjects/g63/module_8/lesson_9_file_upload/src/main/resources/files" );

    private final UploadsDao uploadsDao;

    public FileController2(UploadsDao uploadsDao) {
        this.uploadsDao = uploadsDao;
    }


    @GetMapping("/upload")
    public String createPage() {
        return "upload";
    }

    @PostMapping("/upload")
    public String upload(@RequestParam("file") MultipartFile file) throws IOException {

        String originalFilename = file.getOriginalFilename();
        String newName = UUID.randomUUID() + "." + StringUtils.getFilenameExtension(originalFilename);
        Files.copy( file.getInputStream(), path.resolve(newName), StandardCopyOption.REPLACE_EXISTING);

        Uploads uploads = new Uploads();
        uploads.setOriginalFileName(originalFilename);
        uploads.setGeneratedName(newName);
        uploads.setSize( file.getSize() );
        uploads.setMimeType( file.getContentType() ); //

        uploadsDao.save(uploads);

        return "redirect:/upload";
    }


    @GetMapping("/download/{fileName:.+}")
    public ResponseEntity<FileSystemResource> download(@PathVariable("fileName") String fileName) {

        Uploads uploads = uploadsDao.findByGeneratedName(fileName);

        FileSystemResource resource = new FileSystemResource( path.resolve(fileName) );

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(uploads.getMimeType()))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + uploads.getOriginalFileName())
                .body( resource );
    }



}
