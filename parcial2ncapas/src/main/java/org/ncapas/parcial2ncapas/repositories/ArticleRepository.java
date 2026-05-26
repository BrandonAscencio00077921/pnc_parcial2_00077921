package org.ncapas.parcial2ncapas.repositories;

import org.ncapas.parcial2ncapas.domain.entities.MagicArticle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticleRepository extends JpaRepository<MagicArticle, Long> {
    boolean existsByNameIgnoreCase(String name);
}
