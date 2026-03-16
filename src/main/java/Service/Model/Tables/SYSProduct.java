package Service.Model.Tables;

import Service.Core.CurrentDateTime;
import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.Getter;
import lombok.Setter;

import jakarta.persistence.*;

@Getter
@Setter
@Entity
@Table(name = "tSYS_Product")
public class SYSProduct {

    @Column(name = "anID")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "acName")
    private String name;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "anIDProductType")
    private ProductType productType;

    @Column(name = "anIDUserInserted")
    private Integer userInserted = 1;

    @Column(name = "anIDUserUpdate")
    private Integer userUpdated = 1;

    @Column(name = "adDateInserted")
    private String dateInserted = new CurrentDateTime().getDatetime();

    @Column(name = "adDateUpdated")
    private String dateUpdated = new CurrentDateTime().getDatetime();

    @Column(name = "acOIDProduktkatalog")
    private String produktKatalog;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "anIDPRODProduct")
    private Product product;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "anIDPRODMaterial")
    private PROD_Material material;

}
