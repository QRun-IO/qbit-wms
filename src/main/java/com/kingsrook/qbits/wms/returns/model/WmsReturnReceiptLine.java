/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.returns.model;


import java.time.Instant;
import com.kingsrook.qbits.wms.core.enums.ConditionCode;
import com.kingsrook.qbits.wms.core.enums.Disposition;
import com.kingsrook.qbits.wms.core.enums.InspectionGrade;
import com.kingsrook.qbits.wms.core.model.WmsItem;
import com.kingsrook.qbits.wms.core.model.WmsLocation;
import com.kingsrook.qqq.backend.core.exceptions.QException;
import com.kingsrook.qqq.backend.core.model.data.QField;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import com.kingsrook.qqq.backend.core.model.data.QRecordEntity;
import com.kingsrook.qqq.backend.core.model.metadata.QInstance;
import com.kingsrook.qqq.backend.core.model.metadata.layout.QIcon;
import com.kingsrook.qqq.backend.core.model.metadata.producers.MetaDataCustomizerInterface;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.QMetaDataProducingEntity;
import com.kingsrook.qqq.backend.core.model.metadata.tables.QFieldSection;
import com.kingsrook.qqq.backend.core.model.metadata.tables.QTableMetaData;
import com.kingsrook.qqq.backend.core.model.metadata.tables.SectionFactory;
import com.kingsrook.qqq.backend.core.model.metadata.tables.Tier;


/*******************************************************************************
 ** QRecord Entity for WmsReturnReceiptLine table -- individual line item
 ** within a return receipt, capturing quantity received, condition, inspection
 ** grade, and disposition details.
 *******************************************************************************/
@QMetaDataProducingEntity(
   produceTableMetaData = true,
   tableMetaDataCustomizer = WmsReturnReceiptLine.TableMetaDataCustomizer.class
)
public class WmsReturnReceiptLine extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsReturnReceiptLine";



   /***************************************************************************
    **
    ***************************************************************************/
   public static class TableMetaDataCustomizer implements MetaDataCustomizerInterface<QTableMetaData>
   {
      /***************************************************************************
       **
       ***************************************************************************/
      @Override
      public QTableMetaData customizeMetaData(QInstance qInstance, QTableMetaData table) throws QException
      {
         table
            .withIcon(new QIcon().withName("fact_check"))
            .withRecordLabelFormat("%s")
            .withRecordLabelFields("id")
            .withSection(new QFieldSection("identity", "Identity", new QIcon("badge"), Tier.T1,
               java.util.List.of("id", "returnReceiptId", "returnAuthorizationLineId", "itemId", "quantityReceived")))
            .withSection(new QFieldSection("condition", "Condition", new QIcon("search"), Tier.T2,
               java.util.List.of("actualConditionId", "inspectionGradeId", "dispositionId", "dispositionLocationId")))
            .withSection(new QFieldSection("tracking", "Tracking", new QIcon("qr_code"), Tier.T2,
               java.util.List.of("lotNumber", "serialNumber")))
            .withSection(new QFieldSection("inspection", "Inspection", new QIcon("assignment"), Tier.T2,
               java.util.List.of("inspectionNotes", "inspectedBy", "inspectedDate")))
            .withSection(SectionFactory.defaultT3("createDate", "modifyDate"));

         return (table);
      }
   }



   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = WmsReturnReceipt.TABLE_NAME)
   private Integer returnReceiptId;

   @QField(possibleValueSourceName = WmsReturnAuthorizationLine.TABLE_NAME)
   private Integer returnAuthorizationLineId;

   @QField(isRequired = true, possibleValueSourceName = WmsItem.TABLE_NAME)
   private Integer itemId;

   @QField(isRequired = true)
   private Integer quantityReceived;

   @QField(possibleValueSourceName = ConditionCode.NAME, label = "Actual Condition")
   private Integer actualConditionId;

   @QField(maxLength = 50)
   private String lotNumber;

   @QField(maxLength = 100)
   private String serialNumber;

   @QField(possibleValueSourceName = InspectionGrade.NAME, label = "Inspection Grade")
   private Integer inspectionGradeId;

   @QField(possibleValueSourceName = Disposition.NAME, label = "Disposition")
   private Integer dispositionId;

   @QField(possibleValueSourceName = WmsLocation.TABLE_NAME, label = "Disposition Location")
   private Integer dispositionLocationId;

   @QField(maxLength = 2000)
   private String inspectionNotes;

   @QField(maxLength = 100)
   private String inspectedBy;

   @QField()
   private Instant inspectedDate;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsReturnReceiptLine()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsReturnReceiptLine(QRecord record)
   {
      populateFromQRecord(record);
   }



   /*******************************************************************************
    ** Return the ID.
    ******************************************************************************/
   public Integer getId()
   {
      return (this.id);
   }

   /*******************************************************************************
    ** Set the ID.
    ******************************************************************************/
   public void setId(Integer id)
   {
      this.id = id;
   }

   /*******************************************************************************
    ** Set the ID and return this record.
    ******************************************************************************/
   public WmsReturnReceiptLine withId(Integer id)
   {
      this.id = id;
      return (this);
   }

   /*******************************************************************************
    ** Return the return receipt ID.
    ******************************************************************************/
   public Integer getReturnReceiptId()
   {
      return (this.returnReceiptId);
   }

   /*******************************************************************************
    ** Set the return receipt ID.
    ******************************************************************************/
   public void setReturnReceiptId(Integer returnReceiptId)
   {
      this.returnReceiptId = returnReceiptId;
   }

   /*******************************************************************************
    ** Set the return receipt ID and return this record.
    ******************************************************************************/
   public WmsReturnReceiptLine withReturnReceiptId(Integer returnReceiptId)
   {
      this.returnReceiptId = returnReceiptId;
      return (this);
   }

   /*******************************************************************************
    ** Return the return authorization line ID.
    ******************************************************************************/
   public Integer getReturnAuthorizationLineId()
   {
      return (this.returnAuthorizationLineId);
   }

   /*******************************************************************************
    ** Set the return authorization line ID.
    ******************************************************************************/
   public void setReturnAuthorizationLineId(Integer returnAuthorizationLineId)
   {
      this.returnAuthorizationLineId = returnAuthorizationLineId;
   }

   /*******************************************************************************
    ** Set the return authorization line ID and return this record.
    ******************************************************************************/
   public WmsReturnReceiptLine withReturnAuthorizationLineId(Integer returnAuthorizationLineId)
   {
      this.returnAuthorizationLineId = returnAuthorizationLineId;
      return (this);
   }

   /*******************************************************************************
    ** Return the item ID.
    ******************************************************************************/
   public Integer getItemId()
   {
      return (this.itemId);
   }

   /*******************************************************************************
    ** Set the item ID.
    ******************************************************************************/
   public void setItemId(Integer itemId)
   {
      this.itemId = itemId;
   }

   /*******************************************************************************
    ** Set the item ID and return this record.
    ******************************************************************************/
   public WmsReturnReceiptLine withItemId(Integer itemId)
   {
      this.itemId = itemId;
      return (this);
   }

   /*******************************************************************************
    ** Return the quantity received.
    ******************************************************************************/
   public Integer getQuantityReceived()
   {
      return (this.quantityReceived);
   }

   /*******************************************************************************
    ** Set the quantity received.
    ******************************************************************************/
   public void setQuantityReceived(Integer quantityReceived)
   {
      this.quantityReceived = quantityReceived;
   }

   /*******************************************************************************
    ** Set the quantity received and return this record.
    ******************************************************************************/
   public WmsReturnReceiptLine withQuantityReceived(Integer quantityReceived)
   {
      this.quantityReceived = quantityReceived;
      return (this);
   }

   /*******************************************************************************
    ** Return the actual condition ID.
    ******************************************************************************/
   public Integer getActualConditionId()
   {
      return (this.actualConditionId);
   }

   /*******************************************************************************
    ** Set the actual condition ID.
    ******************************************************************************/
   public void setActualConditionId(Integer actualConditionId)
   {
      this.actualConditionId = actualConditionId;
   }

   /*******************************************************************************
    ** Set the actual condition ID and return this record.
    ******************************************************************************/
   public WmsReturnReceiptLine withActualConditionId(Integer actualConditionId)
   {
      this.actualConditionId = actualConditionId;
      return (this);
   }

   /*******************************************************************************
    ** Return the lot number.
    ******************************************************************************/
   public String getLotNumber()
   {
      return (this.lotNumber);
   }

   /*******************************************************************************
    ** Set the lot number.
    ******************************************************************************/
   public void setLotNumber(String lotNumber)
   {
      this.lotNumber = lotNumber;
   }

   /*******************************************************************************
    ** Set the lot number and return this record.
    ******************************************************************************/
   public WmsReturnReceiptLine withLotNumber(String lotNumber)
   {
      this.lotNumber = lotNumber;
      return (this);
   }

   /*******************************************************************************
    ** Return the serial number.
    ******************************************************************************/
   public String getSerialNumber()
   {
      return (this.serialNumber);
   }

   /*******************************************************************************
    ** Set the serial number.
    ******************************************************************************/
   public void setSerialNumber(String serialNumber)
   {
      this.serialNumber = serialNumber;
   }

   /*******************************************************************************
    ** Set the serial number and return this record.
    ******************************************************************************/
   public WmsReturnReceiptLine withSerialNumber(String serialNumber)
   {
      this.serialNumber = serialNumber;
      return (this);
   }

   /*******************************************************************************
    ** Return the inspection grade ID.
    ******************************************************************************/
   public Integer getInspectionGradeId()
   {
      return (this.inspectionGradeId);
   }

   /*******************************************************************************
    ** Set the inspection grade ID.
    ******************************************************************************/
   public void setInspectionGradeId(Integer inspectionGradeId)
   {
      this.inspectionGradeId = inspectionGradeId;
   }

   /*******************************************************************************
    ** Set the inspection grade ID and return this record.
    ******************************************************************************/
   public WmsReturnReceiptLine withInspectionGradeId(Integer inspectionGradeId)
   {
      this.inspectionGradeId = inspectionGradeId;
      return (this);
   }

   /*******************************************************************************
    ** Return the disposition ID.
    ******************************************************************************/
   public Integer getDispositionId()
   {
      return (this.dispositionId);
   }

   /*******************************************************************************
    ** Set the disposition ID.
    ******************************************************************************/
   public void setDispositionId(Integer dispositionId)
   {
      this.dispositionId = dispositionId;
   }

   /*******************************************************************************
    ** Set the disposition ID and return this record.
    ******************************************************************************/
   public WmsReturnReceiptLine withDispositionId(Integer dispositionId)
   {
      this.dispositionId = dispositionId;
      return (this);
   }

   /*******************************************************************************
    ** Return the disposition location ID.
    ******************************************************************************/
   public Integer getDispositionLocationId()
   {
      return (this.dispositionLocationId);
   }

   /*******************************************************************************
    ** Set the disposition location ID.
    ******************************************************************************/
   public void setDispositionLocationId(Integer dispositionLocationId)
   {
      this.dispositionLocationId = dispositionLocationId;
   }

   /*******************************************************************************
    ** Set the disposition location ID and return this record.
    ******************************************************************************/
   public WmsReturnReceiptLine withDispositionLocationId(Integer dispositionLocationId)
   {
      this.dispositionLocationId = dispositionLocationId;
      return (this);
   }

   /*******************************************************************************
    ** Return the inspection notes.
    ******************************************************************************/
   public String getInspectionNotes()
   {
      return (this.inspectionNotes);
   }

   /*******************************************************************************
    ** Set the inspection notes.
    ******************************************************************************/
   public void setInspectionNotes(String inspectionNotes)
   {
      this.inspectionNotes = inspectionNotes;
   }

   /*******************************************************************************
    ** Set the inspection notes and return this record.
    ******************************************************************************/
   public WmsReturnReceiptLine withInspectionNotes(String inspectionNotes)
   {
      this.inspectionNotes = inspectionNotes;
      return (this);
   }

   /*******************************************************************************
    ** Return the inspected by.
    ******************************************************************************/
   public String getInspectedBy()
   {
      return (this.inspectedBy);
   }

   /*******************************************************************************
    ** Set the inspected by.
    ******************************************************************************/
   public void setInspectedBy(String inspectedBy)
   {
      this.inspectedBy = inspectedBy;
   }

   /*******************************************************************************
    ** Set the inspected by and return this record.
    ******************************************************************************/
   public WmsReturnReceiptLine withInspectedBy(String inspectedBy)
   {
      this.inspectedBy = inspectedBy;
      return (this);
   }

   /*******************************************************************************
    ** Return the inspected date.
    ******************************************************************************/
   public Instant getInspectedDate()
   {
      return (this.inspectedDate);
   }

   /*******************************************************************************
    ** Set the inspected date.
    ******************************************************************************/
   public void setInspectedDate(Instant inspectedDate)
   {
      this.inspectedDate = inspectedDate;
   }

   /*******************************************************************************
    ** Set the inspected date and return this record.
    ******************************************************************************/
   public WmsReturnReceiptLine withInspectedDate(Instant inspectedDate)
   {
      this.inspectedDate = inspectedDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the create date.
    ******************************************************************************/
   public Instant getCreateDate()
   {
      return (this.createDate);
   }

   /*******************************************************************************
    ** Set the create date.
    ******************************************************************************/
   public void setCreateDate(Instant createDate)
   {
      this.createDate = createDate;
   }

   /*******************************************************************************
    ** Set the create date and return this record.
    ******************************************************************************/
   public WmsReturnReceiptLine withCreateDate(Instant createDate)
   {
      this.createDate = createDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the modify date.
    ******************************************************************************/
   public Instant getModifyDate()
   {
      return (this.modifyDate);
   }

   /*******************************************************************************
    ** Set the modify date.
    ******************************************************************************/
   public void setModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
   }

   /*******************************************************************************
    ** Set the modify date and return this record.
    ******************************************************************************/
   public WmsReturnReceiptLine withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
