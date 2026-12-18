/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.receiving.model;


import java.time.Instant;
import com.kingsrook.qbits.wms.core.enums.ReceiptStatus;
import com.kingsrook.qbits.wms.core.enums.ReceiptType;
import com.kingsrook.qbits.wms.core.model.WmsClient;
import com.kingsrook.qbits.wms.core.model.WmsWarehouse;
import com.kingsrook.qqq.backend.core.exceptions.QException;
import com.kingsrook.qqq.backend.core.model.actions.tables.query.QCriteriaOperator;
import com.kingsrook.qqq.backend.core.model.actions.tables.query.QFilterCriteria;
import com.kingsrook.qqq.backend.core.model.actions.tables.query.QQueryFilter;
import com.kingsrook.qqq.backend.core.model.data.QField;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import com.kingsrook.qqq.backend.core.model.data.QRecordEntity;
import com.kingsrook.qqq.backend.core.model.metadata.QInstance;
import com.kingsrook.qqq.backend.core.model.metadata.layout.QIcon;
import com.kingsrook.qqq.backend.core.model.metadata.producers.MetaDataCustomizerInterface;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.ChildJoin;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.ChildRecordListWidget;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.ChildTable;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.QMetaDataProducingEntity;
import com.kingsrook.qqq.backend.core.model.metadata.tables.QFieldSection;
import com.kingsrook.qqq.backend.core.model.metadata.tables.QTableMetaData;
import com.kingsrook.qqq.backend.core.model.metadata.tables.SectionFactory;
import com.kingsrook.qqq.backend.core.model.metadata.tables.Tier;


/*******************************************************************************
 ** QRecord Entity for WmsReceipt table -- represents a single receiving event,
 ** optionally linked to a purchase order.  Blind receipts have no PO reference.
 *******************************************************************************/
@QMetaDataProducingEntity(
   producePossibleValueSource = true,
   produceTableMetaData = true,
   tableMetaDataCustomizer = WmsReceipt.TableMetaDataCustomizer.class,
   childTables = {
      @ChildTable(
         childTableEntityClass = WmsReceiptLine.class,
         joinFieldName = "receiptId",
         childJoin = @ChildJoin(enabled = true),
         childRecordListWidget = @ChildRecordListWidget(label = "Receipt Lines", enabled = true, maxRows = 50))
   }
)
public class WmsReceipt extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsReceipt";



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
         String lineChildJoinName = com.kingsrook.qqq.backend.core.model.metadata.joins.QJoinMetaData.makeInferredJoinName(WmsReceipt.TABLE_NAME, WmsReceiptLine.TABLE_NAME);

         table
            .withIcon(new QIcon().withName("move_to_inbox"))
            .withRecordLabelFormat("%s")
            .withRecordLabelFields("receiptNumber")
            .withSection(new QFieldSection("identity", "Identity", new QIcon("badge"), Tier.T1,
               java.util.List.of("id", "receiptNumber", "receiptTypeId", "statusId", "purchaseOrderId")))
            .withSection(new QFieldSection("details", "Details", new QIcon("info"), Tier.T2,
               java.util.List.of("warehouseId", "clientId", "receivedBy", "receivedDate")))
            .withSection(new QFieldSection("shipping", "Shipping", new QIcon("local_shipping"), Tier.T2,
               java.util.List.of("carrierName", "trailerNumber", "sealNumber")))
            .withSection(SectionFactory.customT2("receiptLines", new QIcon("list")).withWidgetName(lineChildJoinName))
            .withSection(new QFieldSection("notes", "Notes", new QIcon("notes"), Tier.T2,
               java.util.List.of("notes")))
            .withSection(SectionFactory.defaultT3("createDate", "modifyDate"));

         // Scope purchaseOrderId choices to the selected warehouseId and clientId.
         table.getField("purchaseOrderId").withPossibleValueSourceFilter(new QQueryFilter(
            new QFilterCriteria("warehouseId", QCriteriaOperator.EQUALS, "${input.warehouseId}"),
            new QFilterCriteria("clientId", QCriteriaOperator.EQUALS, "${input.clientId}")));

         return (table);
      }
   }



   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = WmsWarehouse.TABLE_NAME)
   private Integer warehouseId;

   @QField(possibleValueSourceName = WmsClient.TABLE_NAME)
   private Integer clientId;

   @QField(possibleValueSourceName = WmsPurchaseOrder.TABLE_NAME, label = "Purchase Order")
   private Integer purchaseOrderId;

   @QField(isRequired = true, maxLength = 50)
   private String receiptNumber;

   @QField(possibleValueSourceName = ReceiptType.NAME, label = "Receipt Type")
   private Integer receiptTypeId;

   @QField(possibleValueSourceName = ReceiptStatus.NAME, label = "Status")
   private Integer statusId;

   @QField(maxLength = 100)
   private String receivedBy;

   @QField()
   private Instant receivedDate;

   @QField(maxLength = 100)
   private String carrierName;

   @QField(maxLength = 50)
   private String trailerNumber;

   @QField(maxLength = 50)
   private String sealNumber;

   @QField(maxLength = 2000)
   private String notes;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsReceipt()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsReceipt(QRecord record)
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
   public WmsReceipt withId(Integer id)
   {
      this.id = id;
      return (this);
   }

   /*******************************************************************************
    ** Return the warehouse ID.
    ******************************************************************************/
   public Integer getWarehouseId()
   {
      return (this.warehouseId);
   }

   /*******************************************************************************
    ** Set the warehouse ID.
    ******************************************************************************/
   public void setWarehouseId(Integer warehouseId)
   {
      this.warehouseId = warehouseId;
   }

   /*******************************************************************************
    ** Set the warehouse ID and return this record.
    ******************************************************************************/
   public WmsReceipt withWarehouseId(Integer warehouseId)
   {
      this.warehouseId = warehouseId;
      return (this);
   }

   /*******************************************************************************
    ** Return the client ID.
    ******************************************************************************/
   public Integer getClientId()
   {
      return (this.clientId);
   }

   /*******************************************************************************
    ** Set the client ID.
    ******************************************************************************/
   public void setClientId(Integer clientId)
   {
      this.clientId = clientId;
   }

   /*******************************************************************************
    ** Set the client ID and return this record.
    ******************************************************************************/
   public WmsReceipt withClientId(Integer clientId)
   {
      this.clientId = clientId;
      return (this);
   }

   /*******************************************************************************
    ** Return the purchase order ID.
    ******************************************************************************/
   public Integer getPurchaseOrderId()
   {
      return (this.purchaseOrderId);
   }

   /*******************************************************************************
    ** Set the purchase order ID.
    ******************************************************************************/
   public void setPurchaseOrderId(Integer purchaseOrderId)
   {
      this.purchaseOrderId = purchaseOrderId;
   }

   /*******************************************************************************
    ** Set the purchase order ID and return this record.
    ******************************************************************************/
   public WmsReceipt withPurchaseOrderId(Integer purchaseOrderId)
   {
      this.purchaseOrderId = purchaseOrderId;
      return (this);
   }

   /*******************************************************************************
    ** Return the receipt number.
    ******************************************************************************/
   public String getReceiptNumber()
   {
      return (this.receiptNumber);
   }

   /*******************************************************************************
    ** Set the receipt number.
    ******************************************************************************/
   public void setReceiptNumber(String receiptNumber)
   {
      this.receiptNumber = receiptNumber;
   }

   /*******************************************************************************
    ** Set the receipt number and return this record.
    ******************************************************************************/
   public WmsReceipt withReceiptNumber(String receiptNumber)
   {
      this.receiptNumber = receiptNumber;
      return (this);
   }

   /*******************************************************************************
    ** Return the receipt type ID.
    ******************************************************************************/
   public Integer getReceiptTypeId()
   {
      return (this.receiptTypeId);
   }

   /*******************************************************************************
    ** Set the receipt type ID.
    ******************************************************************************/
   public void setReceiptTypeId(Integer receiptTypeId)
   {
      this.receiptTypeId = receiptTypeId;
   }

   /*******************************************************************************
    ** Set the receipt type ID and return this record.
    ******************************************************************************/
   public WmsReceipt withReceiptTypeId(Integer receiptTypeId)
   {
      this.receiptTypeId = receiptTypeId;
      return (this);
   }

   /*******************************************************************************
    ** Return the status ID.
    ******************************************************************************/
   public Integer getStatusId()
   {
      return (this.statusId);
   }

   /*******************************************************************************
    ** Set the status ID.
    ******************************************************************************/
   public void setStatusId(Integer statusId)
   {
      this.statusId = statusId;
   }

   /*******************************************************************************
    ** Set the status ID and return this record.
    ******************************************************************************/
   public WmsReceipt withStatusId(Integer statusId)
   {
      this.statusId = statusId;
      return (this);
   }

   /*******************************************************************************
    ** Return the received by.
    ******************************************************************************/
   public String getReceivedBy()
   {
      return (this.receivedBy);
   }

   /*******************************************************************************
    ** Set the received by.
    ******************************************************************************/
   public void setReceivedBy(String receivedBy)
   {
      this.receivedBy = receivedBy;
   }

   /*******************************************************************************
    ** Set the received by and return this record.
    ******************************************************************************/
   public WmsReceipt withReceivedBy(String receivedBy)
   {
      this.receivedBy = receivedBy;
      return (this);
   }

   /*******************************************************************************
    ** Return the received date.
    ******************************************************************************/
   public Instant getReceivedDate()
   {
      return (this.receivedDate);
   }

   /*******************************************************************************
    ** Set the received date.
    ******************************************************************************/
   public void setReceivedDate(Instant receivedDate)
   {
      this.receivedDate = receivedDate;
   }

   /*******************************************************************************
    ** Set the received date and return this record.
    ******************************************************************************/
   public WmsReceipt withReceivedDate(Instant receivedDate)
   {
      this.receivedDate = receivedDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the carrier name.
    ******************************************************************************/
   public String getCarrierName()
   {
      return (this.carrierName);
   }

   /*******************************************************************************
    ** Set the carrier name.
    ******************************************************************************/
   public void setCarrierName(String carrierName)
   {
      this.carrierName = carrierName;
   }

   /*******************************************************************************
    ** Set the carrier name and return this record.
    ******************************************************************************/
   public WmsReceipt withCarrierName(String carrierName)
   {
      this.carrierName = carrierName;
      return (this);
   }

   /*******************************************************************************
    ** Return the trailer number.
    ******************************************************************************/
   public String getTrailerNumber()
   {
      return (this.trailerNumber);
   }

   /*******************************************************************************
    ** Set the trailer number.
    ******************************************************************************/
   public void setTrailerNumber(String trailerNumber)
   {
      this.trailerNumber = trailerNumber;
   }

   /*******************************************************************************
    ** Set the trailer number and return this record.
    ******************************************************************************/
   public WmsReceipt withTrailerNumber(String trailerNumber)
   {
      this.trailerNumber = trailerNumber;
      return (this);
   }

   /*******************************************************************************
    ** Return the seal number.
    ******************************************************************************/
   public String getSealNumber()
   {
      return (this.sealNumber);
   }

   /*******************************************************************************
    ** Set the seal number.
    ******************************************************************************/
   public void setSealNumber(String sealNumber)
   {
      this.sealNumber = sealNumber;
   }

   /*******************************************************************************
    ** Set the seal number and return this record.
    ******************************************************************************/
   public WmsReceipt withSealNumber(String sealNumber)
   {
      this.sealNumber = sealNumber;
      return (this);
   }

   /*******************************************************************************
    ** Return the notes.
    ******************************************************************************/
   public String getNotes()
   {
      return (this.notes);
   }

   /*******************************************************************************
    ** Set the notes.
    ******************************************************************************/
   public void setNotes(String notes)
   {
      this.notes = notes;
   }

   /*******************************************************************************
    ** Set the notes and return this record.
    ******************************************************************************/
   public WmsReceipt withNotes(String notes)
   {
      this.notes = notes;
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
   public WmsReceipt withCreateDate(Instant createDate)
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
   public WmsReceipt withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
