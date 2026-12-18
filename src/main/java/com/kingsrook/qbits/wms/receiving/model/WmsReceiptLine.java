/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.receiving.model;


import java.time.Instant;
import java.time.LocalDate;
import com.kingsrook.qbits.wms.core.enums.ConditionCode;
import com.kingsrook.qbits.wms.core.enums.QcStatus;
import com.kingsrook.qbits.wms.core.enums.ReceiptStatus;
import com.kingsrook.qbits.wms.core.model.WmsItem;
import com.kingsrook.qbits.wms.core.model.WmsLicensePlate;
import com.kingsrook.qbits.wms.core.model.WmsUnitOfMeasure;
import com.kingsrook.qqq.backend.core.model.actions.tables.query.QCriteriaOperator;
import com.kingsrook.qqq.backend.core.model.actions.tables.query.QFilterCriteria;
import com.kingsrook.qqq.backend.core.model.actions.tables.query.QQueryFilter;
import com.kingsrook.qqq.backend.core.model.data.QField;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import com.kingsrook.qqq.backend.core.model.data.QRecordEntity;
import com.kingsrook.qqq.backend.core.model.metadata.QInstance;
import com.kingsrook.qqq.backend.core.model.metadata.producers.MetaDataCustomizerInterface;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.QMetaDataProducingEntity;
import com.kingsrook.qqq.backend.core.model.metadata.tables.QTableMetaData;


/*******************************************************************************
 ** QRecord Entity for WmsReceiptLine table -- individual items received on a
 ** receipt, with quantity, condition, QC status, and lot/serial tracking.
 *******************************************************************************/
@QMetaDataProducingEntity(tableMetaDataCustomizer = WmsReceiptLine.TableMetaDataCustomizer.class, produceTableMetaData = true)
public class WmsReceiptLine extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsReceiptLine";



   /*******************************************************************************
    ** Customize dependent choices after entity fields have been produced.
    *******************************************************************************/
   public static class TableMetaDataCustomizer implements MetaDataCustomizerInterface<QTableMetaData>
   {
      /***************************************************************************
       ** Restrict possible values to the current form scope.
       ***************************************************************************/
      @Override
      public QTableMetaData customizeMetaData(QInstance qInstance, QTableMetaData table)
      {
         // Scope uomId choices to the selected itemId.
         table.getField("uomId").withPossibleValueSourceFilter(new QQueryFilter(
            new QFilterCriteria("itemId", QCriteriaOperator.EQUALS, "${input.itemId}")));

         return (table);
      }
   }



   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = WmsReceipt.TABLE_NAME)
   private Integer receiptId;

   @QField(possibleValueSourceName = WmsPurchaseOrderLine.TABLE_NAME, label = "PO Line")
   private Integer purchaseOrderLineId;

   @QField(isRequired = true, possibleValueSourceName = WmsItem.TABLE_NAME)
   private Integer itemId;

   @QField(isRequired = true)
   private Integer quantityReceived;

   @QField(defaultValue = "0")
   private Integer quantityDamaged;

   @QField(defaultValue = "0")
   private Integer quantityRejected;

   @QField(possibleValueSourceName = WmsUnitOfMeasure.TABLE_NAME, label = "UOM")
   private Integer uomId;

   @QField(maxLength = 50)
   private String lotNumber;

   @QField(maxLength = 2000)
   private String serialNumbers;

   @QField()
   private LocalDate expirationDate;

   @QField()
   private LocalDate manufactureDate;

   @QField(possibleValueSourceName = ConditionCode.NAME, label = "Condition")
   private Integer conditionId;

   @QField(possibleValueSourceName = WmsLicensePlate.TABLE_NAME, label = "LPN")
   private Integer lpnId;

   @QField(possibleValueSourceName = QcStatus.NAME, defaultValue = "4", label = "QC Status")
   private Integer qcStatusId;

   @QField(possibleValueSourceName = ReceiptStatus.NAME, label = "Status")
   private Integer statusId;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsReceiptLine()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsReceiptLine(QRecord record)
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
   public WmsReceiptLine withId(Integer id)
   {
      this.id = id;
      return (this);
   }

   /*******************************************************************************
    ** Return the receipt ID.
    ******************************************************************************/
   public Integer getReceiptId()
   {
      return (this.receiptId);
   }

   /*******************************************************************************
    ** Set the receipt ID.
    ******************************************************************************/
   public void setReceiptId(Integer receiptId)
   {
      this.receiptId = receiptId;
   }

   /*******************************************************************************
    ** Set the receipt ID and return this record.
    ******************************************************************************/
   public WmsReceiptLine withReceiptId(Integer receiptId)
   {
      this.receiptId = receiptId;
      return (this);
   }

   /*******************************************************************************
    ** Return the purchase order line ID.
    ******************************************************************************/
   public Integer getPurchaseOrderLineId()
   {
      return (this.purchaseOrderLineId);
   }

   /*******************************************************************************
    ** Set the purchase order line ID.
    ******************************************************************************/
   public void setPurchaseOrderLineId(Integer purchaseOrderLineId)
   {
      this.purchaseOrderLineId = purchaseOrderLineId;
   }

   /*******************************************************************************
    ** Set the purchase order line ID and return this record.
    ******************************************************************************/
   public WmsReceiptLine withPurchaseOrderLineId(Integer purchaseOrderLineId)
   {
      this.purchaseOrderLineId = purchaseOrderLineId;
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
   public WmsReceiptLine withItemId(Integer itemId)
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
   public WmsReceiptLine withQuantityReceived(Integer quantityReceived)
   {
      this.quantityReceived = quantityReceived;
      return (this);
   }

   /*******************************************************************************
    ** Return the quantity damaged.
    ******************************************************************************/
   public Integer getQuantityDamaged()
   {
      return (this.quantityDamaged);
   }

   /*******************************************************************************
    ** Set the quantity damaged.
    ******************************************************************************/
   public void setQuantityDamaged(Integer quantityDamaged)
   {
      this.quantityDamaged = quantityDamaged;
   }

   /*******************************************************************************
    ** Set the quantity damaged and return this record.
    ******************************************************************************/
   public WmsReceiptLine withQuantityDamaged(Integer quantityDamaged)
   {
      this.quantityDamaged = quantityDamaged;
      return (this);
   }

   /*******************************************************************************
    ** Return the quantity rejected.
    ******************************************************************************/
   public Integer getQuantityRejected()
   {
      return (this.quantityRejected);
   }

   /*******************************************************************************
    ** Set the quantity rejected.
    ******************************************************************************/
   public void setQuantityRejected(Integer quantityRejected)
   {
      this.quantityRejected = quantityRejected;
   }

   /*******************************************************************************
    ** Set the quantity rejected and return this record.
    ******************************************************************************/
   public WmsReceiptLine withQuantityRejected(Integer quantityRejected)
   {
      this.quantityRejected = quantityRejected;
      return (this);
   }

   /*******************************************************************************
    ** Return the uom ID.
    ******************************************************************************/
   public Integer getUomId()
   {
      return (this.uomId);
   }

   /*******************************************************************************
    ** Set the uom ID.
    ******************************************************************************/
   public void setUomId(Integer uomId)
   {
      this.uomId = uomId;
   }

   /*******************************************************************************
    ** Set the uom ID and return this record.
    ******************************************************************************/
   public WmsReceiptLine withUomId(Integer uomId)
   {
      this.uomId = uomId;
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
   public WmsReceiptLine withLotNumber(String lotNumber)
   {
      this.lotNumber = lotNumber;
      return (this);
   }

   /*******************************************************************************
    ** Return the serial numbers.
    ******************************************************************************/
   public String getSerialNumbers()
   {
      return (this.serialNumbers);
   }

   /*******************************************************************************
    ** Set the serial numbers.
    ******************************************************************************/
   public void setSerialNumbers(String serialNumbers)
   {
      this.serialNumbers = serialNumbers;
   }

   /*******************************************************************************
    ** Set the serial numbers and return this record.
    ******************************************************************************/
   public WmsReceiptLine withSerialNumbers(String serialNumbers)
   {
      this.serialNumbers = serialNumbers;
      return (this);
   }

   /*******************************************************************************
    ** Return the expiration date.
    ******************************************************************************/
   public LocalDate getExpirationDate()
   {
      return (this.expirationDate);
   }

   /*******************************************************************************
    ** Set the expiration date.
    ******************************************************************************/
   public void setExpirationDate(LocalDate expirationDate)
   {
      this.expirationDate = expirationDate;
   }

   /*******************************************************************************
    ** Set the expiration date and return this record.
    ******************************************************************************/
   public WmsReceiptLine withExpirationDate(LocalDate expirationDate)
   {
      this.expirationDate = expirationDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the manufacture date.
    ******************************************************************************/
   public LocalDate getManufactureDate()
   {
      return (this.manufactureDate);
   }

   /*******************************************************************************
    ** Set the manufacture date.
    ******************************************************************************/
   public void setManufactureDate(LocalDate manufactureDate)
   {
      this.manufactureDate = manufactureDate;
   }

   /*******************************************************************************
    ** Set the manufacture date and return this record.
    ******************************************************************************/
   public WmsReceiptLine withManufactureDate(LocalDate manufactureDate)
   {
      this.manufactureDate = manufactureDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the condition ID.
    ******************************************************************************/
   public Integer getConditionId()
   {
      return (this.conditionId);
   }

   /*******************************************************************************
    ** Set the condition ID.
    ******************************************************************************/
   public void setConditionId(Integer conditionId)
   {
      this.conditionId = conditionId;
   }

   /*******************************************************************************
    ** Set the condition ID and return this record.
    ******************************************************************************/
   public WmsReceiptLine withConditionId(Integer conditionId)
   {
      this.conditionId = conditionId;
      return (this);
   }

   /*******************************************************************************
    ** Return the lpn ID.
    ******************************************************************************/
   public Integer getLpnId()
   {
      return (this.lpnId);
   }

   /*******************************************************************************
    ** Set the lpn ID.
    ******************************************************************************/
   public void setLpnId(Integer lpnId)
   {
      this.lpnId = lpnId;
   }

   /*******************************************************************************
    ** Set the lpn ID and return this record.
    ******************************************************************************/
   public WmsReceiptLine withLpnId(Integer lpnId)
   {
      this.lpnId = lpnId;
      return (this);
   }

   /*******************************************************************************
    ** Return the qc status ID.
    ******************************************************************************/
   public Integer getQcStatusId()
   {
      return (this.qcStatusId);
   }

   /*******************************************************************************
    ** Set the qc status ID.
    ******************************************************************************/
   public void setQcStatusId(Integer qcStatusId)
   {
      this.qcStatusId = qcStatusId;
   }

   /*******************************************************************************
    ** Set the qc status ID and return this record.
    ******************************************************************************/
   public WmsReceiptLine withQcStatusId(Integer qcStatusId)
   {
      this.qcStatusId = qcStatusId;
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
   public WmsReceiptLine withStatusId(Integer statusId)
   {
      this.statusId = statusId;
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
   public WmsReceiptLine withCreateDate(Instant createDate)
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
   public WmsReceiptLine withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
