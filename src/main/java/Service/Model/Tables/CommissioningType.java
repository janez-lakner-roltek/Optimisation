package Service.Model.Tables;

import Service.Core.CurrentDateTime;
import lombok.Getter;
import lombok.Setter;

import jakarta.persistence.*;

@Entity(name = "tSYS_CommissioningType")
@Getter
@Setter
@Table(name = "tSYS_CommissioningType")
public class CommissioningType {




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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "anIDUserInserted")
    private User userInserted;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "anIDUserUpdated")
    private User userUpdated;

}
