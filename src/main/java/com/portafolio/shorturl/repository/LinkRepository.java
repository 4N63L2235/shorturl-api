package com.portafolio.shorturl.repository;
import com.portafolio.shorturl.entity.Link;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface LinkRepository extends JpaRepository<Link,Long> { Optional<Link> findByCode(String code); }
