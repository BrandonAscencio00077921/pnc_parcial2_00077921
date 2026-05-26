package org.ncapas.parcial2ncapas.domain.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.ncapas.parcial2ncapas.common.enums.Type;

import java.math.BigDecimal;


@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name="magic_article")
public class MagicArticle {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="id")
    private Integer id;

    private String name;
    private Type type;

    @Positive
    private BigDecimal price;

    @ManyToOne
    @JoinColumn(name = "magic_provider_id")
    private MagicProvider magicProvider;
}
