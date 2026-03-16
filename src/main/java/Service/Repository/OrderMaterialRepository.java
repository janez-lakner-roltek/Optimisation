package Service.Repository;

import Service.Model.Tables.OrderMaterial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface OrderMaterialRepository extends JpaRepository<OrderMaterial, Long>, JpaSpecificationExecutor<OrderMaterial> {
/*
    String ODPVAL="17,50,51,52,53";
    String JUMVAL="7681,7676,7668,7691,6415";


    @Query(value = "select distinct ord.anID as orderID, mat.anID as materialID, mat.acName as materialName from tORD_OrderMaterial as omat\n" +
            "inner join tORD_Order as ord on omat.anIDOrder = ord.anID\n" +
            "inner join tPROD_Material as mat on mat.anID = omat.anIDMaterial\n" +
            "where ord.acName= ?1  AND mat.anIDProvisionGroup IN ("+ODPVAL+")", nativeQuery = true)
     List<OrderMaterial3DTO> getMaterialOnOrder(String acOrderNAme);

    @Query(value = "SELECT anID,acPartlistVar,anIDPLNPartlistVar,anIDORDOrder,anIDORDPosition,acValue,acDescription FROM dbo.tORD_PositionPLJumVal\n" +
            "where anIDORDOrder= ?1  AND anIDORDPosition=?2 AND anIDPLNPartlistVar=?3", nativeQuery = true)
    List<OrderJumValDTO> getJumVal(int anIDORDOrder, int anIDORDPosition, int anIDPLNPartlistVar);

    @Query(value = "SELECT anID as ID,acPartlistVar as PartlistVar,anIDPLNPartlistVar as IDPLNPartlistVar,anIDORDOrder as IDORDOrder,anIDORDPosition as IDORDPosition,acValue as Value,acDescription as Description" +
            " FROM dbo.tORD_PositionPLJumVal \n" +
            " where anIDORDOrder= ?1  AND anIDORDPosition=?2 " +
            " AND anIDPLNPartlistVar IN  ("+JUMVAL+")", nativeQuery = true)
    List<OrderJumValDTO> getAllJumVal(Integer anIDORDOrder, Integer anIDORDPosition );
    @Query(value = "SELECT anID as ID,acPartlistVar as PartlistVar,anIDPLNPartlistVar as IDPLNPartlistVar,anIDORDOrder as IDORDOrder,anIDORDPosition as IDORDPosition,acValue as Value,acDescription as Description" +
            " FROM dbo.tORD_PositionPLJumVal \n" +
            " where  anIDORDPosition=?1 " +
            " AND anIDPLNPartlistVar IN  ("+JUMVAL+")", nativeQuery = true)
    List<OrderJumValDTO> getAllpositionJumVal(long anIDORDPosition );

    @Query(value = " select distinct ord.anID as orderID,pos.anID AS posID\n" +
            " FROM tORD_OrderMaterial as omat \n" +
            " inner join tORD_Order as ord on omat.anIDOrder = ord.anID \n" +
            " INNER JOIN tORD_position AS POS ON POS.anID = omat.anIDPosition\n" +
            " inner join tPROD_Material as mat on mat.anID = omat.anIDMaterial \n" +
            " where ord.acName= ?1 \n" +
            "  AND mat.anIDProvisionGroup IN ("+ODPVAL+")", nativeQuery = true)
    List<orderPositionsDTO> getPositionsFromOrder (String acOrderNAme);

    @Query(value = "select  " +
            " ord.anID as orderID," +
            " pos.anID as posID," +
            " mat.anID as materialID," +
            " mat.acName as materialName ," +
            " pos.anPosNr as PosNr, " +
            " CAST(omat.anPosQuantitySum AS INT)  AS Pieces, " +
            " omat.anPosXSum as X," +
            " mat.acName as MaterialName" +
            " from tORD_OrderMaterial as omat\n" +
            "inner join tORD_Order as ord on omat.anIDOrder = ord.anID\n" +
            " INNER JOIN tORD_position AS POS ON POS.anID = omat.anIDPosition\n" +
            "inner join tPROD_Material as mat on mat.anID = omat.anIDMaterial\n" +
            "where POS.anID= ?1  AND mat.anIDProvisionGroup IN ("+ODPVAL+")", nativeQuery = true)
    List<PositionMaterialDTO> getMaterialOnPosition(long anIDORDPosition);
    @Query(value = "select distinct  mat.anID as materialID," +
            " pos.anID as PositionID, " +
            " omat.anID as orderMaterialID, " +
            " CAST(omat.anPosQuantitySum AS INT)  AS Pieces, " +
            " omat.anPosXSum as X," +
            " mat.acName as materialName " +
            "from tORD_OrderMaterial as omat\n" +
            "join tORD_Order as ord on omat.anIDOrder = ord.anID\n" +
            "JOIN dbo.tORD_Position AS pos ON pos.anID = omat.anIDPosition\n" +
            "join tPROD_Material as mat on mat.anID = omat.anIDMaterial\n" +
            "where ord.acName= ?1  AND mat.anIDProvisionGroup IN ("+ODPVAL+")" +
            "order by  mat.anID,omat.anPosXSum desc", nativeQuery = true)
    List<OrderMaterialListDTO> getOrderMaterialList(String acOrderNAme);
    @Query(value = "select distinct  mat.anID as materialID," +
            " pos.anID as PositionID, " +
            " omat.anID as orderMaterialID, " +
            " CAST(omat.anPosQuantitySum AS INT)  AS Pieces, " +
            " omat.anPosXSum as X," +
            " mat.acName as materialName " +
            "from tORD_OrderMaterial as omat\n" +
            "join tORD_Order as ord on omat.anIDOrder = ord.anID\n" +
            "JOIN dbo.tORD_Position AS pos ON pos.anID = omat.anIDPosition\n" +
            "join tPROD_Material as mat on mat.anID = omat.anIDMaterial\n" +
            "where ord.anID= ?1  AND mat.anIDProvisionGroup IN (?2)" +
            "order by  mat.anID,omat.anPosXSum desc", nativeQuery = true)
    List<OrderMaterialListDTO> getOrderMaterialListFromValList(String acOrderNAme,String odpVAL );
*/}
