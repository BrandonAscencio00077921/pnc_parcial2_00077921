package org.ncapas.parcial2ncapas.domain.dto.response.article;

import lombok.Data;
import org.ncapas.parcial2ncapas.common.enums.Type;
import org.ncapas.parcial2ncapas.domain.entities.MagicProvider;

import java.math.BigDecimal;

@Data
public class ArticleResponse {
    private Integer id;
    private String name;
    private Type type;
    private BigDecimal price;
    private MagicProvider magicProvider;
}
