package com.example.demo.googlewebscrapper.repository;

import com.example.demo.googlewebscrapper.models.Webpage;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Repository
public interface WebpageRepository extends CrudRepository<Webpage, Integer> {
    @Query("SELECT w FROM Webpage w WHERE " +
            "LOWER(w.domain) LIKE LOWER(CONCAT('%', :text, '%')) OR " +
            "LOWER(w.description) LIKE LOWER(CONCAT('%', :text, '%')) OR " +
            "LOWER(w.title) LIKE LOWER(CONCAT('%', :text, '%')) OR " +
            "LOWER(w.url) LIKE LOWER(CONCAT('%', :text, '%'))")
    Page<Webpage> searchByText(@Param("text") String text, Pageable pageable);

    //como que hibernate ya se da cuenta de que estamos buscando por la url
    Webpage findByUrl(String url);


}
