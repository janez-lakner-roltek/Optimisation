package Service.Model.Tables;


import Service.Core.CurrentDateTime;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.Getter;
import lombok.Setter;

import jakarta.persistence.*;
import java.util.LinkedList;
import java.util.List;

@Getter
@Setter
@Table(name = "tPROD_ID_ProductType")
@Entity(name = "ProductType")
public class ProductType {

    @JsonManagedReference
  //  @OneToMany(mappedBy = "productType", fetch = FetchType.LAZY)
    private List<Product> products = new LinkedList<>();

    @Column(name = "anID")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "acName")
    private String name;

    @Column(name = "acDescription")
    private String description;

    @Column(name = "adDateInserted")
    private String dateInserted = new CurrentDateTime().getDatetime();

    @Column(name = "adDateUpdated")
    private String dateUpdated = new CurrentDateTime().getDatetime();

    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "anIDUserInserted")
    private User userInserted;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "anIDUserChanged")
    private User userUpdated;

    @Column(name = "anLineNo")
    private Integer lineNo;
}
