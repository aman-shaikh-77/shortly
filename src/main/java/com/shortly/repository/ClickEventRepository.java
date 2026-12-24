package com.shortly.repository;

import com.shortly.entity.ClickEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;


public interface ClickEventRepository extends JpaRepository<ClickEvent, Long> {

    long countByShortUrlId(Long shortUrlId);

    long countByShortUrlIdAndClickedAtBetween(Long shortUrlId, Instant start, Instant end);

    List<ClickEvent> findByShortUrlIdAndClickedAtAfterOrderByClickedAtDesc(Long shortUrlId, Instant since);
}
