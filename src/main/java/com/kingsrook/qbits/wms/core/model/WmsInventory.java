/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.core.model;


import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import com.kingsrook.qbits.wms.core.enums.InventoryStatus;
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
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.QMetaDataProducingEntity;
import com.kingsrook.qqq.backend.core.model.metadata.tables.QFieldSection;
import com.kingsrook.qqq.backend.core.model.metadata.tables.QTableMetaData;
import com.kingsrook.qqq.backend.core.model.metadata.tables.SectionFactory;
import com.kingsrook.qqq.backend.core.model.metadata.tables.Tier;


/*******************************************************************************
 ** QRecord Entity for WmsInventory table.
 *******************************************************************************/
@QMetaDataProducingEntity(
   producePossibleValueSource = true,
   produceTableMetaData = true,
   tableMetaDataCustomizer = WmsInventory.TableMetaDataCustomizer.class
)
public class WmsInventory extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsInventory";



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
            .withIcon(new QIcon().withName("inventory"))
            .withRecordLabelFormat("%s")
            .withRecordLabelFields("id")
            .withSection(SectionFactory.defaultT1("id", "warehouseId", "clientId", "itemId", "locationId", "inventoryStatusId"))
            .withSection(new QFieldSection("quantities", "Quantities", new QIcon("calculate"), Tier.T2,
               java.util.List.of("quantityOnHand", "quantityAllocated", "quantityAvailable", "quantityOnHold")))
            .withSection(new QFieldSection("tracking", "Tracking", new QIcon("track_changes"), Tier.T2,
               java.util.List.of("lotNumber", "serialNumber", "expirationDate", "manufactureDate", "lpnId")))
            .withSection(new QFieldSection("receiving", "Receiving", new QIcon("local_shipping"), Tier.T2,
               java.util.List.of("receiptId", "receivedDate", "costPerUnit")))
            .withSection(new QFieldSection("audit", "Audit", new QIcon("fact_check"), Tier.T2,
               java.util.List.of("holdReason", "lastCountDate")))
            .withSection(SectionFactory.defaultT3("createDate", "modifyDate"));

         // Scope locationId choices to the selected warehouseId.
         table.getField("locationId").withPossibleValueSourceFilter(new QQueryFilter(
            new QFilterCriteria("warehouseId", QCriteriaOperator.EQUALS, "${input.warehouseId}")));

         // Scope lpnId choices to the selected warehouseId.
         table.getField("lpnId").withPossibleValueSourceFilter(new QQueryFilter(
            new QFilterCriteria("warehouseId", QCriteriaOperator.EQUALS, "${input.warehouseId}")));

         // Scope itemId choices to the selected clientId.
         table.getField("itemId").withPossibleValueSourceFilter(new QQueryFilter(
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

   @QField(isRequired = true, possibleValueSourceName = WmsItem.TABLE_NAME)
   private Integer itemId;

   @QField(isRequired = true, possibleValueSourceName = WmsLocation.TABLE_NAME)
   private Integer locationId;

   @QField(maxLength = 50)
   private String lotNumber;

   @QField(maxLength = 50)
   private String serialNumber;

   @QField()
   private LocalDate expirationDate;

   @QField()
   private LocalDate manufactureDate;

   @QField(possibleValueSourceName = WmsLicensePlate.TABLE_NAME)
   private Integer lpnId;

   @QField(isRequired = true)
   private BigDecimal quantityOnHand;

   @QField()
   private BigDecimal quantityAllocated;

   @QField()
   private BigDecimal quantityAvailable;

   @QField()
   private BigDecimal quantityOnHold;

   @QField(possibleValueSourceName = InventoryStatus.NAME, label = "Inventory Status")
   private Integer inventoryStatusId;

   @QField(maxLength = 250)
   private String holdReason;

   @QField()
   private Integer receiptId;

   @QField()
   private Instant receivedDate;

   @QField()
   private Instant lastCountDate;

   @QField()
   private BigDecimal costPerUnit;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsInventory()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsInventory(QRecord record)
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
   public WmsInventory withId(Integer id)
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
   public WmsInventory withWarehouseId(Integer warehouseId)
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
   public WmsInventory withClientId(Integer clientId)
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
   public WmsInventory withItemId(Integer itemId)
   {
      this.itemId = itemId;
      return (this);
   }

   /*******************************************************************************
    ** Return the location ID.
    ******************************************************************************/
   public Integer getLocationId()
   {
      return (this.locationId);
   }

   /*******************************************************************************
    ** Set the location ID.
    ******************************************************************************/
   public void setLocationId(Integer locationId)
   {
      this.locationId = locationId;
   }

   /*******************************************************************************
    ** Set the location ID and return this record.
    ******************************************************************************/
   public WmsInventory withLocationId(Integer locationId)
   {
      this.locationId = locationId;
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
   public WmsInventory withLotNumber(String lotNumber)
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
   public WmsInventory withSerialNumber(String serialNumber)
   {
      this.serialNumber = serialNumber;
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
   public WmsInventory withExpirationDate(LocalDate expirationDate)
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
   public WmsInventory withManufactureDate(LocalDate manufactureDate)
   {
      this.manufactureDate = manufactureDate;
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
   public WmsInventory withLpnId(Integer lpnId)
   {
      this.lpnId = lpnId;
      return (this);
   }

   /*******************************************************************************
    ** Return the quantity on hand.
    ******************************************************************************/
   public BigDecimal getQuantityOnHand()
   {
      return (this.quantityOnHand);
   }

   /*******************************************************************************
    ** Set the quantity on hand.
    ******************************************************************************/
   public void setQuantityOnHand(BigDecimal quantityOnHand)
   {
      this.quantityOnHand = quantityOnHand;
   }

   /*******************************************************************************
    ** Set the quantity on hand and return this record.
    ******************************************************************************/
   public WmsInventory withQuantityOnHand(BigDecimal quantityOnHand)
   {
      this.quantityOnHand = quantityOnHand;
      return (this);
   }

   /*******************************************************************************
    ** Return the quantity allocated.
    ******************************************************************************/
   public BigDecimal getQuantityAllocated()
   {
      return (this.quantityAllocated);
   }

   /*******************************************************************************
    ** Set the quantity allocated.
    ******************************************************************************/
   public void setQuantityAllocated(BigDecimal quantityAllocated)
   {
      this.quantityAllocated = quantityAllocated;
   }

   /*******************************************************************************
    ** Set the quantity allocated and return this record.
    ******************************************************************************/
   public WmsInventory withQuantityAllocated(BigDecimal quantityAllocated)
   {
      this.quantityAllocated = quantityAllocated;
      return (this);
   }

   /*******************************************************************************
    ** Return the quantity available.
    ******************************************************************************/
   public BigDecimal getQuantityAvailable()
   {
      return (this.quantityAvailable);
   }

   /*******************************************************************************
    ** Set the quantity available.
    ******************************************************************************/
   public void setQuantityAvailable(BigDecimal quantityAvailable)
   {
      this.quantityAvailable = quantityAvailable;
   }

   /*******************************************************************************
    ** Set the quantity available and return this record.
    ******************************************************************************/
   public WmsInventory withQuantityAvailable(BigDecimal quantityAvailable)
   {
      this.quantityAvailable = quantityAvailable;
      return (this);
   }

   /*******************************************************************************
    ** Return the quantity on hold.
    ******************************************************************************/
   public BigDecimal getQuantityOnHold()
   {
      return (this.quantityOnHold);
   }

   /*******************************************************************************
    ** Set the quantity on hold.
    ******************************************************************************/
   public void setQuantityOnHold(BigDecimal quantityOnHold)
   {
      this.quantityOnHold = quantityOnHold;
   }

   /*******************************************************************************
    ** Set the quantity on hold and return this record.
    ******************************************************************************/
   public WmsInventory withQuantityOnHold(BigDecimal quantityOnHold)
   {
      this.quantityOnHold = quantityOnHold;
      return (this);
   }

   /*******************************************************************************
    ** Return the inventory status ID.
    ******************************************************************************/
   public Integer getInventoryStatusId()
   {
      return (this.inventoryStatusId);
   }

   /*******************************************************************************
    ** Set the inventory status ID.
    ******************************************************************************/
   public void setInventoryStatusId(Integer inventoryStatusId)
   {
      this.inventoryStatusId = inventoryStatusId;
   }

   /*******************************************************************************
    ** Set the inventory status ID and return this record.
    ******************************************************************************/
   public WmsInventory withInventoryStatusId(Integer inventoryStatusId)
   {
      this.inventoryStatusId = inventoryStatusId;
      return (this);
   }

   /*******************************************************************************
    ** Return the hold reason.
    ******************************************************************************/
   public String getHoldReason()
   {
      return (this.holdReason);
   }

   /*******************************************************************************
    ** Set the hold reason.
    ******************************************************************************/
   public void setHoldReason(String holdReason)
   {
      this.holdReason = holdReason;
   }

   /*******************************************************************************
    ** Set the hold reason and return this record.
    ******************************************************************************/
   public WmsInventory withHoldReason(String holdReason)
   {
      this.holdReason = holdReason;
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
   public WmsInventory withReceiptId(Integer receiptId)
   {
      this.receiptId = receiptId;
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
   public WmsInventory withReceivedDate(Instant receivedDate)
   {
      this.receivedDate = receivedDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the last count date.
    ******************************************************************************/
   public Instant getLastCountDate()
   {
      return (this.lastCountDate);
   }

   /*******************************************************************************
    ** Set the last count date.
    ******************************************************************************/
   public void setLastCountDate(Instant lastCountDate)
   {
      this.lastCountDate = lastCountDate;
   }

   /*******************************************************************************
    ** Set the last count date and return this record.
    ******************************************************************************/
   public WmsInventory withLastCountDate(Instant lastCountDate)
   {
      this.lastCountDate = lastCountDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the cost per unit.
    ******************************************************************************/
   public BigDecimal getCostPerUnit()
   {
      return (this.costPerUnit);
   }

   /*******************************************************************************
    ** Set the cost per unit.
    ******************************************************************************/
   public void setCostPerUnit(BigDecimal costPerUnit)
   {
      this.costPerUnit = costPerUnit;
   }

   /*******************************************************************************
    ** Set the cost per unit and return this record.
    ******************************************************************************/
   public WmsInventory withCostPerUnit(BigDecimal costPerUnit)
   {
      this.costPerUnit = costPerUnit;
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
   public WmsInventory withCreateDate(Instant createDate)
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
   public WmsInventory withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
