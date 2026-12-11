package uz.pdp.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Uploads {

    private Integer id;
    private String originalFileName;
    private String generatedName;
    private long size;
    private String mimeType;

}
