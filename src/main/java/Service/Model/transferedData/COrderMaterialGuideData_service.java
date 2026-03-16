package Service.Model.transferedData;

import org.springframework.stereotype.Service;
import si.roltek.machines.dto.OrderMaterialGuideData;
import si.roltek.machines.model.HoleData;
import si.roltek.machines.service.materialsAndDefinitions.GuideDefinitions.Guide;

import java.util.List;
@Service
public class COrderMaterialGuideData_service {

    boolean abHigherThan60mm=false;
    boolean abUseLeftHoleData=false;
    String currentVariable;
    List<HoleData> HoleDataList;

    public boolean isAbUseLeftHoleData() {  return abUseLeftHoleData; }
    public void setAbUseLeftHoleData(boolean abUseLeftHoleDataLoc) {abUseLeftHoleData = abUseLeftHoleDataLoc; }
    public List<HoleData> getHoleDataList() { return HoleDataList;}
    public void setHoleDataList(List<HoleData> rigthHoleDataListLoc) {  HoleDataList = rigthHoleDataListLoc;}

    public boolean isAbHigherThan60mm() {
        return abHigherThan60mm;
    }

    public void setAbHigherThan60mm(boolean abHigherThan60mm) {
        this.abHigherThan60mm = abHigherThan60mm;
    }
    public String getCurrentVariable() {
        return currentVariable;
    }

    public void setCurrentVariable(String currentVariableLoc) {
        currentVariable = currentVariableLoc;
    }

   public COrderMaterialGuideData preparecOrderData(OrderMaterialGuideData listMaterialRec, float shortX, String acTypeOfMaterial, Guide guide)  {
        COrderMaterialGuideData cOrderMaterialGuideData=new COrderMaterialGuideData();
        cOrderMaterialGuideData.setAnBiggerSubGuide(0);
        if(listMaterialRec.getBiggerSubGuide()!=null){
            shortX=extendSubGuides(shortX,Float.valueOf(listMaterialRec.getBiggerSubGuide()),acTypeOfMaterial);
            cOrderMaterialGuideData.setAnBiggerSubGuide(SetUpExtensionsOfSubGuides(Float.valueOf(listMaterialRec.getBiggerSubGuide()), acTypeOfMaterial));
        }
        cOrderMaterialGuideData.setX(shortX);
        cOrderMaterialGuideData.setAbHigherThan60mm(abHigherThan60mm);
        cOrderMaterialGuideData.setShortX(shortX);
        cOrderMaterialGuideData.setLongX(shortX);
        cOrderMaterialGuideData.setDrillingDirection(listMaterialRec.getDrillingDirection());
        cOrderMaterialGuideData.setMaterialBase(SetUpCorrectbaseMaterial(listMaterialRec.getMaterialBase()));
        cOrderMaterialGuideData.setPieces(listMaterialRec.getPieces());
        cOrderMaterialGuideData.setKotOdreza(listMaterialRec.getKotOdreza());
        cOrderMaterialGuideData.setMaterialName(listMaterialRec.getMaterialName());
        cOrderMaterialGuideData.setMaterialArtNr(listMaterialRec.getMaterialArtNr());
        cOrderMaterialGuideData.setPosNr(listMaterialRec.getPosNr());
        cOrderMaterialGuideData.setSystem(listMaterialRec.getSystem());
        cOrderMaterialGuideData.setPositionID(listMaterialRec.getPositionID());
        cOrderMaterialGuideData.setOrderNumber(listMaterialRec.getOrderName());
        cOrderMaterialGuideData.setAcOrderName(listMaterialRec.getOrderName());
        cOrderMaterialGuideData.setPovezavaStranka(listMaterialRec.getPovezavaStranka());
        cOrderMaterialGuideData.setCurrentVariable(getCurrentVariable());
        cOrderMaterialGuideData.setCutOnBothSides(guide.isSameCutOnBothSidesSimultaneously());
        cOrderMaterialGuideData.setAbGuideHeigthAngle(guide.isGuideHeightAngle());
        cOrderMaterialGuideData.setAbGuideWidthAngle(guide.isGuideWidthAngle());
        cOrderMaterialGuideData.setGuideType(guide.getAcTypeOfGuide());
        cOrderMaterialGuideData.setAbPartlistGuideCutNeeded(!listMaterialRec.getVodiloOdrezanoPodKotom().equals("0"));
        cOrderMaterialGuideData.setGuide(guide);
        cOrderMaterialGuideData.setHoleDataList(getHoleDataList());
        cOrderMaterialGuideData.setAbCalclulateAccordingtToHoleList(isAbUseLeftHoleData());
        cOrderMaterialGuideData.setPieces(correctNumberOfPiecesEven(listMaterialRec));
        cOrderMaterialGuideData.setAddedGuide(listMaterialRec.getAddedGuide());
        cOrderMaterialGuideData.setGuideColor(listMaterialRec.getGuideColor());
        cOrderMaterialGuideData.setCustomGuideColor(listMaterialRec.getCustomColor());
        cOrderMaterialGuideData.setSestav("");
        return cOrderMaterialGuideData;
    }



    public void LogDataAddedGuide(OrderMaterialGuideData GuidesLoc, String addedGuideSize, String acTypeOfMaterial, String correctGuideSubName, float addedGuideX) {
        System.out.println(" createAddedGuideData base guide GuidesLoc.getMaterialArtNr(): "+ GuidesLoc.getMaterialArtNr());
        System.out.println(" createAddedGuideData base guide GuidesLoc.getMaterialName(): "+ GuidesLoc.getMaterialName());
        System.out.println(" createAddedGuideData addedGuideSize: "+ addedGuideSize);
        System.out.println(" createAddedGuideData GetCorrectGuideName(addedGuideSize): "+ correctGuideSubName);
        System.out.println(" createAddedGuideData acTypeOfMaterial: "+ acTypeOfMaterial);
        System.out.println(" createAddedGuideData addGuideData.getX(): "+addedGuideX);
    }

    public int  correctNumberOfPiecesEven(OrderMaterialGuideData listMaterialRec) {

        if((listMaterialRec.getLeftGuide()==1)&&(listMaterialRec.getRightGuide()==1)){
            if(listMaterialRec.getPieces()%2==0){ return listMaterialRec.getPieces()/2;}
            else {return 1;}}
        else{return listMaterialRec.getPieces();}
    }
    public  String SetUpCorrectbaseMaterial(String materialBase) {
        if (materialBase== null) return "ALU";
        if (materialBase.equals("")) return "ALU";
        return materialBase;
    }

    public  float SetUpExtensionsOfSubGuides( float biggerSubGuideSize,String acLevelOfGuideMaterial ) {
        if (acLevelOfGuideMaterial==null) return 0.0F;
        if (acLevelOfGuideMaterial.equals("sub")) return biggerSubGuideSize;
        return 0.0F;
    }
    public  float extendSubGuides( float shortX,float biggerSubGuideSize,String acLevelOfGuideMaterial ) {
        if (acLevelOfGuideMaterial==null) return shortX;
        //if (acLevelOfGuideMaterial.equals("sub")) return shortX+biggerSubGuideSize;
        return shortX;
    }
}
