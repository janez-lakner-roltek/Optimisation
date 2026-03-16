package Service;

public class Optimisation {


    public void selectAllOrderTypesForOptimisation(String acArt,int num){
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
}
