package uz.pdp.controller;

import com.sun.net.httpserver.Headers;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.function.ServerRequest;
import uz.pdp.dao.UploadsDao;
import uz.pdp.entity.Uploads;

import java.nio.file.Path;

@Controller
@RequestMapping("/books")
public class BookController {

    private final Path path = Path.of("/Users/ashirov/IdeaProjects/g63/module_8/lesson_9_file_upload/src/main/resources/files");



    private final UploadsDao uploadsDao;

    public BookController(UploadsDao uploadsDao) {
        this.uploadsDao = uploadsDao;
    }

    @GetMapping("/list")  // /books/list
    public ModelAndView bookList() {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName( "books" );
        modelAndView.addObject( "uploads", uploadsDao.findAll() );
        return modelAndView;
    }



    //   "/books/download"

    @GetMapping("/download/{id}")
    public ResponseEntity<FileSystemResource> download(@PathVariable("id") Integer id) {
        Uploads uploads = uploadsDao.findById(id).orElseThrow(() -> new RuntimeException("Book with id " + id + " not found."));

        FileSystemResource resource = new FileSystemResource( path.resolve( uploads.getGeneratedName() ) );

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType( uploads.getMimeType() ))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename="+uploads.getOriginalFileName())
                .body(resource);
    }


    @GetMapping("/open/{id}")
    public ResponseEntity<FileSystemResource> open(@PathVariable("id") Integer id) {
        Uploads uploads = uploadsDao.findById(id).orElseThrow(() -> new RuntimeException("Book with id " + id + " not found."));

        FileSystemResource resource = new FileSystemResource( path.resolve( uploads.getGeneratedName() ) );

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType( uploads.getMimeType() ))
                .body(resource);
    }




}
