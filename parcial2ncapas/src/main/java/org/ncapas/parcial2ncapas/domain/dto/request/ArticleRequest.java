package org.ncapas.parcial2ncapas.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import org.ncapas.parcial2ncapas.common.enums.Type;
import org.ncapas.parcial2ncapas.domain.entities.MagicProvider;

import java.math.BigDecimal;

@Setter @Getter
public class ArticleRequest {
    @NotBlank
    private String name;

    @NotBlank
    private Type type;

    @Positive
    private BigDecimal price;

    @NotBlank
    private MagicProvider magicProvider;
}
