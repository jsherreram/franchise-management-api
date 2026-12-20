package co.com.neoris.franchise_management_api.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * JPA entity representing a franchise and its branches.
 * Lombok generates the configured constructors, accessors, and builder.
 */
@Entity
@Table(name = "franchises")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Franchise {

    /**
     * Database-generated franchise identifier.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "franchise_id", nullable = false)
    private Long id;

    /**
     * Franchise name, limited to 100 characters by the database mapping.
     */
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    /**
     * Branches associated with this franchise; loaded lazily.
     */
    @OneToMany(mappedBy = "franchise", fetch = FetchType.LAZY)
    private List<Branch> branches = new ArrayList<>();

}
