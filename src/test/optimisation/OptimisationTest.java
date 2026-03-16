package si.roltek.machines.optimisation;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import si.rettro.roltek.rezanjepalic.RezanjePalic;
import si.rettro.roltek.rezanjepalic.models.Palica;
import si.rettro.roltek.rezanjepalic.models.Razrez;
import si.rettro.roltek.rezanjepalic.models.Vodilo;
import si.roltek.machines.dto.ORDOrderMaterialPieceOperationsDTO;
import si.roltek.machines.dto.OrderMaterialPieceDTO;
import si.roltek.machines.dto.WHStoragePieceDataDTO;
import si.roltek.machines.dto.WHStoragePositionMaterialDTO;
import si.roltek.machines.model.calculatedData.BarData;
import si.roltek.machines.model.HoleData;
import si.roltek.machines.model.Machining.tORD_OrderMaterialPiece;
import si.roltek.machines.model.Machining.tORD_OrderMaterialPieceOperations;
import si.roltek.machines.model.Machining.tORD_OrderMaterialProfile;
import si.roltek.machines.model.OrderData.PieceData;
import si.roltek.machines.model.table.PRODMaterialOptimisation;
import si.roltek.machines.model.table.PROD_Material;
import si.roltek.machines.model.table.tWHStoragePositionOccupied;
import si.roltek.machines.repository.*;
import si.roltek.machines.service.servicedata.ORDOrderMaterialPieceOperationsService.ORDOrderMaterialPieceOperationsService;
import si.roltek.machines.service.servicedata.Positions.GetPositionService;
import si.roltek.machines.service.servicedata.ProdMaterialOptiisation.ProdMaterialOptimisationService;
import si.roltek.machines.service.servicedata.WarehouseService.GetWarehouseStock;
import si.roltek.machines.service.XMLPieces.Bar;
import si.roltek.machines.service.XMLPieces.MainPartsXML;
import si.roltek.machines.service.XMLPieces.PieceXML;
import si.roltek.machines.service.XMLPieces.Profile;
import si.roltek.machines.service.labels.CreateLabelOptimsationService;
import si.roltek.machines.service.labels.CreateRestPieceLabelService;
import si.roltek.machines.service.machinings.machiningsType.RoundHoleNormal;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
public class OptimisationTest {

    RezanjePalic rezanjePalic = new RezanjePalic();
    @Autowired
    GetWarehouseStock getWarehouseStock;
    @Autowired
    CreateLabelOptimsationService createLabelOptimsationService;
    @Autowired
    CreateRestPieceLabelService createRestPieceLabelService;
    @Autowired
    ORDOrderMaterialPieceOperationsRepository ordOrderMaterialPieceOperationsRepository;
    @Autowired
    ORDOrderMaterialPieceOperationsService ordOrderMaterialPieceOperationsService;
    @Autowired
    MainPartsXML mainPartsXML;
    @Autowired
    WhStoragePositionsOccupiedRespository whStoragePositionsOccupiedRespository;

    @Autowired
    PRODMaterialOptimisationRespository prodMaterialOptimisationRespository;
    @Autowired
    ProdMaterialOptimisationService prodMaterialOptimisationService;
    @Autowired
    ORDOrderMaterialPieceRepository ordOrderMaterialPieceRepository;
    @Autowired
    OrderMaterialProfileRespoitory orderMaterialProfileRespoitory;
    @Autowired
    PROD_MaterialRepository prod_materialRepository;
    @Autowired
    public MaterialTextRepository materialTextRepository;
    @Autowired
    public GetPositionService getPositionService;



   // tORD_OrderMaterialPiece tORDOrderMaterialPiece;


    PieceXML piece;
    PieceData pieceData;
    String acArtNr;
    String acDate;
    Long anMaterialID;
    int anIDOptimisationPiece;
    int anIDORDStockPiece;
    float anSmallestLength=0.0F;
    float anAbaoundenLength=0.0F;
    float anDefaultLenMaterial;
    String acTypeOfCalulation;

    private String adDateProduction;

    //public String getAcArtNr() {   return acArtNr; }

    public void setAcArtNr(String acArtNr) { this.acArtNr = acArtNr; }
    public String getAcDate() { return acDate;}
    public void setAcDate(String acDate) {this.acDate = acDate;}
    public Long getAnMaterialID() { return anMaterialID; }
    public void setAnMaterialID(Long anMaterialID) {  this.anMaterialID = anMaterialID;}



    List<OrderMaterialPieceDTO> allOrderpiecesPerDay;
    List<WHStoragePositionMaterialDTO> allPieces;
    ArrayList<Vodilo> Guides=new ArrayList<>();
    ArrayList<Palica> Stock=new ArrayList<>();
    Map<Integer, List<Razrez>> groupByPaliceResponse;

    @BeforeEach
    public void CreateMainClass(){
       // rezanjePalic=null;
      //  rezanjePalic = new RezanjePalic();
        anMaterialID= 80846L;
        adDateProduction= "2024-05-24";
    }
    private void SetValues() {
        rezanjePalic.setOdmikLevo(20.00);
        rezanjePalic.setOstanekMax((double) anSmallestLength);
        rezanjePalic.setOstanekMin((double) anAbaoundenLength);
        rezanjePalic.setUniverzalnaPalica((double) anDefaultLenMaterial);
        rezanjePalic.setSredinskiOdmik(5.0);
        rezanjePalic.setMaxPalicaBrezOmejitev(1000.0);
        rezanjePalic.setAdditionToDegree(5,1.0);
    }
    @Test
    public void runAndPrintOptimisationOneMaterial() throws IOException {

        anDefaultLenMaterial = 6000.00F;
        anSmallestLength = 1200.0F;
        anAbaoundenLength = 600.0F;
        adDateProduction= "2024-05-29";
        selectAllOrderTypesForOptimisation("VS153220001m",3);
        // selectAllOrderTypesForOptimisation("VS153220003M",3);
    }
    @Test
    public void runAndPrintOptimisation_D1() throws IOException {

        anDefaultLenMaterial=6000.00F;
        anSmallestLength=1200.0F;
        anAbaoundenLength=600.0F;
        adDateProduction= "2024-05-29";

        selectAllOrderTypesForOptimisation("VD15342",3);
        selectAllOrderTypesForOptimisation("VD26648",3);
        selectAllOrderTypesForOptimisation("VD38542",3);

    }
    @Test
    public void runAndPrintOptimisation_HERO() throws IOException {

        anDefaultLenMaterial=6000.00F;
        anSmallestLength=1200.0F;
        anAbaoundenLength=600.0F;
        adDateProduction= "2024-11-26";

        //žaluzije
        selectAllOrderTypesForOptimisation("HE20282",29);
        selectAllOrderTypesForOptimisation("HE20473",29);
        selectAllOrderTypesForOptimisation("HE34799",29);
        selectAllOrderTypesForOptimisation("HE20280",29);

        selectAllOrderTypesForOptimisation("HE348000",29);
        selectAllOrderTypesForOptimisation("HE20279",29);
        selectAllOrderTypesForOptimisation("HE20416",29);
        selectAllOrderTypesForOptimisation("HE20278",29);

    }

   // getWorkPiecesPerDay_anIDDateTYpe_ExcludeOrder
   @Test
   public void runAndPrintOptimisation_ExcludeOrder() throws IOException {

       anDefaultLenMaterial=6000.00F;
       anSmallestLength=1200.0F;
       anAbaoundenLength=600.0F;
       String acExcludeOrder="1504-25";
       adDateProduction= "2025-04-29";


       //D1
       selectAllOrderTypesForOptimisation_excludeOrders("VD15342",3,acExcludeOrder);
       selectAllOrderTypesForOptimisation_excludeOrders("VD26648",3,acExcludeOrder);
       selectAllOrderTypesForOptimisation_excludeOrders("VD38542",3,acExcludeOrder);
       //S1
       selectAllOrderTypesForOptimisation_excludeOrders("VS15322",3,acExcludeOrder);
       selectAllOrderTypesForOptimisation_excludeOrders("VS26628",3,acExcludeOrder);
       selectAllOrderTypesForOptimisation_excludeOrders("VS38522",3,acExcludeOrder);

       //nadokenske puro
       selectAllOrderTypesForOptimisation_excludeOrders("VP102816",3,acExcludeOrder);
       selectAllOrderTypesForOptimisation_excludeOrders("VK35651",3,acExcludeOrder);
       selectAllOrderTypesForOptimisation_excludeOrders("PU2VP83395",3,acExcludeOrder);
       selectAllOrderTypesForOptimisation_excludeOrders("PU2VP833134",3,acExcludeOrder);
       //   selectAllOrderTypesForOptimisation("PU2VP83458",3);
       selectAllOrderTypesForOptimisation_excludeOrders("PU2VP3458",3,acExcludeOrder);
       selectAllOrderTypesForOptimisation_excludeOrders("PU2VP1034",3,acExcludeOrder);
       selectAllOrderTypesForOptimisation_excludeOrders("PU2VP83381",3,acExcludeOrder);


       //nadokenske karo
       selectAllOrderTypesForOptimisation_excludeOrders("VK6805215",3,acExcludeOrder);
       selectAllOrderTypesForOptimisation_excludeOrders("VK15651",3,acExcludeOrder);
       selectAllOrderTypesForOptimisation_excludeOrders("VK680532",3,acExcludeOrder);
       selectAllOrderTypesForOptimisation_excludeOrders("VKRO15651",3,acExcludeOrder);
       selectAllOrderTypesForOptimisation_excludeOrders("VK35651",3,acExcludeOrder);

       //nadokenske ra2
       selectAllOrderTypesForOptimisation_excludeOrders("VR28035",3,acExcludeOrder);
       selectAllOrderTypesForOptimisation_excludeOrders("VRPA15635",3,acExcludeOrder);
       selectAllOrderTypesForOptimisation_excludeOrders("VRRO15635",3,acExcludeOrder);
       selectAllOrderTypesForOptimisation_excludeOrders("VR15635",3,acExcludeOrder);

       //olimp
       selectAllOrderTypesForOptimisation_excludeOrders("OL020001P",3,acExcludeOrder);
       selectAllOrderTypesForOptimisation_excludeOrders("OL020007",3,acExcludeOrder);
       selectAllOrderTypesForOptimisation_excludeOrders("OL020021P",3,acExcludeOrder);


       //žaluzije
       selectAllOrderTypesForOptimisation_excludeOrders("HE20282",29,acExcludeOrder);
       selectAllOrderTypesForOptimisation_excludeOrders("HE20473",29,acExcludeOrder);
       selectAllOrderTypesForOptimisation_excludeOrders("HE34799",29,acExcludeOrder);
       selectAllOrderTypesForOptimisation_excludeOrders("HE20280",29,acExcludeOrder);

       selectAllOrderTypesForOptimisation_excludeOrders("HE348000",29,acExcludeOrder);
       selectAllOrderTypesForOptimisation_excludeOrders("HE20279",29,acExcludeOrder);
       selectAllOrderTypesForOptimisation_excludeOrders("HE20416",29,acExcludeOrder);
       selectAllOrderTypesForOptimisation_excludeOrders("HE20278",29,acExcludeOrder);

   }
    @Test
    public void runAndPrintOptimisation() throws IOException {

        anDefaultLenMaterial=6000.00F;
        anSmallestLength=1200.0F;
        anAbaoundenLength=600.0F;
        adDateProduction= "2025-06-13";

      //optimizacija samo enega profila in točno določenega
      // selectAllOrderTypesForOptimisation("VD153420001m",3);

       //D1
       selectAllOrderTypesForOptimisation("VD15342",3);
       selectAllOrderTypesForOptimisation("VD26648",3);
        selectAllOrderTypesForOptimisation("VD38542",3);
       //S1
        selectAllOrderTypesForOptimisation("VS15322",3);
        selectAllOrderTypesForOptimisation("VS26628",3);
        selectAllOrderTypesForOptimisation("VS38522",3);
        selectAllOrderTypesForOptimisation("VS4452",3);




     //nadokenske puro
        selectAllOrderTypesForOptimisation("VP102816",3);
        selectAllOrderTypesForOptimisation("VK35651",3);
        selectAllOrderTypesForOptimisation("PU2VP83395",3);
        selectAllOrderTypesForOptimisation("PU2VP833134",3);
     //   selectAllOrderTypesForOptimisation("PU2VP83458",3);
        selectAllOrderTypesForOptimisation("PU2VP3458",3);
        selectAllOrderTypesForOptimisation("PU2VP1034",3);
        selectAllOrderTypesForOptimisation("PU2VP83381",3);


     //nadokenske karo
        selectAllOrderTypesForOptimisation("VK6805215",3);
        selectAllOrderTypesForOptimisation("VK15651",3);
        selectAllOrderTypesForOptimisation("VK680532",3);
        selectAllOrderTypesForOptimisation("VKRO15651",3);
         selectAllOrderTypesForOptimisation("VK35651",3);

        //nadokenske ra2
        selectAllOrderTypesForOptimisation("VR28035",3);
        selectAllOrderTypesForOptimisation("VRPA15635",3);
        selectAllOrderTypesForOptimisation("VRRO15635",3);
        selectAllOrderTypesForOptimisation("VR15635",3);

        //olimp
        selectAllOrderTypesForOptimisation("OL020001P",3);
        selectAllOrderTypesForOptimisation("OL020007",3);
        selectAllOrderTypesForOptimisation("OL020021P",3);

        //žaluzije
         selectAllOrderTypesForOptimisation("HE20282",29);
          selectAllOrderTypesForOptimisation("HE20473",29);
          selectAllOrderTypesForOptimisation("HE34799",29);
          selectAllOrderTypesForOptimisation("HE20280",29);

        selectAllOrderTypesForOptimisation("HE348000",29);
        selectAllOrderTypesForOptimisation("HE20279",29);
        selectAllOrderTypesForOptimisation("HE20416",29);
        selectAllOrderTypesForOptimisation("HE20278",29);

    }

    @Test
    public void runAndPrintOptimisationlistMaterial_preWindow() throws IOException {

        anDefaultLenMaterial = 6000.00F;
        anSmallestLength = 1200.0F;
        anAbaoundenLength = 600.0F;

        List<String> ListOfOrders=new ArrayList<>();
        ListOfOrders.add("3820-24");
       /* ListOfOrders.add("3904-24");
        ListOfOrders.add("SM-0684-24");
        ListOfOrders.add("4146-24");
        ListOfOrders.add("3883-24");*/

        //D1
        MultipleOrderForOptimsation("VD15342", ListOfOrders);
       /* MultipleOrderForOptimsation("VD26648", ListOfOrders);
        MultipleOrderForOptimsation("VD38542", ListOfOrders);
        //S1
        MultipleOrderForOptimsation("VS15322", ListOfOrders);
        MultipleOrderForOptimsation("VS26628", ListOfOrders);
        MultipleOrderForOptimsation("VS38522", ListOfOrders);*/
    }

    public void selectAllOrderTypesForOptimisation(String acArtNr, int anIDDateType) throws IOException {
        getPositionService.setAcDate(adDateProduction);
        getPositionService.setAcArtNr(acArtNr);
        getPositionService.setAnIDDateTYpe(anIDDateType);
        List<Long>  listMaterial=getPositionService.selectPositionsDataForDiferentMaterialsAccAdIDDateTYpe_Color();
        System.out.println("selectAllOrderTypesForOptimisation before for");

        for (Long anIDMaterialCurr : listMaterial) {
            anMaterialID=anIDMaterialCurr;
            System.out.println("---------------------------------------------------- ");
            System.out.println("selectAllOrderTypesForOptimisation get pieces by material START  "+anMaterialID);
            System.out.println("---------------------------------------------------- ");
            List<OrderMaterialPieceDTO> allOrderpiecesPerDay=ordOrderMaterialPieceRepository.getWorkPiecesPerDay_anIDDateTYpe(adDateProduction,Math.toIntExact(anMaterialID),anIDDateType);
            if(allOrderpiecesPerDay.size()>0){
            ReadAllDataCreateOptimisation(anIDDateType);
            System.out.println("-----------------------CreateOptimisedFile----------------------------- ");
            CreateOptimisedFile();}
            System.out.println("---------------------------------------------------- ");
            System.out.println("selectAllOrderTypesForOptimisation material END  "+anMaterialID);
            System.out.println("---------------------------------------------------- ");
        }

    }

    public void selectAllOrderTypesForOptimisation_excludeOrders(String acArtNr, int anIDDateType,String acExcludeOrders) throws IOException {
        getPositionService.setAcDate(adDateProduction);
        getPositionService.setAcArtNr(acArtNr);
        getPositionService.setAnIDDateTYpe(anIDDateType);
        List<Long>  listMaterial=getPositionService.selectPositionsDataForDiferentMaterialsAccAdIDDateTYpe_Color();
        System.out.println("selectAllOrderTypesForOptimisation before for");

        for (Long anIDMaterialCurr : listMaterial) {
            anMaterialID=anIDMaterialCurr;
            System.out.println("---------------------------------------------------- ");
            System.out.println("selectAllOrderTypesForOptimisation get pieces by material START  "+anMaterialID);
            System.out.println("anIDDateType: "+anIDDateType);
            System.out.println("acExcludeOrders:  "+acExcludeOrders);
            System.out.println("---------------------------------------------------- ");
            List<OrderMaterialPieceDTO> allOrderpiecesPerDay=ordOrderMaterialPieceRepository.getWorkPiecesPerDay_anIDDateTYpe_ExcludeOrder(adDateProduction,Math.toIntExact(anMaterialID),anIDDateType,acExcludeOrders);
            if(allOrderpiecesPerDay.size()>0){
                ReadAllDataCreateOptimisation(anIDDateType);
                System.out.println("-----------------------CreateOptimisedFile----------------------------- ");
                CreateOptimisedFile();}
            System.out.println("---------------------------------------------------- ");
            System.out.println("selectAllOrderTypesForOptimisation material END  "+anMaterialID);
            System.out.println("---------------------------------------------------- ");
        }

    }
    public void MultipleOrderForOptimsation(String acArtNr, List<String> ListOfOrders) throws IOException {


         String acOrderQuery="";
        getPositionService.setAcArtNr(acArtNr);
        //getPositionService.setAcOrder("");

        for (String acOrder:ListOfOrders) {
            if(acOrderQuery.equals("")){acOrderQuery=acOrderQuery+"'"+acOrder+"'";}
           else { acOrderQuery=acOrderQuery+",'"+acOrder+"'";}

        }

        getPositionService.setAcOrderList(acOrderQuery);
        List<Long> listMaterial=getPositionService.selectPositionsDataForDiferentMaterials_FromOrderList();

        System.out.println("Optimisation MultipleOrderForOptimsation listMaterial:"+listMaterial.size());

        for (Long anIDMaterialCurr : listMaterial) {
            anMaterialID = anIDMaterialCurr;
            System.out.println("---------------------------------------------------- ");
            System.out.println("selectAllOrderTypesForOptimisation material START  " + anMaterialID);
            System.out.println("---------------------------------------------------- ");
            List<OrderMaterialPieceDTO> allOrderpiecesPerOrderList = ordOrderMaterialPieceRepository.getWorkPiecesPerDay_anIDMaterialAcOrder(acOrderQuery, Math.toIntExact(anMaterialID));
            if (allOrderpiecesPerOrderList.size() > 0) {
                ReadAllDataCreateOptimisation(allOrderpiecesPerOrderList);
                System.out.println("-----------------------CreateOptimisedFile----------------------------- ");
                CreateOptimisedFile();
            }
            System.out.println("---------------------------------------------------- ");
            System.out.println("selectAllOrderTypesForOptimisation material END  " + anMaterialID);
            System.out.println("---------------------------------------------------- ");
        }
    }


    public void ReadAllDataCreateOptimisation(List<OrderMaterialPieceDTO> allOrderpiecesPerOrderList){
        Guides = new ArrayList<>();

        getWarehouseStock.setAnIDPRODMaterial(anMaterialID);
        System.out.println("---------------------------------------------------- ");
        System.out.println("ReadAllDataCreateOptimisation  adDateProduction:"+adDateProduction);
        System.out.println("ReadAllDataCreateOptimisation  anMaterialID:"+anMaterialID);
        System.out.println("---------------------------------------------------- ");

        SelectGuidesFromOrderList(allOrderpiecesPerOrderList);
        anAbaoundenLength = 300.0F;
        String datetime = makeOptimisation();
        acTypeOfCalulation="WHOLE";
        System.out.println("optmizacija končana");
        Stock = new ArrayList<>();
        if(testForRestPieces()) {
            acTypeOfCalulation="PIECES";
            anAbaoundenLength = 600.0F;
            System.out.println("Imamo ostanke");
            Stock = new ArrayList<>();
            SelectStockPieces();
            System.out.println("Imamo skladišče?");
            SelectStockPieces5000FromWareHouse();
            SelectStockPieces();
            datetime = makeOptimisation();
            System.out.println("optmizacija končana");
        }
        CleanOptimisationData();
        writeOptimisation(datetime);

    }

    private void SelectGuidesFromOrderList(List<OrderMaterialPieceDTO> allOrderpiecesPerOrderList) {
        allOrderpiecesPerDay.addAll(allOrderpiecesPerOrderList);
        for(OrderMaterialPieceDTO pieceorder:allOrderpiecesPerDay) {
            for (int numPieces=0;numPieces<pieceorder.getAnQty();numPieces++) {
                Guides.add(new Vodilo(Math.toIntExact(pieceorder.getAnID()), (double) pieceorder.getAnX(),(int) pieceorder.getAnAngle()));
                System.out.println(" Guides.add(new Vodilo("+Math.toIntExact(pieceorder.getAnID())+", "+ (double) pieceorder.getAnX() +"));");


            }
        }
    }
    public void ReadAllDataCreateOptimisation(int anIDDateTYpe){
         Guides = new ArrayList<>();

        getWarehouseStock.setAnIDPRODMaterial(anMaterialID);
        System.out.println("---------------------------------------------------- ");
        System.out.println("ReadAllDataCreateOptimisation  adDateProduction:"+adDateProduction);
        System.out.println("ReadAllDataCreateOptimisation  anMaterialID:"+anMaterialID);
        System.out.println("---------------------------------------------------- ");

       SelectGuidesFromOrders(anIDDateTYpe);
       anAbaoundenLength = 300.0F;
        String datetime = makeOptimisation();
        acTypeOfCalulation="WHOLE";
        System.out.println("optmizacija končana");
        Stock = new ArrayList<>();
        if(testForRestPieces()) {
            acTypeOfCalulation="PIECES";
            anAbaoundenLength = 600.0F;
            System.out.println("Imamo ostanke");
            Stock = new ArrayList<>();
            SelectStockPieces();
            writeOutStock();
            System.out.println("Imamo skladišče?");
            SelectStockPieces5000FromWareHouse();
             datetime = makeOptimisation();
            System.out.println("optmizacija končana");
        }
        CleanOptimisationData();
        writeOptimisation(datetime);

    }

    private void SelectGuidesFromOrders(int anIDDateTYpe) {
        allOrderpiecesPerDay= ordOrderMaterialPieceRepository.getWorkPiecesPerDay_anIDDateTYpe_noOneOrder(adDateProduction,Math.toIntExact(anMaterialID), anIDDateTYpe,"2458-24");
        for(OrderMaterialPieceDTO pieceorder:allOrderpiecesPerDay) {
            for (int numPieces=0;numPieces<pieceorder.getAnQty();numPieces++) {
                Guides.add(new Vodilo(Math.toIntExact(pieceorder.getAnID()), (double) pieceorder.getAnX(),(int) pieceorder.getAnAngle()));
                System.out.println(" Guides.add(new Vodilo("+Math.toIntExact(pieceorder.getAnID())+", "+ (double) pieceorder.getAnX() +"));");


            }
        }
    }
    private String makeOptimisation() {
        SetValues();
        System.out.println("-------------------------makeOptimisation------------------------");
        writeOutStock();
        groupByPaliceResponse =  rezanjePalic.rezanjePalicNaVodila(Guides,
                Stock).getRazrez().stream().collect(Collectors.groupingBy(Razrez::getPalica));
    return Instant.now().toString().replace("T"," ").substring(0,19);
    }

    private void writeOutStock(){
        System.out.println("-------------------------LIST OF STOCK PIECES------------------------");
        for (Palica stockpiece:Stock){
            System.out.println(stockpiece.getPalicaId()+" ->"+stockpiece.getLength());

        }
        System.out.println("------------------------------------------------");
    }
/*
    private void SelectNoStockPieces() {
        allPieces=new ArrayList<WHStoragePositionMaterialDTO>();
        Stock = new ArrayList<>();
    } */
    private void SelectStockPieces() {
        allPieces=getWarehouseStock.selectStockPieceForOptimisation();
        //Stock = new ArrayList<>();
        for(WHStoragePositionMaterialDTO piece:allPieces) {
           int anqty= piece.getAnQty();
            for (int i=0;i<anqty;i++) {
              //  System.out.println(piece.getAnID()+";"+piece.getAnQty()+";"+piece.getAnXSum());
               // Stock.add(new Palica(piece.getAnID()*10+i, Double.valueOf(piece.getAnXSum()), null));
                Stock.add(new Palica(piece.getAnID(), (double) piece.getAnXSum(), null));
                System.out.println(" Stock.add(new Palica(" + piece.getAnID() + ", " + (double) piece.getAnXSum() + ",null));");
            }
        }
    }

    private void SelectStockPieces5000FromWareHouse() {
        float lengthSubstitution =5000.0F;
        //int anLimitQty=20;
        int foundQTY;
        getWarehouseStock.setAnLegth(lengthSubstitution);
        foundQTY=getWarehouseStock.selectAlternativeLengthStockPieceFromWareHouseForOptimisation();
        System.out.println("SelectStockPiecesFromWareHouse 5000.0F foundQTY:"+foundQTY);
       // Stock = new ArrayList<>();
        for(int count=0; count<foundQTY;count++) {
            // for(WHStoragePositionMaterialDTO piece:allPieces) {
                //  System.out.println(piece.getAnID()+";"+piece.getAnQty()+";"+piece.getAnXSum());
                Stock.add(new Palica(count, (double) lengthSubstitution, null));
                //Stock.add(new Palica(piece.getAnID(), (double) piece.getAnXSum(), null));
                System.out.println(" SelectStockPiecesFromWareHouse Stock.add(new Palica(" + count+ ", " + (double) lengthSubstitution + ",null));");
            // }
        }
    }
    private boolean testForNoRestPieces() {


        for (Integer palicaId : groupByPaliceResponse.keySet()) {
            System.out.println("Palica Id: " + palicaId + ", pripadajoči razrezi: ");
            if (palicaId<0){System.out.println("-------------------Nova palica--------------------------");}
            for (Razrez razrez : groupByPaliceResponse.get(palicaId)) {

                System.out.println("date of production : "+adDateProduction);
                if (razrez.getDescription().equals("ostanek")){
                    return false;
                }
                System.out.println( "Tip odreza: " + razrez.getDescription() + ", vodilo: " + razrez.getVodilo() + ", palica: " + razrez.getPalica() + ", dolžina: " + razrez.getLen());
            }
        }
        return true;
    }
    private boolean testForRestPieces() {

       return !testForNoRestPieces( ) ;
    }

    private void writeOptimisation( String datetime) {
        for (Integer palicaId : groupByPaliceResponse.keySet()) {
            System.out.println("Palica Id: " + palicaId + ", pripadajoči razrezi: ");
            System.out.println("-------------------Nova palica  "+palicaId+"--------------------------");
            for (Razrez razrez : groupByPaliceResponse.get(palicaId)) {
              //  System.out.println("-------------------Razrez na palici  "+razrez.getDescription()+"--------------------------");
                System.out.println("date of production : "+adDateProduction);
                if (razrez.getDescription().equals("ostanek")){
                   // System.out.println("------------------- ostanek "+palicaId+"--------------------------");
                    System.out.println("ostanek dolžina : "+razrez.getLen());
                    SaveOptimisationData(new PRODMaterialOptimisation(palicaId
                            ,Math.toIntExact(anMaterialID)
                            ,adDateProduction
                            ,0
                            , Float.parseFloat(String.valueOf(razrez.getLen()))
                            ,"rest"
                            ,true
                            ,false
                            ,false
                            , datetime
                            , datetime
                            ,1
                            ,1));
                   // System.out.println("------------------- ostanek end--------------------------");
                }
                else  if (!razrez.getDescription().equals("odpadek")){
                   // System.out.println("------------------- odpadek "+palicaId+"--------------------------");
                    System.out.println("vodilo : "+razrez.getVodilo()+ ", dolžina: " + razrez.getLen());
                    SaveOptimisationData(new PRODMaterialOptimisation(palicaId
                            ,Math.toIntExact(anMaterialID)
                            ,adDateProduction
                            ,razrez.getVodilo()
                            , Float.parseFloat(String.valueOf(razrez.getLen()))
                            ,"material"
                            ,true
                            ,false
                            ,false
                            , datetime
                            , datetime
                            ,1
                            ,1));
                   // System.out.println("-------------------  odpadek end--------------------------");
                }


               // System.out.println("-------------------Razrez na palici  "+razrez.getDescription()+"--------------------------");
                System.out.println( "Tip odreza: " + razrez.getDescription() + ", vodilo: " + razrez.getVodilo() + ", palica: " + razrez.getPalica() + ", dolžina: " + razrez.getLen());
            }
        }
    }

    public void CreateOptimisedFile() throws IOException {

        String acXML=mainPartsXML.CreateHeader();
        setAcDate(adDateProduction);
        setAnMaterialID(anMaterialID);
        ordOrderMaterialPieceOperationsService.setAdDateProduction(getAcDate());
        ordOrderMaterialPieceOperationsService.setAnIDMateriale(Math.toIntExact(getAnMaterialID()));
       // List<ORDOrderMaterialPieceOperationsDTO> allOptimisedRecords=ordOrderMaterialPieceOperationsService.selectOptimisedPieces();
        //profile
        Optional<tORD_OrderMaterialProfile> profileData = orderMaterialProfileRespoitory.findFirstByAnIDPRODMaterialAndAdDateProduction(anMaterialID,adDateProduction);
        Profile profile = new Profile();
        tORD_OrderMaterialProfile firstRecord = profileData.orElse(null);
        if(firstRecord!=null) {
            profile.setProfileData(firstRecord);
            acXML += setUpProfileXML(profile);

            //bar start
            System.out.println("profile data: /n" + setUpProfileXML(profile));
            List<String> allDataStockPiecesID = ordOrderMaterialPieceOperationsService.selectDataStockPieces();
            // List<WHStoragePieceIDMaterialDTO> allDataStockPiecesID= ordOrderMaterialPieceOperationsService.selectDataStockPiecesAllData() ;
            for (String stockPieceIDnew : allDataStockPiecesID) {

                int AnIDStockPiece = Integer.parseInt(stockPieceIDnew);
                //if(AnIDStockPiece>0) AnIDStockPiece = Integer.valueOf(stockPieceIDnew)/10;
                // for (WHStoragePieceIDMaterialDTO  pieceAll:allDataStockPieces ) {
                System.out.println("CreateOptimisedFile stockPieceIDnew: " + stockPieceIDnew);
                System.out.println("CreateOptimisedFile AnIDStockPiece: " + AnIDStockPiece);
                System.out.println("CreateOptimisedFile AnIDStockPiece/10: " + AnIDStockPiece / 10);
                String acPalicatip;
                String acIDPalice;
                float anDolzinaPalice;
                String mestoPalice;

                if (AnIDStockPiece > 0) {
                    acPalicatip = "Ostanek";
                    acIDPalice = String.valueOf(AnIDStockPiece);

                    getWarehouseStock.setAnIDPiece(AnIDStockPiece);
                    WHStoragePieceDataDTO newPieceData = getWarehouseStock.selectDataForPiece();
                    if(newPieceData==null)
                    {
                        acPalicatip = "Nova palica";
                        acIDPalice = "XXXXX" + (100 + AnIDStockPiece);
                        anDolzinaPalice = anDefaultLenMaterial;
                        mestoPalice = "ni pozicije";

                    }
                    else{
                    anDolzinaPalice = newPieceData.getAnXSum();
                    mestoPalice = newPieceData.getAcPositionCode();
                    }
                } else {
                    acPalicatip = "Nova palica";
                    acIDPalice = "XXXXX" + (100 + AnIDStockPiece);
                    anDolzinaPalice = anDefaultLenMaterial;
                    mestoPalice = "ni pozicije";

                }

                System.out.println("------------------- create new bar " + acIDPalice + "-----------------------------------");
                acXML += setUpBar(acPalicatip, acIDPalice, anDolzinaPalice, mestoPalice);
                //bar end

                //piece iz naloga
                ordOrderMaterialPieceOperationsService.setAnIDStockPiece(AnIDStockPiece);
                List<ORDOrderMaterialPieceOperationsDTO> allOptimisedRecords = ordOrderMaterialPieceOperationsService.selectDataStockPiecesAndOptimisedGuides();
                System.out.println("CreateOptimisedFile orderpiece:");
                for (ORDOrderMaterialPieceOperationsDTO pieceMaterial : allOptimisedRecords) {
                    anIDOptimisationPiece = pieceMaterial.getAnID();
                    anIDORDStockPiece = pieceMaterial.getAnIDStockPiece();
                    if (pieceMaterial.getAcType().equals("material")) {

                        acXML += CreateMaterialPiece(pieceMaterial);
                    } else if (pieceMaterial.getAcType().equals("rest")) {

                        //ostanek
                        acXML += CreateRestPiece(pieceMaterial);
                    }

                    //operacije samo na materilnem kosu
                    List<tORD_OrderMaterialPieceOperations> listOfOperationsD = ordOrderMaterialPieceOperationsRepository.findByAnIDORDOrderMaterialPieceAndAcToolAndAcSideAndAcOperationIsNotNull(pieceMaterial.getAnIDORDOrderMaterialPiece(), "fx", "D");
                    System.out.println("pieceMaterial.getAnIDORDOrderMaterialPiece() :" + pieceMaterial.getAnIDORDOrderMaterialPiece());
                    acXML += MachinigsHeader();
                    for (tORD_OrderMaterialPieceOperations operationsD : listOfOperationsD) {

                        RoundHoleNormal hole = new RoundHoleNormal();
                        HoleData HD = new HoleData();
                        HD.setAnDiameter(operationsD.getAnDiameter());
                        HD.setAnPositionX(operationsD.getAnX());
                        HD.setAnPositionW(operationsD.getAnW());
                        HD.setAnPositionH(operationsD.getAnZ());
                        HD.setAnA(operationsD.getAnAngle());
                        HD.setAnB(operationsD.getAnB());
                        HD.setAnAngle(operationsD.getAnAngle());
                        HD.setAnDepthFrom(operationsD.getAnDepthFrom());
                        HD.setAnDepthTo(operationsD.getAnDepthTo());
                        HD.setDepthSteps(operationsD.getAnDepthSteps());
                        //   HD.setAcFunctionsForInput(operations.getf());
                        HD.setAcComment(operationsD.getAcDescription());
                        //   HD.setMacroType(operations.get());
                        // HD.setMHFactor(operations.get());


                        hole.setHoleData(HD);
                        acXML += "<!-- ID:" + operationsD.getAnIDORDOrderMaterialPiece().toString() + " desc: " + operationsD.getAcFunctionsForInput() + "-->";
                        acXML += hole.CreateAHole();
                    }


                    List<tORD_OrderMaterialPieceOperations> listOfOperationsL = ordOrderMaterialPieceOperationsRepository.findByAnIDORDOrderMaterialPieceAndAcToolAndAcSideAndAcOperationIsNotNull(pieceMaterial.getAnIDORDOrderMaterialPiece(), "fx", "L");
                    System.out.println("pieceMaterial.getAnIDORDOrderMaterialPiece() :" + pieceMaterial.getAnIDORDOrderMaterialPiece());
                    for (tORD_OrderMaterialPieceOperations operationsL : listOfOperationsL) {

                        RoundHoleNormal hole = new RoundHoleNormal();
                        HoleData HD = new HoleData();
                        HD.setAnDiameter(operationsL.getAnDiameter());
                        HD.setAnPositionX(operationsL.getAnX());
                        HD.setAnPositionW(operationsL.getAnW());
                        HD.setAnPositionH(operationsL.getAnZ());
                        HD.setAnA(operationsL.getAnAngle());
                        HD.setAnB(operationsL.getAnB());
                        HD.setAnAngle(operationsL.getAnAngle());
                        HD.setAnDepthFrom(operationsL.getAnDepthFrom());
                        HD.setAnDepthTo(operationsL.getAnDepthTo());
                        HD.setDepthSteps(operationsL.getAnDepthSteps());
                        //   HD.setAcFunctionsForInput(operations.getf());
                        HD.setAcComment(operationsL.getAcDescription());
                        //   HD.setMacroType(operations.get());
                        // HD.setMHFactor(operations.get());


                        hole.setHoleData(HD);
                        acXML += "<!-- ID:" + operationsL.getAnIDORDOrderMaterialPiece().toString() + " desc: " + operationsL.getAcFunctionsForInput() + "-->";
                        acXML += hole.CreateAHole();
                    }

                    List<tORD_OrderMaterialPieceOperations> listOfOperationsM = ordOrderMaterialPieceOperationsRepository.findByAnIDORDOrderMaterialPieceAndAcToolAndAcSideAndAcOperationIsNotNull(pieceMaterial.getAnIDORDOrderMaterialPiece(), "fx", "M");
                    System.out.println("pieceMaterial.getAnIDORDOrderMaterialPiece() :" + pieceMaterial.getAnIDORDOrderMaterialPiece());
                    for (tORD_OrderMaterialPieceOperations operations : listOfOperationsM) {

                        RoundHoleNormal hole = new RoundHoleNormal();
                        HoleData HD = new HoleData();
                        HD.setAnDiameter(operations.getAnDiameter());
                        HD.setAnPositionX(operations.getAnX());
                        HD.setAnPositionW(operations.getAnW());
                        HD.setAnPositionH(operations.getAnZ());
                        HD.setAnA(operations.getAnAngle());
                        HD.setAnB(operations.getAnB());
                        HD.setAnAngle(operations.getAnAngle());
                        HD.setAnDepthFrom(operations.getAnDepthFrom());
                        HD.setAnDepthTo(operations.getAnDepthTo());
                        HD.setDepthSteps(operations.getAnDepthSteps());
                        //   HD.setAcFunctionsForInput(operations.getf());
                        HD.setAcComment(operations.getAcDescription());
                        //   HD.setMacroType(operations.get());
                        // HD.setMHFactor(operations.get());


                        hole.setHoleData(HD);
                        acXML += "<!-- ID:" + operations.getAnIDORDOrderMaterialPiece().toString() + " desc:  " + operations.getAcFunctionsForInput() + "-->";
                        acXML += hole.CreateAHole();
                    }


                    acXML += machiningsFooter();
                    acXML += createPieceClosingTag();

                    //}
                }
                acXML += "</Bar>";
                // System.out.println("piece.getAnID(): "+piece.getAnID()+" piece.getAnIDStockPiece():"+ piece.getAnIDStockPiece()+" piece.getAnIDORDOrderMaterialPiece():"+piece.getAnIDORDOrderMaterialPiece()+" piece.getAnLength():" +piece.getAnLength()+" piece.getAcType():"+piece.getAcType());


            }

            acXML += "</Profile>";
            acXML += mainPartsXML.CreateEnd();
            acXML = acXML.replace("null", "");
            // System.out.println(acXML);
            CreateFile(anMaterialID, acXML);
        }
    }

    private String CreateMaterialPiece( ORDOrderMaterialPieceOperationsDTO pieceMaterial) {
        System.out.println("CreateOptimisedFile material pieceMaterial.getAnIDORDOrderMaterialPiece() :" + pieceMaterial.getAnIDORDOrderMaterialPiece());
        Optional<tORD_OrderMaterialPiece> OMP = ordOrderMaterialPieceRepository.findByAnID((long) pieceMaterial.getAnIDORDOrderMaterialPiece());
        tORD_OrderMaterialPiece firstRecordOMP = OMP.orElse(null);
        createAndCollectPieceData(firstRecordOMP);
        System.out.println("CreateOptimisedFile  material createPieceDataHeader() :" + createPieceDataHeader());
        return createPieceDataHeader();
    }

    private String CreateRestPiece(ORDOrderMaterialPieceOperationsDTO pieceMaterial) {
        Long anIDrestPiece = saveRestPiece(15879L
                , (long) pieceMaterial.getAnIDMaterial()
                , pieceMaterial.getAnLength());
        System.out.println("CreateOptimisedFile  rest pieceMaterial.getAnIDORDOrderMaterialPiece() :" + pieceMaterial.getAnIDORDOrderMaterialPiece());
        PROD_Material mat = prod_materialRepository.materialByID(pieceMaterial.getAnIDMaterial());
        createAndCollectRestPieceData(pieceMaterial.getAnLength(), Math.toIntExact(anIDrestPiece), anIDrestPiece,mat.getName(), mat.getArtNr());
        System.out.println("CreateOptimisedFile  rest createPieceDataHeader() :" + createPieceDataHeader());

        return createPieceDataHeader();
    }

    private void createAndCollectRestPieceData(float anLength,int anIDStockPiece,long anStoragPositionOccupied, String acMaterialName,String acArtNr) {

        pieceData = new PieceData(
                "Ostanek ",
                String.valueOf(anIDStockPiece),
                anLength, 1,"" ,90F);
        piece = new PieceXML();
        PrepareDataForRestPieceLabels(anLength,anIDStockPiece,anStoragPositionOccupied,acMaterialName,acArtNr);
        createRestPieceInfoBoxData(anLength,anIDStockPiece,createRestPieceLabelService.PrintDataJustLabel());

        pieceData.setAnQty(1);
    }

    private void createAndCollectPieceData(tORD_OrderMaterialPiece OMP) {
        //  CalculateBoxSize();

        pieceData = new PieceData(
                OMP.getAcOrder()+ " " + OMP.getAnPosNr() + " "+OMP.getAcSide() ,
                OMP.getAnIDORDPosition().toString(),
                OMP.getAnLengthLong(), 1,OMP.getAcSide() ,OMP.getAnAngle());
        piece = new PieceXML();
        createPieceInfoBoxData(OMP);
        pieceData.setAbPartlistGuideCutNeeded(OMP.isAbAngleCut());
        pieceData.setAnQty(OMP.getAnQuantity());
        pieceData.setAcSideOFGuide(OMP.getAcSide() );
        if(OMP.getAcGuideType()==null)
            pieceData.setAcGuideType("");
        else pieceData.setAcGuideType(OMP.getAcGuideType());
        pieceData.setID(OMP.getAnID() );
    }

    private void createPieceInfoBoxData(tORD_OrderMaterialPiece  OMP) {
        pieceData.setAcProfileInfo1("Material :"+OMP.getAcBaseMaterial()+" Smer :"+OMP.getAcDrillingDirection()+"  Short : "+OMP.getAnLengthShort().toString()+"  Long : "+OMP.getAnLengthLong().toString());
        pieceData.setAcProfileInfo2("Order : "+OMP.getAcOrder()+" Pozicija : "+ OMP.getAnPosNr() + " "+OMP.getAcSide()) ;
        pieceData.setAcProfileInfo3(" Direction :"+OMP.getAcDrillingDirection()+"  Angle : "+OMP.getAnAngle().toString());//number of products in order
        pieceData.setAcOrder(OMP.getAcOrder());
        String acBarCodeLabel=anIDOptimisationPiece+"."+anIDORDStockPiece+"."+anMaterialID;
        String acLabelOptimisation = correctedLabel(OMP.getAcLabelOptimisation(), acBarCodeLabel);
        if(OMP.getAcLabelOptimisation()==null)
        {
            pieceData.setAcProfileInfo4(OMP.getAcLabel());
        }
        else {
            pieceData.setAcProfileInfo4(acLabelOptimisation);
        }
    }

    private static String correctedLabel(String acLabelOptimisation , String acBarCodeLabel) {
        String currentDateTime = getCurrentDateString();
        if(acLabelOptimisation!=null ) {
            if(!acLabelOptimisation.equals("")){
                if (!acBarCodeLabel.equals(""))
                    acLabelOptimisation = acLabelOptimisation.replace("#BARCODE", acBarCodeLabel);
                if (!acBarCodeLabel.equals(""))
                    acLabelOptimisation = acLabelOptimisation.replace("#DATE", currentDateTime);
                }
            }
        return acLabelOptimisation;
    }

    private static String getCurrentDateString() {
        Date currentDate = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd");
        return dateFormat. format(currentDate);
    }
/*
    private void createAndCollectoptimisationPieceData(float anLength
            ,int anIDStockPiece
            ,long anStoragPositionOccupied
            , String acMaterialName
            ,String acArtNr
            , int anIDOptimisation
            , int anIDPosition
            , int anIDOrderMaterialPiece
    ) {

        pieceData = new PieceData(
                "Ostanek ",
                String.valueOf(anIDStockPiece),
                anLength, 1,"" ,90F);
        piece = new PieceXML();
        PrepareDataForOptimisedPieceLabels(anLength
                ,anIDStockPiece
                ,anStoragPositionOccupied
                ,acMaterialName
                ,acArtNr
                , anIDOptimisation
                , anIDPosition
                , anIDOrderMaterialPiece
        );
        createRestPieceInfoBoxData(anLength,anIDStockPiece,createLabelOptimsationService.PrintDataJustLabel());

        pieceData.setAnQty(1);
    }

 */
    private void createRestPieceInfoBoxData(float anLength,int anIDStockPiece, String acLabel) {
        pieceData.setAcProfileInfo1("Material : OSTANEK ");
        pieceData.setAcProfileInfo2("Kos : 1 Dolzina:"+ anLength) ;
        pieceData.setAcProfileInfo3("ID številka kosa :"+ anIDStockPiece);
        pieceData.setAcProfileInfo4(correctedLabel(acLabel,""));


    }
    private static String machiningsFooter() {
        return "</Machinings>";
    }

    private static String MachinigsHeader() {
        return "<Machinings>";
    }

    public void CreateFile(Long anMaterialID, String returnXML) throws IOException {

        BufferedWriter writer = getBufferedWriter(anMaterialID);
        writer.write(returnXML);
        writer.close();
    }

    public BufferedWriter getBufferedWriter( Long anMaterialID) throws IOException {
        System.out.println( " CalculateProDayMaterialName getBufferedWriter anMaterialID:"+anMaterialID);
        String acColor= sanitizeFilename(materialTextRepository.getMaterial_Color(anMaterialID));
        System.out.println( " CalculateProDayMaterialName getBufferedWriter acColor:"+acColor );
        String acArtNrLoc=sanitizeFilename(materialTextRepository.getMaterial_ArtNR(anMaterialID));
        System.out.println( " CalculateProDayMaterialName getBufferedWriter acArtNrLoc:"+acArtNrLoc );
        String acDate=getAcDate();
        String acFileName="Optimisation_";
        acFileName=acFileName+acTypeOfCalulation+"_";
        if(!acArtNrLoc.equals("")) acFileName+="Art_"+acArtNrLoc;
        if(!acColor.equals("")) acFileName+="_Color_"+acColor.replace(" ","");
        if(!acDate.equals(""))acFileName+="_date_"+acDate;
        acFileName+=".xml";

        return new BufferedWriter(new FileWriter("C:\\LogExport\\" + acFileName));
    }
    //public static final String REGEX_PATTERN = "^[A-Za-z0-9.]{1,255}$";
    public String sanitizeFilename(String inputName) {
        System.out.println("sanitizeFilename start inputName:"+inputName);
        String newName=inputName.replaceAll("[^a-zA-Z0-9.-]", "_");
        System.out.println("sanitizeFilename end inputName:"+newName);
        return newName.replaceAll("_", "");
    }
    private static String createPieceClosingTag() {
        return "</Piece>";
    }
    private String createPieceDataHeader() {
        piece.setPieceData(pieceData);
        return piece.XML()+piece.Infofields()+piece.Angle();

    }


    private long saveRestPiece(Long anIDWHPositions, Long anIDPRODMaterial, float anXSum){
         int anQty=1;
        tWHStoragePositionOccupied WHSPO=new tWHStoragePositionOccupied();
        WHSPO.setAnIDWHPositions(anIDWHPositions);
        WHSPO.setAnIDPRODMaterial(anIDPRODMaterial);
        WHSPO.setAnQty(anQty);
        WHSPO.setAnXSum(anXSum);
        System.out.println(WHSPO.InserttoString());
        //WHSPO.getAnIDInv(0L);
        whStoragePositionsOccupiedRespository.save(WHSPO);
        return WHSPO.getAnID();
    }
    private void PrepareDataForRestPieceLabels(float anLength,long anIDStockPiece, long anStoragePositionOccupied,String acMaterialName, String acArtNr) {
        createRestPieceLabelService.setAnPieces(1L);
        createRestPieceLabelService.setAnID(anIDStockPiece);
        createRestPieceLabelService.setAcMaterialName(acMaterialName);
        createRestPieceLabelService.setAcArtNr(acArtNr);
        createRestPieceLabelService.setAcOrderName("");
        createRestPieceLabelService.setAnX(anLength);
        createRestPieceLabelService.setAnStoragePositionOccupied(anStoragePositionOccupied);
    }

  /*  private void PrepareDataForOptimisedPieceLabels(float anLength
            ,long anIDStockPiece
            , long anStoragePositionOccupied
            ,String acMaterialName
            , String acArtNr
            , int anIDOptimisation
            , int anIDPosition
            , int anIDOrderMaterialPiece) {
        createLabelOptimsationService.setAnPieces(1L);
        createLabelOptimsationService.setAnID(anIDStockPiece);
        createLabelOptimsationService.setAcMaterialName(acMaterialName);
        createLabelOptimsationService.setAcArtNr(acArtNr);
        createLabelOptimsationService.setAcOrderName("");
        createLabelOptimsationService.setAnX(anLength);
        createLabelOptimsationService.setAnIDOptimisation(anIDOptimisation);
        createLabelOptimsationService.setAnIDPosition(anIDPosition);
        createLabelOptimsationService.setAnIDOrderMaterialPiece(anIDOrderMaterialPiece);
        createLabelOptimsationService.setAnStoragePositionOccupied(anStoragePositionOccupied);
    }
*/





    public String setUpProfileXML(Profile profile ) {
        String pieceXML = profile.XML();
        pieceXML += profile.Color();
        pieceXML += profile.Infofields();
        return pieceXML;
    }
    public static String setUpBar(String acPalicatip,String acIDPalice,float anDolzinaPalice, String mestoPalice) {
        String pieceXML="";
        BarData BarData = new BarData(acPalicatip, acIDPalice, anDolzinaPalice);
        Bar bar = new Bar();
        BarData.setAcProfileInfo1(acPalicatip);
        //BarData.setAcProfileInfo2(listMaterialRec.getMaterialArtNr());
        BarData.setAcProfileInfo3("mesto palice:"+mestoPalice);//where to find on transport unit
        BarData.setAcProfileInfo4("Put ot transport unit 2");//put on transport unit
        bar.setBarData(BarData);
       //pieceXML += "<!--";
        pieceXML += bar.XML();
        pieceXML += bar.Angle();
        pieceXML += bar.Infofields();
       // pieceXML += "-->";
        return pieceXML;
    }


    private void SaveOptimisationData(PRODMaterialOptimisation pmo) {
         pmo.InsertDatatoString();
        prodMaterialOptimisationRespository.save(pmo);
    }
    private void CleanOptimisationData() {
        prodMaterialOptimisationService.setAnIDMaterial(anMaterialID);
        prodMaterialOptimisationService.setAdDateProduction(adDateProduction);
        prodMaterialOptimisationService.DeleteOptimisationDataForDayForMaterial();
    }
}
