package org.ncapas.parcial2ncapas.domain.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.ncapas.parcial2ncapas.common.enums.Type;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="magic_provider")
public class MagicProvider {
    @Id
    @Column(name="id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private Type type;
}
