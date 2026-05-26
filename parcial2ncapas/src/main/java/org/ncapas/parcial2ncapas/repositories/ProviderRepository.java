package org.ncapas.parcial2ncapas.repositories;

import org.ncapas.parcial2ncapas.domain.entities.MagicProvider;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProviderRepository extends JpaRepository<MagicProvider, Long> {
    boolean existsByNameIgnoreCase(String name);
}
