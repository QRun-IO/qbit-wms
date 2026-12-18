/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.core.model;


import java.time.Instant;
import com.kingsrook.qbits.wms.core.enums.HoldType;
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
 ** QRecord Entity for WmsInventoryHold table.
 *******************************************************************************/
@QMetaDataProducingEntity(tableMetaDataCustomizer = WmsInventoryHold.TableMetaDataCustomizer.class, producePossibleValueSource = true, produceTableMetaData = true)
public class WmsInventoryHold extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsInventoryHold";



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
         // Scope locationId choices to the selected warehouseId.
         table.getField("locationId").withPossibleValueSourceFilter(new QQueryFilter(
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

   @QField(maxLength = 50)
   private String lotNumber;

   @QField(possibleValueSourceName = WmsLocation.TABLE_NAME)
   private Integer locationId;

   @QField(possibleValueSourceName = HoldType.NAME, label = "Hold Type")
   private Integer holdTypeId;

   @QField(maxLength = 500)
   private String reason;

   @QField(maxLength = 100)
   private String placedBy;

   @QField()
   private Instant placedDate;

   @QField(maxLength = 100)
   private String releasedBy;

   @QField()
   private Instant releasedDate;

   @QField(maxLength = 20)
   private String status;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsInventoryHold()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsInventoryHold(QRecord record)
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
   public WmsInventoryHold withId(Integer id)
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
   public WmsInventoryHold withWarehouseId(Integer warehouseId)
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
   public WmsInventoryHold withClientId(Integer clientId)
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
   public WmsInventoryHold withItemId(Integer itemId)
   {
      this.itemId = itemId;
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
   public WmsInventoryHold withLotNumber(String lotNumber)
   {
      this.lotNumber = lotNumber;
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
   public WmsInventoryHold withLocationId(Integer locationId)
   {
      this.locationId = locationId;
      return (this);
   }

   /*******************************************************************************
    ** Return the hold type ID.
    ******************************************************************************/
   public Integer getHoldTypeId()
   {
      return (this.holdTypeId);
   }

   /*******************************************************************************
    ** Set the hold type ID.
    ******************************************************************************/
   public void setHoldTypeId(Integer holdTypeId)
   {
      this.holdTypeId = holdTypeId;
   }

   /*******************************************************************************
    ** Set the hold type ID and return this record.
    ******************************************************************************/
   public WmsInventoryHold withHoldTypeId(Integer holdTypeId)
   {
      this.holdTypeId = holdTypeId;
      return (this);
   }

   /*******************************************************************************
    ** Return the reason.
    ******************************************************************************/
   public String getReason()
   {
      return (this.reason);
   }

   /*******************************************************************************
    ** Set the reason.
    ******************************************************************************/
   public void setReason(String reason)
   {
      this.reason = reason;
   }

   /*******************************************************************************
    ** Set the reason and return this record.
    ******************************************************************************/
   public WmsInventoryHold withReason(String reason)
   {
      this.reason = reason;
      return (this);
   }

   /*******************************************************************************
    ** Return the placed by.
    ******************************************************************************/
   public String getPlacedBy()
   {
      return (this.placedBy);
   }

   /*******************************************************************************
    ** Set the placed by.
    ******************************************************************************/
   public void setPlacedBy(String placedBy)
   {
      this.placedBy = placedBy;
   }

   /*******************************************************************************
    ** Set the placed by and return this record.
    ******************************************************************************/
   public WmsInventoryHold withPlacedBy(String placedBy)
   {
      this.placedBy = placedBy;
      return (this);
   }

   /*******************************************************************************
    ** Return the placed date.
    ******************************************************************************/
   public Instant getPlacedDate()
   {
      return (this.placedDate);
   }

   /*******************************************************************************
    ** Set the placed date.
    ******************************************************************************/
   public void setPlacedDate(Instant placedDate)
   {
      this.placedDate = placedDate;
   }

   /*******************************************************************************
    ** Set the placed date and return this record.
    ******************************************************************************/
   public WmsInventoryHold withPlacedDate(Instant placedDate)
   {
      this.placedDate = placedDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the released by.
    ******************************************************************************/
   public String getReleasedBy()
   {
      return (this.releasedBy);
   }

   /*******************************************************************************
    ** Set the released by.
    ******************************************************************************/
   public void setReleasedBy(String releasedBy)
   {
      this.releasedBy = releasedBy;
   }

   /*******************************************************************************
    ** Set the released by and return this record.
    ******************************************************************************/
   public WmsInventoryHold withReleasedBy(String releasedBy)
   {
      this.releasedBy = releasedBy;
      return (this);
   }

   /*******************************************************************************
    ** Return the released date.
    ******************************************************************************/
   public Instant getReleasedDate()
   {
      return (this.releasedDate);
   }

   /*******************************************************************************
    ** Set the released date.
    ******************************************************************************/
   public void setReleasedDate(Instant releasedDate)
   {
      this.releasedDate = releasedDate;
   }

   /*******************************************************************************
    ** Set the released date and return this record.
    ******************************************************************************/
   public WmsInventoryHold withReleasedDate(Instant releasedDate)
   {
      this.releasedDate = releasedDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the status.
    ******************************************************************************/
   public String getStatus()
   {
      return (this.status);
   }

   /*******************************************************************************
    ** Set the status.
    ******************************************************************************/
   public void setStatus(String status)
   {
      this.status = status;
   }

   /*******************************************************************************
    ** Set the status and return this record.
    ******************************************************************************/
   public WmsInventoryHold withStatus(String status)
   {
      this.status = status;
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
   public WmsInventoryHold withCreateDate(Instant createDate)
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
   public WmsInventoryHold withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
