package uz.pdp.dto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class BookDTO{
    private String title;
    private int pages;
    private double price;
    private MultipartFile[] files;

}
