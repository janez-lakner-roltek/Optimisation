package Service.Model.Tables;


import Service.Core.CurrentDateTime;
import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.Getter;
import lombok.Setter;

import jakarta.persistence.*;

@Getter
@Setter
@Entity(name = "Product")
@Table(name = "tPROD_ID_Product")
public class Product {




    @Column(name = "anID")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "acName")
    private String name;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "anIDProductType")
    private ProductType productType;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "anIDUserInserted")
    private User userInserted;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "anIDUserUpdate")
    private User userUpdated;

    @Column(name = "adDateInserted")
    private String dateInserted = new CurrentDateTime().getDatetime();

    @Column(name = "adDateUpdated")
    private String dateUpdated = new CurrentDateTime().getDatetime();

    @Column(name = "acOIDProduktkatalog")
    private String produktKatalog;

}
