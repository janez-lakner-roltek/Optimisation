package Service.Model.Tables;

import Service.Core.CurrentDateTime;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.Getter;
import lombok.Setter;

import jakarta.persistence.*;
import java.util.LinkedList;
import java.util.List;

@Getter
@Setter
@Entity(name = "tORD_Position_new")
@Table(name = "tORD_Position")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Position {

    @JsonManagedReference
   // @OneToMany(mappedBy = "Position", fetch = FetchType.LAZY)
    private List<OrderMaterial> orderMaterials = new LinkedList<>();



    @Column(name = "anID")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "anIDOrder")
    private Long idOrder;

    @Column(name = "acIngOID")
    private String ingOID;

    @Column(name = "anIDProduct")
    private Long idProduct;

    @Column(name = "anPosNr")
    private Long posNr;

    @Column(name = "acDescription")
    private String description;

    @Column(name = "anPosQuantity")
    private Double posQuantity;

    @Column(name = "anPosQuantitySum")
    private Double posQuantitySum;

    @Column(name = "anPosXSum")
    private Double posXSum;

    @Column(name = "anPosYSum")
    private Double posYSum;

    @Column(name = "anIDUserInserted")
    private Integer userInserted = 1;

    @Column(name = "anIDUserUpdated")
    private Integer userUpdated = 1;

    @Column(name = "adDateInserted")
    private String dateInserted = new CurrentDateTime().getDatetime();

    @Column(name = "adDateUpdated")
    private String dateUpdated = new CurrentDateTime().getDatetime();


    @Column(name = "anIDUserInsertedING")
    private Integer userInsertedING;

    @Column(name = "anIDUserUpdatedING")
    private Integer userUpdatedING;

    @Column(name = "adDateInsertedING")
    private String dateInsertedING;

    @Column(name = "adDateUpdatedING")
    private String dateUpdatedING;


    @Column(name = "abActive")
    private boolean isActive;

    @JsonManagedReference
    @ManyToOne
    @JoinColumn(name = "anIDSYSProduct")
    private SYSProduct sysProduct;

    @Column(name = "anIDPLNPartlistIngoVersion")
    private Long partlistIngoVersion;
}