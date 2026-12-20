package co.com.neoris.franchise_management_api.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * JPA entity representing a branch belonging to a franchise.
 * Lombok generates the configured constructors, accessors, and builder.
 */
@Entity
@Table(name = "branches")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Branch {

    /**
     * Database-generated branch identifier.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "branch_id", nullable = false)
    private Long id;

    /**
     * Branch name, limited to 100 characters by the database mapping.
     */
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    /**
     * Franchise that owns this branch.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "franchise_id", nullable = false)
    private Franchise franchise;

}
