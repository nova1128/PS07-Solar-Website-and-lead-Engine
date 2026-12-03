package com.solar.leadengine.repository;
import com.solar.leadengine.domain.ContentPage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContentPageRepository extends JpaRepository<ContentPage, Long> {
    java.util.Optional<ContentPage> findBySlugAndPublishedTrue(String slug);
    List<ContentPage> findByPublishedTrue();
}
