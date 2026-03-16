package Service.Model.Tables;

import Service.Core.CurrentDateTime;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.Getter;
import lombok.Setter;


import jakarta.persistence.*;
import java.util.LinkedList;
import java.util.List;


@Getter
@Setter
@Entity
@Table(name = "tORD_Order")
public class Order {




    @JsonManagedReference
    @OneToMany(mappedBy = "order", fetch = FetchType.LAZY)
    private List<OrderMaterial> orderMaterials = new LinkedList<>();

    @JsonManagedReference
    @OneToMany(mappedBy = "order", fetch = FetchType.LAZY)
    private List<AdditionalMaterial> additionalyMaterials = new LinkedList<>();



    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @Column(name = "anID")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "acIngOID")
    private String ingOID;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "anIDClient")
    private Clients client;

    @Column(name = "anIDProject")
    private Long idProject;

    @Column(name = "anIDOrderType")
    private Long idOrderType;

    @Column(name = "anIDParity")
    private Long idParity;

    @Column(name = "abActive")
    private boolean active;

    @Column(name = "anIDOrderNameFormat")
    private Integer idOrderNameFormat;

    @Column(name = "anNameIndex")
    private int nameIndex;

    @Column(name = "acName")
    private String name;

    @Column(name = "anYear")
    private int year;

    @Column(name = "acCreatedLocation")
    private String createdLocation;

    @Column(name = "acDescription")
    private String description;

    @Column(name = "acNotes")
    private String notes;

    @Column(name = "acReference")
    private String reference;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "anIDCommercialist")
    private User commercialist;

    @Column(name = "anIDBornfight")
    private Long idBornfight;

    @Column(name = "acSystem")
    private String system;

    @Column(name = "acQty")
    private String quantity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "anIDStatus")
    private Status status;

    @Column(name = "acDeleteReason")
    private String deleteReason;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "anIDUserInserted")
    private User userInserted;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "anIDUserUpdated")
    private User userUpdated;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "anIDINGUserUpdated")
    private User userINGUpdated;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "anIDINGUserInserted")
    private User userINGInserted;

    @Column(name = "adDateInserted")
    private String dateInserted = new CurrentDateTime().getDatetime();

    @Column(name = "adDateUpdated")
    private String dateUpdated = new CurrentDateTime().getDatetime();

    @Column(name ="adINGDateUpdated")
    private String dateINGUpdated;

    @Column(name ="adINGDateInserted")
    private String dateINGInserted;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "anIDPRODSystem")
    private Product product;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "anIDAssignedUser")
    private User assignedUser;
}
