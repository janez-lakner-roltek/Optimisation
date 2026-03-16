package Service.Model.transferedData;

import lombok.Data;

@Data
public class UserSettingsData {

    boolean abAreHolesNeeded;
    boolean abAreAddedGuideExtedned;
    float AnExtensionGuideOfAddedGuide;
    int anNumberOFHoles;
    String RequestMaterialArtNr;
    String acOrder;
    String acDate;
    Long anID;
    Long OrderID;
    Long PositionID;
    Long OrderMaterialID;
    Long MaterialID;
    String OrderName;
    int Pieces;
    float X;
    String ProductNumber;
    String MaterialName;
    String MaterialColorName;
    String MaterialArtNr;
    Long PosNr;
    String PositionProduct;
    String PovezavaStranka;
    String VodiloOdrezanoPodKotom;
    float KotOdreza;
    String MaterialBase;
    String DrillingDirection;
    String DrillingType;
    String System;
    String Side;
    String AddedGuide;
    String CombinedBox;
    String CombinedType;
    int LeftGuide;
    int RightGuide;
    int FinishGuide;
    int StucCutOut;
    String Color;
    String GuideColor;
    String BoxSize;
    String CustomColor;
    String BoxLeft;
    String BoxMiddleRight;
    String BoxRight;
    String BoxMiddleLeft;
    String BiggerSubGuide;

/*
      setArtNr(getProjectData().getGuideData().getShortNameForProfile());
      setAcOrderNumber(getAcOrder());
      setAcDate(getProjectData().getDate());
      setTestWithFullXML(getProjectData().isDebugWithXMLActive());
      setTestWithDebugXML(getProjectData().isDebugWithXMLActive());
      setAnAngleSet(getProjectData().getAnAngleSet());
      setGuideData(getProjectData().getGuideData());
      setAcOrderOneOrder(getProjectData().getOneOrder());
      setDrillingDirection(getProjectData().getDrillingDirection());
      setMaterialBase(getProjectData().getMaterialBase());
      setAcFullMaterialName(getProjectData().getGuideData().getFullName());
      setAnNUmberOfDifferentGuides(getProjectData().getNumberofdifferentguides());
      setAbRandomLengthUnder100cm(getProjectData().isRandomLengthUnder100cm());
      setIsTestActive(getProjectData().isDebugWithXMLActive());
      setStucCutOut(getProjectData().isStucCutOut());
      setListOfOrders(getProjectData().getListOfOrders());
      setAcCombinedType(getProjectData().getCombinedType());
      setNumberOfHoles(getProjectData().getNumberOfHoles());
      */



}
