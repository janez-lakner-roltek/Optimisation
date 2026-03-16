package Service.Model.transferedData;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Entity
public class TransferedData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int anID;

    Float anShortX;
    Float anLongX;
    Float anGuideLegth;
}
