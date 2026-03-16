package Service.Repository;

import Service.Model.Tables.Position;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface PositionRepository extends JpaRepository<Position,Long>, JpaSpecificationExecutor<Position> {


    float getCoverGUideCorrectLegth(Long anIDOrder, long anIDPosition, String acIdentLike);
}
