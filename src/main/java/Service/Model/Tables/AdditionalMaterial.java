package Service.Model.Tables;

import Service.Core.CurrentDateTime;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import jakarta.persistence.*;
import org.hibernate.annotations.LazyCollection;
import org.hibernate.annotations.LazyCollectionOption;

import java.time.LocalDateTime;
import java.util.List;


@Data
@Entity(name = "tORD_AdditionalyMaterial")
@Table(name = "tORD_AdditionalyMaterial")
public class AdditionalMaterial {

    @Id
    @Column(name = "anID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name ="anIDOrder", referencedColumnName =  "anID")
    private Order order;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name ="anIDMaterial", referencedColumnName =  "anID")
    private PROD_Material material;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Column(name = "anIDUserInserted")
    private Integer userInserted = 1;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Column(name = "anIDUserUpdated")
    private Integer userUpdated = 1;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Schema(description = "Date and time", example = "2016-01-01 01:12:22", requiredMode = Schema.RequiredMode.REQUIRED)
    @Column(name = "adDateInserted")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String dateInserted = new CurrentDateTime().getDatetime();

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Schema(description = "Date and time", example = "2016-01-01 01:12:22", requiredMode = Schema.RequiredMode.REQUIRED)
    @Column(name = "adDateUpdated")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private String dateUpdated = new CurrentDateTime().getDatetime();
}
