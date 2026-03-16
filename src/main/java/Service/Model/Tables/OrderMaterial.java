package Service.Model.Tables;

import Service.Core.CurrentDateTime;
import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.Getter;
import lombok.Setter;

import jakarta.persistence.*;

@Entity
@Setter
@Getter
@Table(name = "tORD_OrderMaterial")
public class OrderMaterial {

    @Column(name = "anID")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "acIngOID")
    private String ingOID;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "anIDOrder")
    private Order order;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "anIDPosition")
    private Position position;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "anIDMaterial")
    private PROD_Material material;

    @Column(name = "anPosQuantity")
    private double posQuantity;

    @Column(name = "anPosQuantitySum")
    private double posQuantitySum;

    @Column(name = "anPosXSum")
    private double posXSum;

    @Column(name = "anPosYSum")
    private double posYSum;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "anIDUserInserted")
    private User userInserted;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "anIDUserUpdated")
    private User userUpdated;

    @Column(name = "adDateInserted")
    private String dateInserted = new CurrentDateTime().getDatetime();

    @Column(name = "adDateUpdated")
    private String dateUpdated = new CurrentDateTime().getDatetime();

    @Column(name = "anIDUserInsertedING")
    private int userInsertedING;

    @Column(name = "anIDUserUpdatedING")
    private int userUpdatedING;

    @Column(name = "adDateInsertedING")
    private String dateInsertedING = new CurrentDateTime().getDatetime();

    @Column(name = "adDateUpdatedING")
    private String dateUpdatedING = new CurrentDateTime().getDatetime();

    @Column(name = "abActive")
    private boolean active;
}
