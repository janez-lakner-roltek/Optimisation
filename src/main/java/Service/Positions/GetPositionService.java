package Service.Positions;

import Service.Model.transferedData.UserSettingsData;
import Service.Repository.OrderMaterialRepository;
import Service.Repository.PositionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;



@Service
public class GetPositionService {
    @Autowired
    PositionRepository positionRepository;
   // @Autowired
  //  private OrderMaterialRepository OMR;

    //private List<PositionData> positionDataList;
    private List<String> orderLIst;

    private UserSettingsData userSettingsData;

    String acOdpVAr;
    Long anIDOrder;
    String acDate;
    String acArtNr;
    String acOrder;
    String acPosition;
    Long anIDMaterial;
    String acRemoveOrdersFromPlan;
    String acSQL;
    String acMaterialName;
    String acColor;
    String acCombinedType;
    String acOrderList;
    String acAddedGuide;
    String acSystem;
    String acProductID;
    String acListOfPositions;
    String acListOfExcludedOrders;
    String acListOfExcludedPositions;
    int StucCutOut=0;
    long anIDPosition;
    int anKotOdrezActive;
    int anIDDateType;
    float ankotOdreza;
    float anX;

    List<String> listOfPistions;


    public List<String> getListOfPositions() { return listOfPistions; }
    public void setListOfPositions(List<String> listOfPistions) {  this.listOfPistions = listOfPistions; }
    public String getlistOfPositions() { return acListOfPositions; }
    public void setlistOfPositions(String acListOfPositions) {  this.acListOfPositions = acListOfPositions; }
    public void setAnIDDateTYpe(int anIDDateTypeLoc) { anIDDateType=anIDDateTypeLoc; }
    public int getAnIDDateTYpe() { return anIDDateType ; }
    public String getAcColor() { return acColor; }
    public void setAcColor(String acColor) {  this.acColor = acColor; }
    public int getStucCutOut() {    return StucCutOut; }
    public void setStucCutOut(int stucCutOutNew) {  StucCutOut = stucCutOutNew;}
    public long getAnIDPosition() { return anIDPosition; }
    public void setAnIDPosition(long anIDPositionLoc) { this.anIDPosition = anIDPositionLoc; }
    public String getAcOrderList() {  return acOrderList;}
    public void setAcOrderList(String acOrderList) { this.acOrderList = acOrderList; }
    public String getAcCombinedType() { return acCombinedType; }
    public void setAcCombinedType(String acCombinedType) { this.acCombinedType = acCombinedType; }
    public String getAcProductID() {  return acProductID; }
    public void setAcProductID(String acProductID) { this.acProductID = acProductID; }
    public void setOrderLIst(List<String> orderLIst) {   this.orderLIst = orderLIst; }
    public String getArtName() { return  acMaterialName; }
    public void setArtName(String acMaterialNameLoc) { acMaterialName=acMaterialNameLoc;}
    public String getAcAddedGuide() { return acAddedGuide; }
    public void setAcAddedGuide(String acAddedGuide) {  this.acAddedGuide = acAddedGuide; }
    public String getAcSystem() { return acSystem;  }
    public void setAcSystem(String acSystem) {  this.acSystem = acSystem;  }
    public float getAnkotOdreza() {  return ankotOdreza;}
    public void setAnkotOdreza(float ankotOdreza) { this.ankotOdreza = ankotOdreza;  }
    public float getAnX() { return anX; }
    public void setAnX(float anX) { this.anX = anX; }
    public int getAnKotOdrezActive() { return anKotOdrezActive; }
    public void setAnKotOdrezActive(int anKotOdrezActive) { this.anKotOdrezActive = anKotOdrezActive; }
    public String getAcSQL() {  return acSQL; }
    //public void setAcSQL(String acSQLLoc) { acSQL = acSQLLoc; }
    public String getAcRemoveOrdersFromPlan() {return this.acRemoveOrdersFromPlan;}
    public void setAcRemoveOrdersFromPlan(String acRemoveOrdersFromPlan) {this.acRemoveOrdersFromPlan=acRemoveOrdersFromPlan;}
    public String getAcPosition() { return acPosition;    }
    public void setAcPosition(String acPosition) {  this.acPosition = acPosition;    }
    public String getAcOrder() { return acOrder;    }
    public void setAcOrder(String acOrder) {  this.acOrder = acOrder;    }
    public String getAcDate() {  return acDate; }
    public void setAcDate(String acDateNew) { acDate = acDateNew; }
    public String getAcArtNr() { return acArtNr; }
    public void setAcArtNr(String acArtNr) {this.acArtNr = acArtNr; }
    public String getAcListOfExcludedPositions() { return acListOfExcludedPositions; }

    public void setAcListOfExcludedPositions(String acListOfExcludedPositionsLocal) {   acListOfExcludedPositions = acListOfExcludedPositionsLocal;}

    public String getlistOfExcludedOrders() { return acListOfExcludedOrders; }
    public void  setlistOfExcludedOrders(String acListOfExcludedOrders) {this.acListOfExcludedOrders = acListOfExcludedOrders; }
    public Long getAnIDOrder() { return anIDOrder;  }
    public void setAnIDOrder(Long anIDOrder) { this.anIDOrder = anIDOrder;}
    public String getAcOdpVAr() { return acOdpVAr; }
    public void setAcOdpVAr(String acOdpVAr) {   this.acOdpVAr = acOdpVAr; }
    public Long getAnIDMaterial() { return anIDMaterial;  }
    public void setAnIDMaterial(Long anIDMaterial) { this.anIDMaterial = anIDMaterial; }

    public void setUserSettingsData(UserSettingsData userSettingsDataLoc) {
        userSettingsData=userSettingsDataLoc;
    }
/*
    public List<OrderMaterialListDTO> selectMaterialFromOrder() {

        List<OrderMaterialListDTO> orderMaterialList = OMR.getOrderMaterialListFromValList(getAnIDOrder().toString(),"'_odp_vo','_odp_vo2'");
        //find uniq
        List<Long> uniqueMaterialID = orderMaterialList.stream()
                .map(OrderMaterialListDTO::getMaterialID)
                .distinct()
                .collect(Collectors.toList());
       return orderMaterialList;
    }

    public List<OrderMaterialListDTO> selectPOsitionsForMaterialFromOrder() {

        List<OrderMaterialListDTO> orderMaterialList = positionRepository.getPosForMaterials( getAnIDOrder(), getAcOdpVAr());
        return orderMaterialList;
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides() {
       System.out.println(getAnIDOrder());
        System.out.println(getAcOdpVAr());
        System.out.println(getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides( getAnIDOrder(), getAcOdpVAr(),getAnIDMaterial());
        return orderMaterialList;
    }
    public  Float selectMinimalHeigthForProductID() {
      //  long anIDMaterial=getAnIDMaterial();
        long anIDMaterial=getAnIDMaterial();
        System.out.println("selectMinimalHeigthForProductID ");
        System.out.println("Product IO : "+getAcProductID());
        System.out.println("Material IO : "+getAnIDMaterial());
        System.out.println("-------------------------------------------");
        return positionRepository.getProductID(getAcProductID(),getAnIDMaterial() );
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides_venetians_ProDay() {
        long anIDMaterial=getAnIDMaterial();
        System.out.println("selectPositionsDataForGuides_venetians_ProDay");
        Date adDate=Date.valueOf(getAcDate());
        System.out.println(getAnIDOrder());
        System.out.println(getAcOdpVAr());
        System.out.println(getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_venetians_ProDay( adDate, anIDMaterial);
        return orderMaterialList;
    }

    public List<OrderMaterialGuideData> selectPositionsDataForGuides_venetians_ProDayProColor() {
        long anIDMaterial=getAnIDMaterial();
        System.out.println("selectPositionsDataForGuides_venetians_ProDay");
        Date adDate=Date.valueOf(getAcDate());
        System.out.println("getAnIDOrder():"+getAnIDOrder());
        System.out.println("getAcOdpVAr():"+getAcOdpVAr());
        System.out.println("getAcColor():"+getAcColor());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_venetians_ProDay_ProColor( adDate, anIDMaterial,getAcColor());
        return orderMaterialList;
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides_proIdents_excludedOrders() {
        long anIDMaterial=getAnIDMaterial();
        System.out.println("selectPositionsDataForGuides_proIdents");
        Date adDate=Date.valueOf(getAcDate());
        System.out.println(getAnIDOrder());
        System.out.println(getAcOdpVAr());
        System.out.println(getAnIDMaterial());
        System.out.println(acListOfExcludedOrders);
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_proIdent_ProDay_excludedOrders( adDate, anIDMaterial,acListOfExcludedOrders);
        return orderMaterialList;
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides_venetians_ProDay_excludedOrders() {
        long anIDMaterial=getAnIDMaterial();
        System.out.println("selectPositionsDataForGuides_venetians_ProDay");
        Date adDate=Date.valueOf(getAcDate());
        System.out.println(getAnIDOrder());
        System.out.println(getAcOdpVAr());
        System.out.println(getAnIDMaterial());
        System.out.println(acListOfExcludedOrders);
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_venetians_ProDay_excludedOrders( adDate, anIDMaterial,acListOfExcludedOrders);
        return orderMaterialList;
    }

    public List<OrderMaterialGuideData> selectPositionsDataForGuides_venetians_ProDay_excludedPositions() {
        long anIDMaterial=getAnIDMaterial();
        System.out.println("selectPositionsDataForGuides_venetians_ProDay");
        Date adDate=Date.valueOf("getAcDate(): "+getAcDate());
        System.out.println("getAnIDOrder(): "+getAnIDOrder());
        System.out.println("getAcOdpVAr(): "+getAcOdpVAr());
        System.out.println("getAnIDMaterial(): "+getAnIDMaterial());
        System.out.println("acListOfExcludedPositions: "+acListOfExcludedPositions);
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_venetians_ProDay_excludedPOoitions( adDate, anIDMaterial,acListOfExcludedOrders);
        return orderMaterialList;
    }

    public List<OrderMaterialGuideData> selectPositionsDataForGuides_Olimp_ProDay() {
        long anIDMaterial=getAnIDMaterial();
        System.out.println("selectPositionsDataForGuides_venetians_ProDay");
        Date adDate=Date.valueOf(getAcDate());
        System.out.println(getAnIDOrder());
        System.out.println(getAcOdpVAr());
        System.out.println(getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_Olimp_ProDay( adDate, anIDMaterial);
        return orderMaterialList;
    }

    public List<OrderMaterialGuideData> selectPositionsDataForGuides_venetians_ProDayColor() {
        long anIDMaterial=getAnIDMaterial();
        System.out.println("selectPositionsDataForGuides_venetians_ProDay");
        Date adDate=Date.valueOf(getAcDate());
        System.out.println(getAnIDOrder());
        System.out.println(getAcOdpVAr());
        System.out.println(getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_Venetians_ProDayColor( adDate, anIDMaterial,acColor);
        return orderMaterialList;
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides_Venetians_ProOrder() {
        long anIDMaterial=getAnIDMaterial();
        System.out.println("selectPositionsDataForGuides_venetians_ProOrder");
        System.out.println(getAcOrder());
        System.out.println(getAcOdpVAr());
        System.out.println(getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_Venetians_ProOrder( getAcOrder(), anIDMaterial);
        return orderMaterialList;
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides_VenetiansX_ProOrder() {
        long anIDMaterial=getAnIDMaterial();
        System.out.println("selectPositionsDataForGuides_venetians_ProOrder");
        System.out.println(getAcOrder());
        System.out.println(getAcOdpVAr());
        System.out.println(getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_VenetiansX_ProOrder( getAcOrder(), anIDMaterial);
        return orderMaterialList;
    }

    public List<OrderMaterialGuideData> selectPositionsDataForGuides_VenetiansX_ProOrder_selectedPositions() {
        long anIDMaterial=getAnIDMaterial();
        System.out.println("selectPositionsDataForGuides_VenetiansX_ProOrder_selectedPositions");
        System.out.println("getAcOrder():"+getAcOrder());
       //  System.out.println("getAcOdpVAr():"+getAcOdpVAr());
        System.out.println("getAnIDMaterial():"+getAnIDMaterial());
        System.out.println("getListOfPositions():"+getListOfPositions());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_VenetiansX_ProOrder_selectedPositions( getAcOrder(),getListOfPositions(), anIDMaterial);
        return orderMaterialList;
    }

    public List<OrderMaterialGuideData> selectPositionsDataForGuides_Puro_selectedPositions() {
        long anIDMaterial=getAnIDMaterial();
        System.out.println("selectPositionsDataForGuides_VenetiansX_ProOrder_selectedPositions");
        System.out.println("getAcOrder():"+getAcOrder());
        //  System.out.println("getAcOdpVAr():"+getAcOdpVAr());
        System.out.println("getAnIDMaterial():"+getAnIDMaterial());
        System.out.println("getListOfPositions():"+getListOfPositions());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_Puro_selectedPositions( getAcOrder(),getListOfPositions(), anIDMaterial);
        return orderMaterialList;
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides_Olimp_ProOrder() {
        long anIDMaterial=getAnIDMaterial();
        System.out.println("selectPositionsDataForGuides_Olimp_ProOrder");
        System.out.println("getAcOrder():"+getAcOrder());
        System.out.println("getAcOdpVAr():"+getAcOdpVAr());
        System.out.println("getAnIDMaterial():"+getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_Olimp_ProOrder( getAcOrder(), anIDMaterial);
        return orderMaterialList;
    }
    public OrderMaterialGuideData selectPositionsDataForGuides_addedGuide() {
        String acIdentLike=getAcArtNr()+"%";
        System.out.println("selectPositionsDataForGuides_ForHero  getAnIDOrder():"+getAnIDOrder());
        System.out.println("selectPositionsDataForGuides_ForHero  getAnIDPosition():"+getAnIDPosition());
        System.out.println("selectPositionsDataForGuides_ForHero  acIdentLike:"+acIdentLike);
        System.out.println("-------------------------------------------");
        OrderMaterialGuideData orderMaterialList = positionRepository.getPosForGuides_AddedGUide( getAnIDOrder(), getAnIDPosition(), acIdentLike);
        return orderMaterialList;
    }
    public OrderMaterialGuideData selectPositionsDataForGuides_ForHero() {
        String acIdentLike=getAcArtNr()+"%";
        System.out.println("selectPositionsDataForGuides_ForHero  getAnIDOrder():"+getAnIDOrder());
        System.out.println("selectPositionsDataForGuides_ForHero  getAnIDPosition():"+getAnIDPosition());
        System.out.println("selectPositionsDataForGuides_ForHero  acIdentLike:"+acIdentLike);
        System.out.println("-------------------------------------------");
        OrderMaterialGuideData orderMaterialList = positionRepository.getPosForGuides_ForHero1( getAnIDOrder(), getAnIDPosition(), acIdentLike);
        return orderMaterialList;
    }

    public OrderMaterialGuideData selectPositionsDataForGuides_ForHero_addedGuide() {
        String acIdentLike=getAcArtNr()+"%";
        System.out.println("selectPositionsDataForGuides_ForHero  getAnIDOrder():"+getAnIDOrder());
        System.out.println("selectPositionsDataForGuides_ForHero  getAnIDPosition():"+getAnIDPosition());
        System.out.println("selectPositionsDataForGuides_ForHero  acIdentLike:"+acIdentLike);
        System.out.println("-------------------------------------------");
        OrderMaterialGuideData orderMaterialList = positionRepository.getPosForGuides_ForHero1_addedGuide( getAnIDOrder(), getAnIDPosition(), acIdentLike);
        return orderMaterialList;
    }

    public OrderMaterialGuideData selectPositionsDataForGuides_ForHero_addedGuide_JustOne() {
        String acIdentLike=getAcArtNr()+"%";
        System.out.println("selectPositionsDataForGuides_ForHero  getAnIDOrder():"+getAnIDOrder());
        System.out.println("selectPositionsDataForGuides_ForHero  getAnIDPosition():"+getAnIDPosition());
        System.out.println("selectPositionsDataForGuides_ForHero  acIdentLike:"+acIdentLike);
        System.out.println("-------------------------------------------");
        OrderMaterialGuideData orderMaterialList = positionRepository.getPosForGuides_ForHero1_addedGuide_justOne( getAnIDOrder(), getAnIDPosition(), acIdentLike);
        return orderMaterialList;
    }

    //
    public OrderMaterialGuideData selectPositionsDataForGuides_For_OlimpX() {
        String acIdentLike=getAcArtNr()+"%";
        System.out.println("selectPositionsDataForGuides_For_OlimpX  getAnIDOrder():"+getAnIDOrder());
        System.out.println("selectPositionsDataForGuides_For_OlimpX  getAnIDPosition():"+getAnIDPosition());
        System.out.println("selectPositionsDataForGuides_For_OlimpX  acIdentLike:"+acIdentLike);
        System.out.println("-------------------------------------------");
        OrderMaterialGuideData orderMaterialList = positionRepository.getPosForGuides_For_OlimpX( getAnIDOrder(), getAnIDPosition(), acIdentLike);
        return orderMaterialList;
    }
    public OrderMaterialGuideData selectPositionsDataForGuides_For_OlimpX_LR() {
        String acIdentLike=getAcArtNr()+"%";
        System.out.println("selectPositionsDataForGuides_For_OlimpX  getAnIDOrder():"+getAnIDOrder());
        System.out.println("selectPositionsDataForGuides_For_OlimpX  getAnIDPosition():"+getAnIDPosition());
        System.out.println("selectPositionsDataForGuides_For_OlimpX  acIdentLike:"+acIdentLike);
        System.out.println("-------------------------------------------");
        OrderMaterialGuideData orderMaterialList = positionRepository.getPosForGuides_For_OlimpX( getAnIDOrder(), getAnIDPosition(), acIdentLike);
        return orderMaterialList;
    }
    public OrderMaterialGuideData selectPositionsDataForGuides_ForHeroX() {
        String acIdentLike=getAcArtNr()+"%";
        System.out.println("selectPositionsDataForGuides_ForHero  getAnIDOrder():"+getAnIDOrder());
        System.out.println("selectPositionsDataForGuides_ForHero  getAnIDPosition():"+getAnIDPosition());
        System.out.println("selectPositionsDataForGuides_ForHero  acIdentLike:"+acIdentLike);
        System.out.println("-------------------------------------------");
        OrderMaterialGuideData orderMaterialList = positionRepository.getPosForGuides_ForHeroX( getAnIDOrder(), getAnIDPosition(), acIdentLike);
        return orderMaterialList;
    }
    public OrderMaterialGuideData selectPositionsDataForGuides_ForOlimp() {
        String acIdentLike=getAcArtNr()+"%";
        System.out.println("selectPositionsDataForGuides_ForHero  getAnIDOrder():"+getAnIDOrder());
        System.out.println("selectPositionsDataForGuides_ForHero  getAnIDPosition():"+getAnIDPosition());
        System.out.println("selectPositionsDataForGuides_ForHero  acIdentLike:"+acIdentLike);
        System.out.println("-------------------------------------------");
        OrderMaterialGuideData orderMaterialList = positionRepository.getPosForGuides_ForOlimp( getAnIDOrder(), getAnIDPosition(), acIdentLike);
        return orderMaterialList;
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides_ForHero_list() {
        String acIdentLike=getAcArtNr()+"%";
        System.out.println("selectPositionsDataForGuides_ForHero  getAnIDOrder():"+getAnIDOrder());
        System.out.println("selectPositionsDataForGuides_ForHero  getAnIDPosition():"+getAnIDPosition());
        System.out.println("selectPositionsDataForGuides_ForHero  acIdentLike:"+acIdentLike);
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_ForHero_List( getAnIDOrder(), getAnIDPosition(), acIdentLike);
        return orderMaterialList;
    }
    public int testVariablePresence() {
        System.out.println("-------------------------------------------");
        System.out.println("GetPositionService testVariablePresence");
        System.out.println("var : "+getAcOdpVAr());
        System.out.println("getAnIDPosition : "+getAnIDPosition());
        System.out.println("-------------------------------------------");
        if (!getAcOdpVAr().equals("")) return   positionRepository.testVariabLePresence( getAcOdpVAr(), getAnIDPosition());
        return  0;
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides_proIdents_pribor() {
        long anIDMaterial=getAnIDMaterial();
        System.out.println("selectPositionsDataForGuides_proIdents");
        Date adDate=Date.valueOf(getAcDate());
        System.out.println(getAnIDOrder());
        System.out.println(getAcOdpVAr());
        System.out.println(getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_proIdent_pribor( adDate, anIDMaterial);
        return orderMaterialList;
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides_proIdents() {
       long anIDMaterial=getAnIDMaterial();
        System.out.println("selectPositionsDataForGuides_proIdents");
        Date adDate=Date.valueOf(getAcDate());
        System.out.println(getAnIDOrder());
        System.out.println(getAcOdpVAr());
        System.out.println(getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_proIdent( adDate, anIDMaterial);
        return orderMaterialList;
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides_proIdentsX() {
        long anIDMaterial=getAnIDMaterial();
        System.out.println("selectPositionsDataForGuides_proIdents");
        Date adDate=Date.valueOf(getAcDate());
        System.out.println(getAnIDOrder());
        System.out.println(getAcOdpVAr());
        System.out.println(getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_proIdentX( adDate, anIDMaterial);
        return orderMaterialList;
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides_RA2_OnWindow() {
        long anIDMaterial=getAnIDMaterial();
        System.out.println("selectPositionsDataForGuides_RA2_OnWindow");
        Date adDate=Date.valueOf(getAcDate());
        System.out.println("adDate : "+adDate);
        System.out.println("getAnIDMaterial() : "+getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_RA2_OnWindow( adDate, anIDMaterial);
        System.out.println("-------------------------------------------");
        return orderMaterialList;
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides_OnWindow() {
        long anIDMaterial=getAnIDMaterial();
        System.out.println("selectPositionsDataForGuides_OnWindow");
        Date adDate=Date.valueOf(getAcDate());
        System.out.println("adDate : "+adDate);
        System.out.println("getAnIDMaterial() : "+getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_OnWindow( adDate, anIDMaterial);
        System.out.println("-------------------------------------------");
        return orderMaterialList;
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides_Middle_PreWindow() {
        long anIDMaterial=getAnIDMaterial();
        System.out.println("selectPositionsDataForGuides_Middle_PreWindow");
        Date adDate=Date.valueOf(getAcDate());
        System.out.println("adDate : "+adDate);
        System.out.println("getAnIDMaterial() : "+getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_Middle_PreWindow_proIdent( adDate, anIDMaterial);
        System.out.println("-------------------------------------------");
        return orderMaterialList;
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides_Middle_OnWindow() {
        long anIDMaterial=getAnIDMaterial();
        System.out.println("selectPositionsDataForGuides_Middle_OnWindow");
        Date adDate=Date.valueOf(getAcDate());
        System.out.println("adDate : "+adDate);
        System.out.println("getAnIDMaterial() : "+getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_Middle_OnWindow( adDate, anIDMaterial);
        System.out.println("-------------------------------------------");
        return orderMaterialList;
    }

    public List<OrderMaterialGuideData> selectPositionsDataForGuides_PuroWhole() {
        long anIDMaterial=getAnIDMaterial();
        System.out.println("selectPositionsDataForGuides_Puro");
        Date adDate=Date.valueOf(getAcDate());
        System.out.println("adDate : "+adDate);
        System.out.println("getAnIDMaterial() : "+getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_PuroWhole( adDate, anIDMaterial);
        System.out.println("-------------------------------------------");
        return orderMaterialList;
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides_Puro() {
        long anIDMaterial=getAnIDMaterial();
        System.out.println("selectPositionsDataForGuides_Puro");
        Date adDate=Date.valueOf(getAcDate());
        System.out.println("adDate : "+adDate);
        System.out.println("getAnIDMaterial() : "+getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_Puro( adDate, anIDMaterial);
        System.out.println("-------------------------------------------");
        return orderMaterialList;
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides_CombineTYpeOrder() {
        long anIDMaterial=getAnIDMaterial();
        String acOrder=getAcOrder();
        System.out.println("selectPositionsDataForGuides_CombineTYpeOrder acOrder: "+acOrder);
        System.out.println("selectPositionsDataForGuides_CombineTYpeOrder getAcCombinedType(): "+getAcCombinedType());
        System.out.println("selectPositionsDataForGuides_CombineTYpeOrder getAnIDMaterial: "+getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_CombineTYpeOrder(  anIDMaterial,acOrder,getAcCombinedType() );
        return orderMaterialList;
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides_MoreOrderOlimpProIdents() {
        long anIDMaterial=getAnIDMaterial();
        String acOrder=getAcOrder();
        System.out.println("selectPositionsDataForGuides_proOrderproIdents acOrder: "+acOrder);
        //System.out.println("selectPositionsDataForGuides_proOrderproIdents getAcOdpVAr: "+getAcOdpVAr());
        System.out.println("selectPositionsDataForGuides_proOrderproIdents getAnIDMaterial: "+getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_MoreOrderOlimpProIdent(  anIDMaterial,acOrder);
        return orderMaterialList;
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides_proOrderproIdents() {
       long anIDMaterial=getAnIDMaterial();
      String acOrder=getAcOrder();
        System.out.println("selectPositionsDataForGuides_proOrderproIdents acOrder: "+acOrder);
        //System.out.println("selectPositionsDataForGuides_proOrderproIdents getAcOdpVAr: "+getAcOdpVAr());
        System.out.println("selectPositionsDataForGuides_proOrderproIdents getAnIDMaterial: "+getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_proOrderproIdent(  anIDMaterial,acOrder);
        return orderMaterialList;
    }

    public List<OrderMaterialGuideData> selectPositionsDataForGuides_proOrderproIdents_setValues() {
        long anIDMaterial=getAnIDMaterial();
        String acOrder=getAcOrder();
        System.out.println("selectPositionsDataForGuides_proOrderproIdents acOrder: "+acOrder);
        //System.out.println("selectPositionsDataForGuides_proOrderproIdents getAcOdpVAr: "+getAcOdpVAr());
        System.out.println("selectPositionsDataForGuides_proOrderproIdents getAnIDMaterial: "+getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_proOrderproIdentSetValues(
                anIDMaterial
                ,acOrder
                ,userSettingsData.getVodiloOdrezanoPodKotom()
                ,String.valueOf(userSettingsData.getKotOdreza())
                ,String.valueOf(userSettingsData.getLeftGuide())
                ,String.valueOf(userSettingsData.getRightGuide())
                ,userSettingsData.getMaterialBase()
                ,userSettingsData.getDrillingDirection()
                ,userSettingsData.getDrillingDirection()
                ,String.valueOf(userSettingsData.getFinishGuide())
                ,userSettingsData.getBoxSize()
               // ,String.valueOf(userSettingsData.getX())
        );
        return orderMaterialList;
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides_buildFromValues() {
        long anIDMaterial=getAnIDMaterial();
        String acOrder=getAcOrder();
        System.out.println("selectPositionsDataForGuides_proOrderproIdents acOrder: "+acOrder);
        //System.out.println("selectPositionsDataForGuides_proOrderproIdents getAcOdpVAr: "+getAcOdpVAr());
        System.out.println("selectPositionsDataForGuides_proOrderproIdents getAnIDMaterial: "+getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_proOrderproIdentSetValues(
                anIDMaterial
                ,acOrder
                ,userSettingsData.getVodiloOdrezanoPodKotom()
                ,String.valueOf(userSettingsData.getKotOdreza())
                ,String.valueOf(userSettingsData.getLeftGuide())
                ,String.valueOf(userSettingsData.getRightGuide())
                ,userSettingsData.getMaterialBase()
                ,userSettingsData.getDrillingDirection()
                ,userSettingsData.getDrillingDirection()
                ,String.valueOf(userSettingsData.getFinishGuide())
                ,userSettingsData.getBoxSize()
                // ,String.valueOf(userSettingsData.getX())
        );
        return orderMaterialList;
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides_proOrderproIdents_Klasika() {
        long anIDMaterial=getAnIDMaterial();
        String acOrder=getAcOrder();
        System.out.println("selectPositionsDataForGuides_proOrderproIdents acOrder: "+acOrder);
        //System.out.println("selectPositionsDataForGuides_proOrderproIdents getAcOdpVAr: "+getAcOdpVAr());
        System.out.println("selectPositionsDataForGuides_proOrderproIdents getAnIDMaterial: "+getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_proOrderproIdent_Klasika(  anIDMaterial,acOrder);
        return orderMaterialList;
    }

    public List<OrderMaterialGuideData> selectPositionsDataForGuides_proOrderproIdents_ProDay_excludedOrders() {
        long anIDMaterial=getAnIDMaterial();
        System.out.println("selectPositionsDataForGuides_venetians_ProDay");
        Date adDate=Date.valueOf(getAcDate());
        System.out.println(getAnIDOrder());
        System.out.println(getAcOdpVAr());
        System.out.println(getAnIDMaterial());
        System.out.println(acListOfExcludedOrders);
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_venetians_ProDay_excludedOrders( adDate, anIDMaterial,acListOfExcludedOrders);
        return orderMaterialList;
    }

    public List<OrderMaterialGuideData> selectPositionsDataForGuides_proOrder_SOS_proIdents() {
        long anIDMaterial=getAnIDMaterial();
        String acOrder=getAcOrder();
        System.out.println("selectPositionsDataForGuides_proOrderproIdents acOrder: "+acOrder);
        //System.out.println("selectPositionsDataForGuides_proOrderproIdents getAcOdpVAr: "+getAcOdpVAr());
        System.out.println("selectPositionsDataForGuides_proOrderproIdents getAnIDMaterial: "+getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_proOrder_SOS_proIdent(  anIDMaterial,acOrder);
        return orderMaterialList;
    }


    public List<OrderMaterialGuideData> selectPositionsDataForGuides_proOrderproIdents_stucCutOut() {
        long anIDMaterial=getAnIDMaterial();
        String acOrder=getAcOrder();
        System.out.println("selectPositionsDataForGuides_proOrderproIdents acOrder: "+acOrder);
        //System.out.println("selectPositionsDataForGuides_proOrderproIdents getAcOdpVAr: "+getAcOdpVAr());
        System.out.println("selectPositionsDataForGuides_proOrderproIdents getAnIDMaterial: "+getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_proOrderproIdent_cutOut(  anIDMaterial,acOrder);
        return orderMaterialList;
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides_proOrderproIdents_OnWindow() {
        long anIDMaterial=getAnIDMaterial();
       // String acOrder=getAcOrder();
       // System.out.println("selectPositionsDataForGuides_proOrderproIdents_OnWindow acOrder: "+acOrder);
        //System.out.println("selectPositionsDataForGuides_proOrderproIdents getAcOdpVAr: "+getAcOdpVAr());
        System.out.println("selectPositionsDataForGuides_proOrderproIdents_OnWindow getAnIDMaterial: "+getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList=new ArrayList<>();
        for (String acOrder:orderLIst) {
            System.out.println("selectPositionsDataForGuides_proOrderproIdents_OnWindow acOrder: "+acOrder);
            orderMaterialList.addAll(positionRepository.getPosForGuides_proOrderproIdent_onWindow(anIDMaterial, acOrder));
        }
        return orderMaterialList;
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides_proOrderproIdents_PuroWhole() {
        long anIDMaterial=getAnIDMaterial();
        // String acOrder=getAcOrder();
        // System.out.println("selectPositionsDataForGuides_proOrderproIdents_PuroWhole acOrder: "+acOrder);
        //System.out.println("selectPositionsDataForGuides_proOrderproIdents_PuroWhole getAcOdpVAr: "+getAcOdpVAr());
        System.out.println("selectPositionsDataForGuides_proOrderproIdents_PuroWhole getAnIDMaterial: "+getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList=new ArrayList<>();
        for (String acOrder:orderLIst) {
            System.out.println("selectPositionsDataForGuides_proOrderproIdents_PuroWhole acOrder: "+acOrder);
            orderMaterialList.addAll(positionRepository.getPosForGuides_proOrderproIdent_PuroWhole(anIDMaterial, acOrder));
        }
        return orderMaterialList;
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides_proOrderproIdents_Puro() {
        long anIDMaterial=getAnIDMaterial();
        // String acOrder=getAcOrder();
        // System.out.println("selectPositionsDataForGuides_proOrderproIdents_Puro acOrder: "+acOrder);
        //System.out.println("selectPositionsDataForGuides_proOrderproIdents getAcOdpVAr: "+getAcOdpVAr());
        System.out.println("selectPositionsDataForGuides_proOrderproIdents_Puro getAnIDMaterial: "+getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList=new ArrayList<>();
        for (String acOrder:orderLIst) {
            System.out.println("selectPositionsDataForGuides_proOrderproIdents_Puro acOrder: "+acOrder);
            orderMaterialList.addAll(positionRepository.getPosForGuides_proOrderproIdent_Puro(anIDMaterial, acOrder));
        }
        return orderMaterialList;
    }

    public  OrderMaterialGuideData  selectPositionsDataForGuides_VeniciansDummyData() {
        OrderMaterialGuideData  orderMaterial = positionRepository.getPosForGuides_VeniciansDummyData(
                 getAcAddedGuide()
                ,getAcSystem()
                ,getAnKotOdrezActive()
                ,getAnkotOdreza()
                ,getAnX()
                ,getAcArtNr()
        ,getArtName()
        ,getAnIDMaterial());
        return orderMaterial ;
    }
    public  OrderMaterialGuideData  selectPositionsDataForGuides_VeniciansDummyData2() {
        OrderMaterialGuideData  orderMaterial = positionRepository.getPosForGuides_VeniciansDummyData2(
                getAcAddedGuide()
                ,getAcSystem()
                ,getAnKotOdrezActive()
                ,getAnkotOdreza()
                ,getAnX()
                ,getAcArtNr()
                ,getArtName()
                ,getAnIDMaterial());
        return orderMaterial ;
    }
    public  OrderMaterialGuideData  selectPositionsDataForGuides_VeniciansDummyData1() {
        OrderMaterialGuideData  orderMaterial = positionRepository.getPosForGuides_VeniciansDummyData1(getAcSQL());
        return orderMaterial ;
    }

    public List<OrderMaterialGuideData> selectPositionsDataForGuides_proOrderPriborProIdents() {

        long anIDMaterial=getAnIDMaterial();
        String acOrder=getAcOrder();
        System.out.println("selectPositionsDataForGuides_proOrderproIdents acOrder: "+acOrder);
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_proOrderPriborProIdent( acOrder);
        return orderMaterialList;
    }
    public List<OrderMaterialGuideData> selectPositionsDataForGuides_removeOrderFromDailyPlan() {
        // System.out.println("getPosForGuides_proIdent");
        long anIDMaterial=getAnIDMaterial();
        Date adDate=Date.valueOf(getAcDate());
        String acRemovedOrder=getAcRemoveOrdersFromPlan();
        String acOrder=getAcOrder();
        System.out.println(getAnIDOrder());
        System.out.println(getAcOdpVAr());
        System.out.println(getAnIDMaterial());
        System.out.println("-------------------------------------------");
        List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_removeOrderFromDailyPlan( adDate, anIDMaterial,acRemovedOrder);
        return orderMaterialList;
    }
    public List<Long> selectPOsitionsDataForDiferentMaterials() {
        System.out.println("selectPOsitionsDataForDiferentMaterials");
        System.out.println(getAnIDOrder());
        System.out.println(getAcOdpVAr());
        System.out.println("-------------------------------------------");
        List<Long> orderMaterialList = positionRepository.getPosDifferentMaterials( getAnIDOrder(), getAcOdpVAr());


        return orderMaterialList;
    }

    public List<Long> selectPOsitionsDataForDiferentMaterialsAccAnIDDateTYpe() {
        System.out.println("selectPOsitionsDataForDiferentMaterials");
        System.out.println(getAnIDOrder());
        System.out.println(getAcOdpVAr());
        System.out.println(getAnIDDateTYpe());
        System.out.println("-------------------------------------------");
        List<Long> orderMaterialList = positionRepository.getPosDifferentMaterials( getAnIDOrder(), getAcOdpVAr());


        return orderMaterialList;
    }

    public List<Long> selectPositionsDataForDiferentMaterials_Color() {

        String acIdentLike=getAcArtNr()+"%";
        System.out.println("selectPositionsDataForDiferentMaterials_Color");
        System.out.println("selectPositionsDataForDiferentMaterials_Color getAcDate() : "+ acDate);
        System.out.println("selectPositionsDataForDiferentMaterials_Color acIdentLike : "+acIdentLike);
        Date adDate=Date.valueOf(acDate);
        System.out.println("selectPositionsDataForDiferentMaterials_Color adDate : "+adDate);
        System.out.println("-------------------------------------------");

        List<Long> orderMaterialList = positionRepository.getPosDifferentMaterials_Color( adDate, acIdentLike);


        return orderMaterialList;
    }


    public List<Long> selectPositionsDataForDiferentMaterialsAccAdIDDateTYpe_Color() {

        String acIdentLike=getAcArtNr()+"%";
        System.out.println("selectPositionsDataForDiferentMaterialsAccAdIDDateTYpe_Color");
        System.out.println("selectPositionsDataForDiferentMaterialsAccAdIDDateTYpe_Color getAcDate() : "+ acDate);
        System.out.println("selectPositionsDataForDiferentMaterialsAccAdIDDateTYpe_Color acIdentLike : "+acIdentLike);
        System.out.println("selectPositionsDataForDiferentMaterialsAccAdIDDateTYpe_Color getAnIDDateTYpe : "+getAnIDDateTYpe());
        Date adDate=Date.valueOf(acDate);
        System.out.println("selectPositionsDataForDiferentMaterialsAccAdIDDateTYpe_Color adDate : "+adDate);
        System.out.println("-------------------------------------------");

        List<Long> orderMaterialList = positionRepository.getPosDifferentMaterials_Color_dateTYpe( adDate, acIdentLike,getAnIDDateTYpe());


        return orderMaterialList;
    }
    public List<Long> selectPositionsDataForDiferentMaterials_Hero_Color() {

        String acIdentLike=getAcArtNr()+"%";
        System.out.println("selectPositionsDataForDiferentMaterials_Color");
        System.out.println("selectPositionsDataForDiferentMaterials_Color getAcDate() : "+ getAcDate());
        System.out.println("selectPositionsDataForDiferentMaterials_Color acIdentLike : "+acIdentLike);
        Date adDate=Date.valueOf(getAcDate());
        System.out.println("selectPositionsDataForDiferentMaterials_Color adDate : "+adDate);
        System.out.println("-------------------------------------------");

        List<Long> orderMaterialList = positionRepository.getPosDifferentMaterials_Color_Hero( adDate, acIdentLike);


        return orderMaterialList;
    }
    public List<Long> selectPositionsDataForDiferentMaterials_Hero () {

        String acIdentLike=getAcArtNr()+"%";
        System.out.println("selectPositionsDataForDiferentMaterials_Color");
        System.out.println("selectPositionsDataForDiferentMaterials_Color getAcDate() : "+ getAcDate());
        System.out.println("selectPositionsDataForDiferentMaterials_Color acIdentLike : "+acIdentLike);
        Date adDate=Date.valueOf(getAcDate());
        System.out.println("selectPositionsDataForDiferentMaterials_Color adDate : "+adDate);
        System.out.println("-------------------------------------------");

        List<Long> orderMaterialList = positionRepository.selectPositionsDataForDiferentMaterials_Hero ( adDate, acIdentLike);

        return orderMaterialList;
    }
    public List<Long> selectPositionsDataForDiferentMaterials_Olimp () {

        String acIdentLike=getAcArtNr()+"%";
        System.out.println("selectPositionsDataForDiferentMaterials_Color");
        System.out.println("selectPositionsDataForDiferentMaterials_Color getAcDate() : "+ getAcDate());
        System.out.println("selectPositionsDataForDiferentMaterials_Color acIdentLike : "+acIdentLike);
        Date adDate=Date.valueOf(getAcDate());
        System.out.println("selectPositionsDataForDiferentMaterials_Color adDate : "+adDate);
        System.out.println("-------------------------------------------");

        List<Long> orderMaterialList = positionRepository.selectPositionsDataForDiferentMaterials_OLIMP ( adDate, acIdentLike);

        return orderMaterialList;
    }


    public List<Long> selectPositionsDataForDiferentMaterials_RollerShuttersExcludeOrders() {

        String acIdentLike=getAcArtNr()+"%";
        System.out.println("selectPositionsDataForDiferentMaterials_Color");
        System.out.println("selectPositionsDataForDiferentMaterials_Color getAcDate() : "+ getAcDate());
        System.out.println("selectPositionsDataForDiferentMaterials_Color acIdentLike : "+acIdentLike);
        System.out.println("selectPositionsDataForDiferentMaterials_Color acListOfExcludedOrders : "+acListOfExcludedOrders);
        Date adDate=Date.valueOf(getAcDate());
        System.out.println("selectPositionsDataForDiferentMaterials_Color adDate : "+adDate);
        System.out.println("-------------------------------------------");

        List<Long> orderMaterialList = positionRepository.getPosDifferentMaterials_RollerShuttersExcludeOrders ( adDate, acIdentLike,acListOfExcludedOrders);

        return orderMaterialList;
    }
    public List<Long> selectPositionsDataForDiferentMaterials_HeroExcludedOrders () {

        String acIdentLike=getAcArtNr()+"%";
        System.out.println("selectPositionsDataForDiferentMaterials_Color");
        System.out.println("selectPositionsDataForDiferentMaterials_Color getAcDate() : "+ getAcDate());
        System.out.println("selectPositionsDataForDiferentMaterials_Color acIdentLike : "+acIdentLike);
        System.out.println("selectPositionsDataForDiferentMaterials_Color acListOfExcludedOrders : "+acListOfExcludedOrders);
        Date adDate=Date.valueOf(getAcDate());
        System.out.println("selectPositionsDataForDiferentMaterials_Color adDate : "+adDate);
        System.out.println("-------------------------------------------");

        List<Long> orderMaterialList = positionRepository.selectPositionsDataForDiferentMaterials_HeroExcludedOrders ( adDate, acIdentLike,acListOfExcludedOrders);

        return orderMaterialList;
    }

    public List<String> selectPositionsDataForDiferentMaterials_Hero_Listcolors () {

        String acIdentLike=getAcArtNr()+"%";
        System.out.println("selectPositionsDataForDiferentMaterials_Hero_Listcolors");
        System.out.println("selectPositionsDataForDiferentMaterials_Hero_Listcolors getAcDate() : "+ getAcDate());
        System.out.println("selectPositionsDataForDiferentMaterials_Hero_Listcolors acIdentLike : "+acIdentLike);
        Date adDate=Date.valueOf(getAcDate());
        System.out.println("selectPositionsDataForDiferentMaterials_Hero_Listcolors adDate : "+adDate);
        System.out.println("-------------------------------------------");

        List<String> orderMaterialListColors = positionRepository.getPosDifferentMaterials_Color_Hero_Natur ( adDate, acIdentLike);


        return orderMaterialListColors;
    }

    public List<String> selectPositionsDataForDiferentMaterials_Hero_ListcolorsH1 () {

        String acIdentLike=getAcArtNr()+"%";
        System.out.println("selectPositionsDataForDiferentMaterials_Hero_Listcolors");
        System.out.println("selectPositionsDataForDiferentMaterials_Hero_Listcolors getAcDate() : "+ getAcDate());
        System.out.println("selectPositionsDataForDiferentMaterials_Hero_Listcolors acIdentLike : "+acIdentLike);
        Date adDate=Date.valueOf(getAcDate());
        System.out.println("selectPositionsDataForDiferentMaterials_Hero_Listcolors adDate : "+adDate);
        System.out.println("-------------------------------------------");

        List<String> orderMaterialListColors = positionRepository.getPosDifferentMaterials_Color_Hero_Color ( adDate, getAnIDMaterial());


        return orderMaterialListColors;
    }

    public List<String> selectPositionsDataForDiferentMaterials_HeroExcludedOrders_ListcolorsH1 () {

        String acIdentLike=getAcArtNr()+"%";
        System.out.println("selectPositionsDataForDiferentMaterials_Hero_Listcolors");
        System.out.println("selectPositionsDataForDiferentMaterials_Hero_Listcolors getAcDate() : "+ getAcDate());
        System.out.println("selectPositionsDataForDiferentMaterials_Hero_Listcolors acIdentLike : "+acIdentLike);
        System.out.println("selectPositionsDataForDiferentMaterials_Hero_Listcolors acListOfExcludedOrders : "+acListOfExcludedOrders);
        Date adDate=Date.valueOf(getAcDate());
        System.out.println("selectPositionsDataForDiferentMaterials_Hero_Listcolors adDate : "+adDate);
        System.out.println("-------------------------------------------");

        List<String> orderMaterialListColors = positionRepository.getPosDifferentMaterials_Color_HeroExcludedOrders_Color ( adDate, getAnIDMaterial(),acListOfExcludedOrders);


        return orderMaterialListColors;
    }

    public List<String> selectPositionsDataForDiferentMaterials_Olimp_ListColors() {

        String acIdentLike=getAcArtNr()+"%";
        System.out.println("selectPositionsDataForDiferentMaterials_Olimp_Listcolors");
        System.out.println("selectPositionsDataForDiferentMaterials_Olimp_Listcolors getAcDate() : "+ getAcDate());
        System.out.println("selectPositionsDataForDiferentMaterials_Olimp_Listcolors acIdentLike : "+acIdentLike);
        Date adDate=Date.valueOf(getAcDate());
        System.out.println("selectPositionsDataForDiferentMaterials_Olimp_Listcolors adDate : "+adDate);
        System.out.println("-------------------------------------------");

        List<String> orderMaterialListColors = positionRepository.getPosDifferentMaterials_Color_Olimp_Natur ( adDate, acIdentLike);


        return orderMaterialListColors;
    }

    public List<Long> selectPositionsDataForDiferentMaterials_Hero_Natur() {

        String acIdentLike=getAcArtNr()+"%";
        System.out.println("selectPositionsDataForDiferentMaterials_Color");
        System.out.println("selectPositionsDataForDiferentMaterials_Color getAcDate() : "+ getAcDate());
        System.out.println("selectPositionsDataForDiferentMaterials_Color acIdentLike : "+acIdentLike);
        Date adDate=Date.valueOf(getAcDate());
        System.out.println("selectPositionsDataForDiferentMaterials_Color adDate : "+adDate);
        System.out.println("-------------------------------------------");

        List<Long> orderMaterialList = positionRepository.getPosDifferentMaterials_Color_Hero ( adDate, acIdentLike);


        return orderMaterialList;
    }

    public List<Long> selectPositionsDataForDiferentMaterials_Tero_Color() {

        String acIdentLike=getAcArtNr()+"%";
        System.out.println("selectPositionsDataForDiferentMaterials_Color");
        System.out.println("selectPositionsDataForDiferentMaterials_Color getAcDate() : "+ getAcDate());
        System.out.println("selectPositionsDataForDiferentMaterials_Color acIdentLike : "+acIdentLike);
        Date adDate=Date.valueOf(getAcDate());
        System.out.println("selectPositionsDataForDiferentMaterials_Color adDate : "+adDate);
        System.out.println("-------------------------------------------");

        List<Long> orderMaterialList = positionRepository.getPosDifferentMaterials_Color_Tero( adDate, acIdentLike);


        return orderMaterialList;
    }

    public List<Long> selectPositionsDataForDiferentMaterials_removedOrdersFromDailyPlan() {

        String acIdentLike=getAcArtNr()+"%";
        Date adDate=Date.valueOf(getAcDate());
        String acRemovedOrder=getAcRemoveOrdersFromPlan();
        System.out.println("selectPositionsDataForDiferentMaterials_Color");
        System.out.println(acIdentLike);
        System.out.println(acRemovedOrder);
        System.out.println("-------------------------------------------");
        List<Long> orderMaterialList = positionRepository.selectPositionsDataForDiferentMaterials_removedOrdersFromDailyPlan( acRemovedOrder, acIdentLike,adDate);


        return orderMaterialList;
    }
    public List<Long> selectPositionsDataForDiferentMaterials_Order() {
        System.out.println("selectPositionsDataForDiferentMaterials_Order Start");
        String acIdentLike=getAcArtNr()+"%";
        String acOrder=getAcOrder();
        System.out.println("selectPositionsDataForDiferentMaterials_Order acOrder"+acOrder);
        System.out.println("returnCoverGuidelegth  acIdentLike:"+acIdentLike);
        System.out.println("-------------------------------------------");
        List<Long> orderMaterialList = positionRepository.getPosDifferentMaterials_Order( acOrder, acIdentLike);


        return orderMaterialList;
    }
    public List<Long> selectPositionsDataForDiferentMaterials_ALLOrder() {
        System.out.println("selectPositionsDataForDiferentMaterials_Order Start");
        String acIdentLike=getAcArtNr()+"%";
        String acOrder=getAcOrder();
        System.out.println("selectPositionsDataForDiferentMaterials_Order acOrder"+acOrder);
        System.out.println("returnCoverGuidelegth  acIdentLike:"+acIdentLike);
        System.out.println("-------------------------------------------");
        List<Long> orderMaterialList = positionRepository.getPosDifferentMaterials_ALLOrder( acOrder, acIdentLike);


        return orderMaterialList;
    }
    public List<Long> selectPositionsDataForDiferentMaterials_KlasikaOrder() {
        System.out.println("selectPositionsDataForDiferentMaterials_Order Start");
        String acIdentLike=getAcArtNr()+"%";
        String acOrder=getAcOrder();
        System.out.println("selectPositionsDataForDiferentMaterials_Order acOrder"+acOrder);
        System.out.println("returnCoverGuidelegth  acIdentLike:"+acIdentLike);
        System.out.println("-------------------------------------------");
        List<Long> orderMaterialList = positionRepository.getPosDifferentMaterials_KlasikaOrder( acOrder, acIdentLike);


        return orderMaterialList;
    }
    public List<Long> selectPositionsDataForDiferentMaterials_Order_Position() {
        System.out.println("selectPositionsDataForDiferentMaterials_Order Start");
        String acIdentLike=getAcArtNr()+"%";
        System.out.println("selectPositionsDataForDiferentMaterials_Order getAcOrder()"+getAcOrder());
        System.out.println("selectPositionsDataForDiferentMaterials_Order getAcPosition()"+getAcPosition());
        System.out.println("returnCoverGuidelegth  acIdentLike:"+acIdentLike);
        String acOrder=getAcOrder();
        int anPOsiiton= Integer.valueOf(getAcPosition());
        System.out.println("-------------------------------------------");
        List<Long> orderMaterialList = positionRepository.getPosDifferentMaterials_Order_Position( acOrder,anPOsiiton, acIdentLike);


        return orderMaterialList;
    }

    public List<Long> selectPositionsDataForDiferentMaterials_FromOrderList() {
        System.out.println("selectPositionsDataForDiferentMaterials_Order Start");
        String acIdentLike=getAcArtNr()+"%";
        System.out.println("selectPositionsDataForDiferentMaterials_Order acOrderList"+getAcOrderList());
        System.out.println("returnCoverGuidelegth  acIdentLike:"+acIdentLike);
        String acOrderList=getAcOrderList();
        System.out.println("-------------------------------------------");
        List<Long> orderMaterialList = positionRepository.getPosDifferentMaterials_FromOrderList(acOrderList, acIdentLike);

        System.out.println("returnCoverGuidelegth  orderMaterialList:"+orderMaterialList.size());
        return orderMaterialList;
    }
    public List<PositionDTO> getPositionList(){

        return positionRepository.findOrderPositions(this.getAnIDOrder());
    }

    public float returnCoverGuidelegth() {
        String acIdentLike=getAcArtNr()+"%";
        System.out.println("-------------------------------------------");
        System.out.println("returnCoverGuidelegth  getAnIDOrder():"+getAnIDOrder());
        System.out.println("returnCoverGuidelegth  getAnIDPosition():"+getAnIDPosition());
        System.out.println("returnCoverGuidelegth  acIdentLike:"+acIdentLike);
        System.out.println("-------------------------------------------");
       // List<OrderMaterialGuideData> orderMaterialList = positionRepository.getPosForGuides_ForHero_List( getAnIDOrder(), getAnIDPosition(), acIdentLike);
        return positionRepository.getCoverGUideCorrectLegth( getAnIDOrder(), getAnIDPosition(), acIdentLike);
    }

    public String findCurrentVariable(long anIDPosition)
    {
        this.setAnIDPosition(anIDPosition);
        String acOdpVar="_odp_vod_1_vod";
        System.out.println("findCurrentVariable  acOdpVar: "+acOdpVar);
        if (isVariablePresent(acOdpVar)) {return acOdpVar;}
        acOdpVar="_odp_vo";
        System.out.println("findCurrentVariable  acOdpVar: "+acOdpVar);
        System.out.println("findCurrentVariable  isVariablePresent(acOdpVar): "+isVariablePresent(acOdpVar));
        if (isVariablePresent(acOdpVar)) {return acOdpVar;}
        acOdpVar="_odp_vod";
        System.out.println("findCurrentVariable  acOdpVar: "+acOdpVar);
        if (isVariablePresent(acOdpVar)) {return acOdpVar;}
        acOdpVar="_odp_vo_L";
        System.out.println("findCurrentVariable  acOdpVar: "+acOdpVar);
        if (isVariablePresent(acOdpVar)) {return acOdpVar;}
        acOdpVar="_odp_vo_D";
        System.out.println("findCurrentVariable  acOdpVar: "+acOdpVar);
        if (isVariablePresent(acOdpVar)) {return acOdpVar;}
        acOdpVar="_odp_dodat_cev40";
        System.out.println("findCurrentVariable  acOdpVar: "+acOdpVar);
        if (isVariablePresent(acOdpVar)) {return acOdpVar;}
        acOdpVar="_odp_dodat_cev30";
        System.out.println("findCurrentVariable  acOdpVar: "+acOdpVar);
        if (isVariablePresent(acOdpVar)) {return acOdpVar;}
        acOdpVar="_odp_dodat_cev20";
        System.out.println("findCurrentVariable  acOdpVar: "+acOdpVar);
        if (isVariablePresent(acOdpVar)) {return acOdpVar;}
        acOdpVar="_odp_dodat_cev20";
        System.out.println("findCurrentVariable  acOdpVar: "+acOdpVar);
        if (isVariablePresent(acOdpVar)) {return acOdpVar;}
        acOdpVar="_odp_vo_r";
        System.out.println("findCurrentVariable  acOdpVar: "+acOdpVar);
        if (isVariablePresent(acOdpVar)) {return acOdpVar;}
        acOdpVar="_odp_vodilo1";
        System.out.println("findCurrentVariable  acOdpVar: "+acOdpVar);
        if (isVariablePresent(acOdpVar)) {return acOdpVar;}
        return "_odp_vo";
    }

    private boolean isVariablePresent(String acOdpVar) {
        this.setAcOdpVAr(acOdpVar);
        System.out.println("CalculateProDayMaterialName  isVariablePresent :"+(this.testVariablePresence()==1));
        return (this.testVariablePresence()==1);
    }

*/
}
