package Service.Model.Tables;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;


import jakarta.persistence.*;
import java.util.LinkedList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "tSYS_ID_Unit")
public class Unit {

    @JsonManagedReference
    @OneToMany(mappedBy = "unit", fetch = FetchType.LAZY)
    private List<StockMovement> stockMovements = new LinkedList<>();

    @JsonManagedReference
    @OneToMany(mappedBy = "unit", fetch = FetchType.LAZY)
    private List<PROD_Material> unitList = new LinkedList<>();

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Column(name = "anID")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Schema(required = true, example = "cm")
    @Column(name = "acName")
    private String name;

    @ApiModelProperty(required = true, example="kos")
    @Column(name = "acAbbreviation")
    private String abbreviation;

    @ApiModelProperty(required = true, example=" ")
    @Column(name = "acDescription")
    private String description;

    @JsonProperty(required = true,access = JsonProperty.Access.WRITE_ONLY)
    @Transient
    @Column(name = "anIDUnitType")
    private int idUnitType;



    @ApiModelProperty(required = true, example = "0")
    @Column(name = "abActive")
    private boolean active;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Column(name = "anIDUserInserted")
    private Integer userInserted = 1;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Column(name = "anIDUserChanged")
    private Integer userChanged = 1;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @ApiModelProperty(required = true, example = "2016-01-01 01:12:22")
    @Column(name = "adDateInserted")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String dateInserted = new CurrentDateTime().getDatetime();

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @ApiModelProperty(required = true, example = "2016-01-01 01:12:22")
    @Column(name = "adDateUpdated")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String dateUpdated = new CurrentDateTime().getDatetime();

}
