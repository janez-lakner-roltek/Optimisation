package Service.Model.Tables;

import Service.Core.CurrentDateTime;
import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.Getter;
import lombok.Setter;


import jakarta.persistence.*;

@Entity(name = "tPROD_StockMovement")
@Getter
@Setter
@Table(name = "tPROD_StockMovement")
public class StockMovement {

    @Column(name = "anID")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "anIDMaterial")
    private PROD_Material material;

    @Column(name = "anQuantity_in")
    private Double quantityIn;

    @Column(name = "anX_in")
    private Double xIn;

    @Column(name = "anY_in")
    private Double yIn;

    @Column(name = "anQuantity_in_new")
    private Double quantityInNew;

    @Column(name = "anX_in_new")
    private Double xInNew;

    @Column(name = "anY_in_new")
    private Double yInNew;

    @Column(name = "anQuantity_out")
    private Double quantityOut;

    @Column(name = "anX_out")
    private Double xOut;

    @Column(name = "anY_out")
    private Double yOut;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "anIDUnit")
    private Unit unit;

    @Column(name = "anIDStockPiece_in")
    private Long stockPieceIn;

    @Column(name = "anIDStockPiece_out")
    private Long stockPieceOut;

    @Column(name = "anIDStorageUnitShelfLocation_in")
    private Long storageUnitShelfLocationIn;

    @Column(name = "anIDStorageUnitShelfLocation_out")
    private Long storageUnitShelfLocationOut;

    @Column(name = "anIDTransportUnit")
    private Long transportUnit;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "anIDOrdOrder")
    private Order order;

    @Column(name = "anIDOrdPosition")
    private Long ordPosition;

    @Column(name = "acOperation")
    private String operation;

    @Column(name = "anIDUserInserted")
    private Integer userInserted = 1;

    @Column(name = "anIDUserUpdated")
    private Integer userUpdated = 1;

    @Column(name = "adDateInserted")
    private String dateInserted = new CurrentDateTime().getDatetime();

    @Column(name = "adDateUpdated")
    private String dateUpdated = new CurrentDateTime().getDatetime();

    @Column(name = "adDateTimeExecuted")
    private String dateTimeExecuted;

    @Column(name = "anWeight_in")
    private Double weightIn;

    @Column(name = "anWeight_in_new")
    private Double weightInNew;

    @Column(name = "anWeight_out")
    private Double weightOut;

    @Column(name = "anIDUMWeight")
    private Long idUMWeight;

    @Column(name = "anIDUMX")
    private Long idUMX;

    @Column(name = "anIDUMY")
    private Long idUMY;

    @Column(name = "anIDOrdPositionSerial")
    private Long idOrdPositionSerial;
}
