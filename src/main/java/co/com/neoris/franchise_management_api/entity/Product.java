package co.com.neoris.franchise_management_api.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * JPA entity representing a product held by a branch.
 * Lombok generates the configured constructors, accessors, and builder.
 */
@Entity
@Table(name = "products")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Product {

    /**
     * Database-generated product identifier.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id", nullable = false)
    private Long id;

    /**
     * Product name, limited to 100 characters by the database mapping.
     */
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    /**
     * Current stock quantity.
     */
    @Column(name = "stock", nullable = false)
    private Integer stock;

    /**
     * Branch that owns this product.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "branch_id", nullable = false)
    private Branch branch;

}
