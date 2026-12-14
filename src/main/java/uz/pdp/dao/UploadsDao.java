package uz.pdp.dao;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import uz.pdp.entity.Uploads;

import java.util.List;
import java.util.Optional;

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


    public List<Uploads> findAll() {
        String sql = "select * from file_upload";
        return jdbcTemplate.query( sql, BeanPropertyRowMapper.newInstance(Uploads.class) );
    }


    public Optional<Uploads> findById(Integer id) {
        String sql = "select * from file_upload where id = ?";
        try {
            Uploads uploads = jdbcTemplate.queryForObject(sql, BeanPropertyRowMapper.newInstance(Uploads.class), id);
            return Optional.of(uploads);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }




}
