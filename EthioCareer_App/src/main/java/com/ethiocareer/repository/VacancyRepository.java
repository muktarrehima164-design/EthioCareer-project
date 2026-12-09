package com.ethiocareer.repository;

import com.ethiocareer.entity.Vacancy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VacancyRepository extends JpaRepository<Vacancy, Integer> {

    @Query("""
           SELECT v FROM Vacancy v
           WHERE LOWER(v.jobTitle) LIKE LOWER(CONCAT('%', :keyword, '%'))
              OR LOWER(v.jobType) LIKE LOWER(CONCAT('%', :keyword, '%'))
              OR LOWER(v.requirement) LIKE LOWER(CONCAT('%', :keyword, '%'))
           """)
    List<Vacancy> searchVacancies(@Param("keyword") String keyword);
}