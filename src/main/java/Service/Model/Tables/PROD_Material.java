package Service.Model.Tables;

import Service.Core.CurrentDateTime;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.Getter;
import lombok.Setter;



import jakarta.persistence.*;
import org.hibernate.annotations.LazyCollection;

import java.util.LinkedList;
import java.util.List;

@Entity
@Getter
@Setter

@Table(name = "tPROD_Material")
public class PROD_Material {

    @JsonManagedReference
    @OneToMany(mappedBy = "material", fetch = FetchType.LAZY)
    private List<OrderMaterial> orderMaterials = new LinkedList<>();

    @JsonManagedReference
    @OneToMany(mappedBy = "material", fetch = FetchType.LAZY)
    private List<StockMovement> stockMovements = new LinkedList<>();

    @JsonManagedReference
    @OneToMany(mappedBy = "material", fetch = FetchType.LAZY)
    private List<AdditionalMaterial> additionalyMaterials = new LinkedList<>();

    @JsonManagedReference
    @OneToMany(mappedBy = "material", fetch = FetchType.LAZY)
    private List<PlanBendingStock> planBendingStock = new LinkedList<>();

    @JsonManagedReference
    @OneToMany(mappedBy = "material", fetch = FetchType.LAZY)
    private List<MaterialCode> materialCodesList = new LinkedList<>();

    @JsonManagedReference
    @OneToMany(mappedBy = "material", fetch = FetchType.LAZY)
    private List<MaterialAttachment> materialAttachmentList = new LinkedList<>();


    @JsonManagedReference
    @OneToMany(mappedBy = "material", fetch = FetchType.LAZY)
    private List<MaterialText> materialTextsList = new LinkedList<>();

    @JsonManagedReference
    @OneToMany(mappedBy = "material", fetch = FetchType.LAZY)
    private List<WHOrderMaterial> whOrderMaterialList = new LinkedList<>();

    @JsonManagedReference
    @OneToMany(mappedBy = "material", fetch = FetchType.LAZY)
    private List<MaterialTranslation> materialTranslationsList = new LinkedList<>();

    @JsonManagedReference
    @OneToMany(mappedBy = "material", fetch = FetchType.LAZY)
    private List<MaterialProperty> materialPropertyList = new LinkedList<>();

    @JsonManagedReference
    @OneToMany(mappedBy = "material", fetch = FetchType.LAZY)
    private List<StoragePositionsOccupied> storageLocations = new LinkedList<>();

    @Column(name = "anID")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "acOID")
    private String oid;

    @Column(name = "acName")
    private String name;

    @Column(name = "acShortName")
    private String shortName;

    @Column(name = "acArtNr")
    private String artNr;

    @Column(name = "acDescription")
    private String description;

    @Column(name = "abActive")
    private int active;

    @Transient
    @Column(name = "anIDUnit")
    private Long idUnit;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "anIDUnit", referencedColumnName =  "anID")
    private Unit unit;

    @Transient
    @Column(name = "anIDWarenGroup")
    private Long idWarenGroup;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "anIDWarenGroup", referencedColumnName =  "anID")
    private WarenGroup warenGroup;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "anIDProductDirectory", referencedColumnName =  "anID")
    private ProductDirectory productDirectory;

    @Transient
    @Column(name = "anIDProductGroup")
    private Long idProductGroup;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "anIDProductGroup", referencedColumnName =  "anID")
    private ProductGroup productGroup;

    @Transient
    @Column(name = "anIDProvisionGroup")
    private Long idProvisionGroup;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "anIDProvisionGroup", referencedColumnName =  "anID")
    private ProvisionGroup provisionGroup;

    @Transient
    @Column(name = "anIDCostCenter")
    private Long idCostCenter;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "anIDCostCenter", referencedColumnName =  "anID")
    private CostCenter costCenter;

    @Transient
    @Column(name = "anIDMaterialGroup")
    private Long idMaterialGroup;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = " anIDMaterialGroup",  referencedColumnName = "anID")
    private MaterialGroup materialGroup;

    @Column(name = "anVK1")
    private Double vk1;

    @Column(name = "anVK2")
    private Double vk2;

    @Column(name = "anEK1")
    private Double ek1;

    @Column(name = "anVKPreisart")
    private Integer VKPreisart;

    @Transient
    @Column(name = "anVKIDUnit")
    private Long idVKUnit;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "anvKIDUnit", referencedColumnName = "anID")
    private Unit vkUnit;

    @Column(name = "anVKPreisper")
    private Integer WKPreisper;

    @Column(name = "abLocked")
    private Integer locked;

    @Column(name = "acDeleteReason")
    private String deleteReason;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "anIDCommissioningType")
    private CommissioningType commissioningType;

    @ManyToOne
    @JoinColumn(name = "anIDUserInserted")
    private User userInserted;

    @ManyToOne
    @JoinColumn(name = "anIDUserUpdated")
    private User userUpdated;

    @ManyToOne
    @JoinColumn(name = "anIDINGUserUpdated")
    private User userINGUpdated;

    @ManyToOne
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

}
