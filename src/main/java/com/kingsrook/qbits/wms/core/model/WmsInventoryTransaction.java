/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.core.model;


import java.math.BigDecimal;
import java.time.Instant;
import com.kingsrook.qbits.wms.core.enums.TransactionType;
import com.kingsrook.qqq.backend.core.model.data.QField;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import com.kingsrook.qqq.backend.core.model.data.QRecordEntity;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.QMetaDataProducingEntity;


/*******************************************************************************
 ** QRecord Entity for WmsInventoryTransaction table (immutable ledger).
 *******************************************************************************/
@QMetaDataProducingEntity(producePossibleValueSource = true, produceTableMetaData = true)
public class WmsInventoryTransaction extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsInventoryTransaction";

   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isEditable = false, possibleValueSourceName = WmsWarehouse.TABLE_NAME)
   private Integer warehouseId;

   @QField(isEditable = false, possibleValueSourceName = WmsClient.TABLE_NAME)
   private Integer clientId;

   @QField(isEditable = false, possibleValueSourceName = WmsItem.TABLE_NAME)
   private Integer itemId;

   @QField(isEditable = false, possibleValueSourceName = TransactionType.NAME, label = "Transaction Type")
   private Integer transactionTypeId;

   @QField(isEditable = false, possibleValueSourceName = WmsLocation.TABLE_NAME, label = "From Location")
   private Integer fromLocationId;

   @QField(isEditable = false, possibleValueSourceName = WmsLocation.TABLE_NAME, label = "To Location")
   private Integer toLocationId;

   @QField(isEditable = false)
   private BigDecimal quantity;

   @QField(isEditable = false, maxLength = 50)
   private String lotNumber;

   @QField(isEditable = false, maxLength = 50)
   private String serialNumber;

   @QField(isEditable = false, possibleValueSourceName = WmsLicensePlate.TABLE_NAME)
   private Integer lpnId;

   @QField(isEditable = false, maxLength = 50)
   private String referenceType;

   @QField(isEditable = false)
   private Integer referenceId;

   @QField(isEditable = false)
   private Integer taskId;

   @QField(isEditable = false, maxLength = 100)
   private String reasonCode;

   @QField(isEditable = false, maxLength = 100)
   private String performedBy;

   @QField(isEditable = false)
   private Instant performedDate;

   @QField(isEditable = false, maxLength = 500)
   private String notes;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsInventoryTransaction()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsInventoryTransaction(QRecord record)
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
   public WmsInventoryTransaction withId(Integer id)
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
   public WmsInventoryTransaction withWarehouseId(Integer warehouseId)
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
   public WmsInventoryTransaction withClientId(Integer clientId)
   {
      this.clientId = clientId;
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
   public WmsInventoryTransaction withItemId(Integer itemId)
   {
      this.itemId = itemId;
      return (this);
   }

   /*******************************************************************************
    ** Return the transaction type ID.
    ******************************************************************************/
   public Integer getTransactionTypeId()
   {
      return (this.transactionTypeId);
   }

   /*******************************************************************************
    ** Set the transaction type ID.
    ******************************************************************************/
   public void setTransactionTypeId(Integer transactionTypeId)
   {
      this.transactionTypeId = transactionTypeId;
   }

   /*******************************************************************************
    ** Set the transaction type ID and return this record.
    ******************************************************************************/
   public WmsInventoryTransaction withTransactionTypeId(Integer transactionTypeId)
   {
      this.transactionTypeId = transactionTypeId;
      return (this);
   }

   /*******************************************************************************
    ** Return the from location ID.
    ******************************************************************************/
   public Integer getFromLocationId()
   {
      return (this.fromLocationId);
   }

   /*******************************************************************************
    ** Set the from location ID.
    ******************************************************************************/
   public void setFromLocationId(Integer fromLocationId)
   {
      this.fromLocationId = fromLocationId;
   }

   /*******************************************************************************
    ** Set the from location ID and return this record.
    ******************************************************************************/
   public WmsInventoryTransaction withFromLocationId(Integer fromLocationId)
   {
      this.fromLocationId = fromLocationId;
      return (this);
   }

   /*******************************************************************************
    ** Return the to location ID.
    ******************************************************************************/
   public Integer getToLocationId()
   {
      return (this.toLocationId);
   }

   /*******************************************************************************
    ** Set the to location ID.
    ******************************************************************************/
   public void setToLocationId(Integer toLocationId)
   {
      this.toLocationId = toLocationId;
   }

   /*******************************************************************************
    ** Set the to location ID and return this record.
    ******************************************************************************/
   public WmsInventoryTransaction withToLocationId(Integer toLocationId)
   {
      this.toLocationId = toLocationId;
      return (this);
   }

   /*******************************************************************************
    ** Return the quantity.
    ******************************************************************************/
   public BigDecimal getQuantity()
   {
      return (this.quantity);
   }

   /*******************************************************************************
    ** Set the quantity.
    ******************************************************************************/
   public void setQuantity(BigDecimal quantity)
   {
      this.quantity = quantity;
   }

   /*******************************************************************************
    ** Set the quantity and return this record.
    ******************************************************************************/
   public WmsInventoryTransaction withQuantity(BigDecimal quantity)
   {
      this.quantity = quantity;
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
   public WmsInventoryTransaction withLotNumber(String lotNumber)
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
   public WmsInventoryTransaction withSerialNumber(String serialNumber)
   {
      this.serialNumber = serialNumber;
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
   public WmsInventoryTransaction withLpnId(Integer lpnId)
   {
      this.lpnId = lpnId;
      return (this);
   }

   /*******************************************************************************
    ** Return the reference type.
    ******************************************************************************/
   public String getReferenceType()
   {
      return (this.referenceType);
   }

   /*******************************************************************************
    ** Set the reference type.
    ******************************************************************************/
   public void setReferenceType(String referenceType)
   {
      this.referenceType = referenceType;
   }

   /*******************************************************************************
    ** Set the reference type and return this record.
    ******************************************************************************/
   public WmsInventoryTransaction withReferenceType(String referenceType)
   {
      this.referenceType = referenceType;
      return (this);
   }

   /*******************************************************************************
    ** Return the reference ID.
    ******************************************************************************/
   public Integer getReferenceId()
   {
      return (this.referenceId);
   }

   /*******************************************************************************
    ** Set the reference ID.
    ******************************************************************************/
   public void setReferenceId(Integer referenceId)
   {
      this.referenceId = referenceId;
   }

   /*******************************************************************************
    ** Set the reference ID and return this record.
    ******************************************************************************/
   public WmsInventoryTransaction withReferenceId(Integer referenceId)
   {
      this.referenceId = referenceId;
      return (this);
   }

   /*******************************************************************************
    ** Return the task ID.
    ******************************************************************************/
   public Integer getTaskId()
   {
      return (this.taskId);
   }

   /*******************************************************************************
    ** Set the task ID.
    ******************************************************************************/
   public void setTaskId(Integer taskId)
   {
      this.taskId = taskId;
   }

   /*******************************************************************************
    ** Set the task ID and return this record.
    ******************************************************************************/
   public WmsInventoryTransaction withTaskId(Integer taskId)
   {
      this.taskId = taskId;
      return (this);
   }

   /*******************************************************************************
    ** Return the reason code.
    ******************************************************************************/
   public String getReasonCode()
   {
      return (this.reasonCode);
   }

   /*******************************************************************************
    ** Set the reason code.
    ******************************************************************************/
   public void setReasonCode(String reasonCode)
   {
      this.reasonCode = reasonCode;
   }

   /*******************************************************************************
    ** Set the reason code and return this record.
    ******************************************************************************/
   public WmsInventoryTransaction withReasonCode(String reasonCode)
   {
      this.reasonCode = reasonCode;
      return (this);
   }

   /*******************************************************************************
    ** Return the performed by.
    ******************************************************************************/
   public String getPerformedBy()
   {
      return (this.performedBy);
   }

   /*******************************************************************************
    ** Set the performed by.
    ******************************************************************************/
   public void setPerformedBy(String performedBy)
   {
      this.performedBy = performedBy;
   }

   /*******************************************************************************
    ** Set the performed by and return this record.
    ******************************************************************************/
   public WmsInventoryTransaction withPerformedBy(String performedBy)
   {
      this.performedBy = performedBy;
      return (this);
   }

   /*******************************************************************************
    ** Return the performed date.
    ******************************************************************************/
   public Instant getPerformedDate()
   {
      return (this.performedDate);
   }

   /*******************************************************************************
    ** Set the performed date.
    ******************************************************************************/
   public void setPerformedDate(Instant performedDate)
   {
      this.performedDate = performedDate;
   }

   /*******************************************************************************
    ** Set the performed date and return this record.
    ******************************************************************************/
   public WmsInventoryTransaction withPerformedDate(Instant performedDate)
   {
      this.performedDate = performedDate;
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
   public WmsInventoryTransaction withNotes(String notes)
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
   public WmsInventoryTransaction withCreateDate(Instant createDate)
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
   public WmsInventoryTransaction withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
