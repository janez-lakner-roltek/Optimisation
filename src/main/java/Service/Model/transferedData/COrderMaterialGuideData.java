package Service.Model.transferedData;

import si.roltek.machines.model.HoleData;
import si.roltek.machines.service.materialsAndDefinitions.GuideDefinitions.Guide;

import java.util.List;

public class COrderMaterialGuideData {

  //data collected from database of orderposition
    boolean CutOnBothSides=false;

    public String getSestav() {    return Sestav;  }

    public void setSestav(String sestav) {     Sestav = sestav;  }


    String Sestav;
    Long PositionID;
    Long OrderMaterialID;
    String currentVariable;
    String orderNumber;
    Long MaterialID;
    int Pieces;
    int anBoxSize;
    long ID;
    float X;
    float LongX;
    float ShortX;
    String acOrderName;
    String MaterialName;
    String MaterialArtNr;
    Long PosNr;
    String PositionProduct;
    String PovezavaStranka;
    String VodiloOdrezanoPodKotom;
    float KotOdreza;
    String MaterialBase;
    String DrillingDirection;
    String System;
    String Side; //left(L), right(R),middle(M)<- also double
    Guide guide;
    String GuideType; //single/double
    boolean abGuideClosure=false;
    boolean abCutOnBothSides=false;
    boolean abGuideWidthAngle=false;
    boolean abGuideHeigthAngle=false;
    boolean abGuideCutNeeded=false;
    boolean abUseLeftHoleData=false;
    List<HoleData> LeftHoleDataList;
    boolean abCalclulateAccordingtToHoleList;
    boolean stucCutOut=false;
    int anFinishGuide;
    int anBoxLeft;
    int anBoxRight;
    int anBoxMiddleRight;
    int anBoxMiddleLeft;
    String acProductID;
    String AddedGuide;
    String GuideColor;
    String CustomGuideColor;
    float anBiggerSubGuide=0.0F;
     List<HoleData>  HoleDataList;
  float anConnectionHolePosition=0.0F;
  boolean abHigherThan60mm=false;

  public boolean isAbHigherThan60mm() {
    return abHigherThan60mm;
  }

  public void setAbHigherThan60mm(boolean abHigherThan60mm) {
    this.abHigherThan60mm = abHigherThan60mm;
  }

  public List<HoleData> getHoleDataList() { return HoleDataList;}
    public void setHoleDataList(List<HoleData> rigthHoleDataListLoc) {  HoleDataList = rigthHoleDataListLoc;}
    public String getGuideColor() {      return GuideColor;  }
    public void setGuideColor(String guideColor) {     GuideColor = guideColor; }
    public String getCustomGuideColor() {    return CustomGuideColor;  }
    public void setCustomGuideColor(String customGuideColor) {   CustomGuideColor = customGuideColor; }

    public void setAcProductID(String acProductID) {  this.acProductID = acProductID; }
    public String getAddedGuide(){return AddedGuide;}
    public void setAddedGuide(String AddedGuideLocal){AddedGuide=AddedGuideLocal;}
    public int getFinishGuide(){
        return anFinishGuide;
    };
    public void  setFinishGuide(int FinishGuideLoc){
        anFinishGuide=FinishGuideLoc;
    }
    public void setStucCutOut(boolean stucCutOutNew) {   stucCutOut = stucCutOutNew; }
    public boolean isStucCutOut() { return stucCutOut;  }
    public String getAcProductID() { return acProductID; }
    public void setLeftHoleDataList(List<HoleData> leftHoleDataListLoc) { LeftHoleDataList = leftHoleDataListLoc;}

    public boolean isAbCalclulateAccordingtToHoleList() {  return abCalclulateAccordingtToHoleList;}

    public void setAbCalclulateAccordingtToHoleList(boolean abCalclulateAccordingtToHoleListLoc) { abCalclulateAccordingtToHoleList = abCalclulateAccordingtToHoleListLoc;  }

    public boolean isAbGuideCutNeeded() {  return abGuideCutNeeded; }

    public void setAbGuideCutNeeded(boolean abGuideCutNeededLoc) {  abGuideCutNeeded = abGuideCutNeededLoc;}

    public Guide getGuide() {  return guide; }

    public void setGuide(Guide guideLoc) { guide = guideLoc; }

    public String getAcOrderName() {
        return acOrderName;
    }

    public void setAcOrderName(String acOrderNameLoc) {
        acOrderName = acOrderNameLoc;
    }

    public float getLongX() {        return LongX;  }

    public void setLongX(float longX) {    LongX = longX; }

    public float getShortX() {   return ShortX; }

    public void setShortX(float shortXLoc) {     ShortX = shortXLoc; }

    public String getGuideType() {  return GuideType; }

    public void setGuideType(String guideTypeLoc) { GuideType = guideTypeLoc;}

    public boolean isAbGuideClosure() {  return abGuideClosure;  }

    public void setAbGuideClosure(boolean abGuideClosureLoc) { abGuideClosure = abGuideClosureLoc;}
    public long getID() { return ID; }

    public void setID(long IDLoc) { ID = IDLoc;}
    public boolean isAbCutOnBothSides() { return abCutOnBothSides;}

    public void setAbCutOnBothSides(boolean abCutOnBothSidesLoc) {  abCutOnBothSides = abCutOnBothSidesLoc;}

    public boolean isAbGuideWidthAngle() { return abGuideWidthAngle;}

    public void setAbGuideWidthAngle(boolean abGuideWidthAngleLoc) { abGuideWidthAngle = abGuideWidthAngleLoc;}

    public boolean isAbGuideHeigthAngle() {  return abGuideHeigthAngle;}

    public void setAbGuideHeigthAngle(boolean abGuideHeigthAngleLoc) { abGuideHeigthAngle = abGuideHeigthAngleLoc;}
    public boolean isCutOnBothSides() { return CutOnBothSides; }

    public void setCutOnBothSides(boolean cutOnBothSidesLoc) {CutOnBothSides = cutOnBothSidesLoc; }
    public String getCurrentVariable() {
        return currentVariable;
    }

    public void setCurrentVariable(String currentVariableLoc) {
         currentVariable = currentVariableLoc;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumberLoc) {
        orderNumber = orderNumberLoc;
    }

    public Long getPositionID() {
        return PositionID;
    }

    public void setPositionID(Long positionIDLoc) {
        PositionID = positionIDLoc;
    }

    public Long getOrderMaterialID() {
        return OrderMaterialID;
    }

    public void setOrderMaterialID(Long orderMaterialIDLoc) {
        OrderMaterialID = orderMaterialIDLoc;
    }

    public Long getMaterialID() {
        return MaterialID;
    }

    public void setMaterialID(Long materialIDLoc) {
        MaterialID = materialIDLoc;
    }

    public int getPieces() {
        return Pieces;
    }

    public void setPieces(int piecesLoc) {
        Pieces = piecesLoc;
    }

    public float getX() {
        return X;
    }

    public void setX(float x) {
        X = x;
    }

    public String getMaterialName() {
        return MaterialName;
    }

    public void setMaterialName(String materialNameLoc) {
        MaterialName = materialNameLoc;
    }

    public String getMaterialArtNr() {
        return MaterialArtNr;
    }

    public void setMaterialArtNr(String materialArtNrLoc) {
        MaterialArtNr = materialArtNrLoc;
    }

    public Long getPosNr() {
        return PosNr;
    }

    public void setPosNr(Long posNrLoc) {
        PosNr = posNrLoc;
    }

    public String getPositionProduct() {
        return PositionProduct;
    }

    public void setPositionProduct(String positionProductLoc) {
        PositionProduct = positionProductLoc;
    }

    public String getPovezavaStranka() {
        return PovezavaStranka;
    }

    public void setPovezavaStranka(String povezavaStrankaLoc) {
        PovezavaStranka = povezavaStrankaLoc;
    }

    public String getVodiloOdrezanoPodKotom() {
        return VodiloOdrezanoPodKotom;
    }

    public void setVodiloOdrezanoPodKotom(String vodiloOdrezanoPodKotomLoc) {  VodiloOdrezanoPodKotom = vodiloOdrezanoPodKotomLoc;  }

    public float getKotOdreza() {
        return KotOdreza;
    }

    public void setKotOdreza(float kotOdrezaLoc) {
        KotOdreza = kotOdrezaLoc;
    }

    public String getMaterialBase() {
        return MaterialBase;
    }

    public void setMaterialBase(String materialBaseLoc) {
        MaterialBase = materialBaseLoc;
    }

    public String getDrillingDirection() {  return DrillingDirection; }

    public void setDrillingDirection(String drillingDirectionLoc) {
        DrillingDirection = drillingDirectionLoc;
    }

    public String getSystem() {
        return System;
    }

    public void setSystem(String systemLoc) {
        System = systemLoc;
    }

    public String getSide() {
        return Side;
    }

    public void setSide(String sideLoc) { Side = sideLoc;}

    public boolean isAbPartlistGuideCutNeeded(){return abGuideCutNeeded;};
    public void setAbPartlistGuideCutNeeded(boolean abGuideCutNeededLocal) { abGuideCutNeeded=abGuideCutNeededLocal; }


    public int getAnBoxSize() {
        return anBoxSize;
    }
    public void setAnBoxSize(int anBoxSizeLoc) {
      anBoxSize = anBoxSizeLoc;
    }

    public void setAnBoxLeft(int anBoxLeftLoc) {
         anBoxLeft = anBoxLeftLoc;
    }

    public void setAnBoxRight(int anBoxRighteLoc) {
        anBoxRight=anBoxRighteLoc;
    }

    public void setAnBoxMiddleRight(int anBoxMiddleRightLoc) {
        anBoxMiddleRight=anBoxMiddleRightLoc;
    }

    public void setAnBoxMiddleLeft(int anBoxMiddleLeftLoc) {
        anBoxMiddleLeft=anBoxMiddleLeftLoc;
    }
    public int getAnBoxLeft() {
        return anBoxLeft ;
    }

    public int getAnBoxRight() {
        return anBoxRight ;
    }

    public int getAnBoxMiddleRight() {
        return anBoxMiddleRight ;
    }

    public int getAnBoxMiddleLeft() {
        return  anBoxMiddleLeft ;
    }

    public float getAnBiggerSubGuide() { return anBiggerSubGuide; }


  public void setAnBiggerSubGuide(float anBiggerSubGuideLoc) {  anBiggerSubGuide=anBiggerSubGuideLoc; }
  float anDiff=0.0F;
  public void setDiffInLen(float anDiffLoc) {
      anDiff = anDiffLoc;
    }
  public float getDiffInLen() {
    return anDiff ;
  }

  public void setConnectionHolePostion(float anConnectionHolePositionLoc) {

    anConnectionHolePositionLoc=anConnectionHolePosition;
  }
  public float  getConnectionHolePostion() {
    return anConnectionHolePosition;
  }
}

