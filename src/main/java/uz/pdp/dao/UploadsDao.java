package uz.pdp.dao;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import uz.pdp.entity.Uploads;

@Component
public class UploadsDao {


    private final JdbcTemplate jdbcTemplate;

    public UploadsDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(Uploads uploads) {
        String sql = "insert into file_upload (originalfilename, generatedname, size, mimetype) values (?, ?, ?, ?)";
        jdbcTemplate.update( sql, uploads.getOriginalFileName(), uploads.getGeneratedName(), uploads.getSize(), uploads.getMimeType() );
    }


    public Uploads findByGeneratedName(String generatedName) {
        String sql = "select * from file_upload where generatedname = ?";
        return jdbcTemplate.queryForObject( sql, BeanPropertyRowMapper.newInstance(Uploads.class), generatedName );
    }



}
