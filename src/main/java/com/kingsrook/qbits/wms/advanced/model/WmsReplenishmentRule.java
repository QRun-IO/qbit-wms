/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.advanced.model;


import java.time.Instant;
import com.kingsrook.qbits.wms.core.model.WmsItem;
import com.kingsrook.qbits.wms.core.model.WmsLocation;
import com.kingsrook.qbits.wms.core.model.WmsWarehouse;
import com.kingsrook.qbits.wms.core.model.WmsZone;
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
 ** QRecord Entity for WmsReplenishmentRule table -- defines the min/max
 ** thresholds for automatic replenishment of pick face locations from bulk
 ** storage zones.
 *******************************************************************************/
@QMetaDataProducingEntity(
   producePossibleValueSource = true,
   produceTableMetaData = true,
   tableMetaDataCustomizer = WmsReplenishmentRule.TableMetaDataCustomizer.class
)
public class WmsReplenishmentRule extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsReplenishmentRule";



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
            .withIcon(new QIcon().withName("autorenew"))
            .withRecordLabelFormat("Rule %s")
            .withRecordLabelFields("id")
            .withSection(new QFieldSection("identity", "Identity", new QIcon("badge"), Tier.T1,
               java.util.List.of("id", "warehouseId", "itemId", "pickLocationId", "isActive")))
            .withSection(new QFieldSection("thresholds", "Thresholds", new QIcon("tune"), Tier.T2,
               java.util.List.of("minQuantity", "maxQuantity", "replenishmentUom", "priority")))
            .withSection(new QFieldSection("source", "Source", new QIcon("source"), Tier.T2,
               java.util.List.of("sourceZoneId")))
            .withSection(SectionFactory.defaultT3("createDate", "modifyDate"));

         // Scope pickLocationId choices to the selected warehouseId.
         table.getField("pickLocationId").withPossibleValueSourceFilter(new QQueryFilter(
            new QFilterCriteria("warehouseId", QCriteriaOperator.EQUALS, "${input.warehouseId}")));

         // Scope sourceZoneId choices to the selected warehouseId.
         table.getField("sourceZoneId").withPossibleValueSourceFilter(new QQueryFilter(
            new QFilterCriteria("warehouseId", QCriteriaOperator.EQUALS, "${input.warehouseId}")));

         return (table);
      }
   }



   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = WmsWarehouse.TABLE_NAME)
   private Integer warehouseId;

   @QField(isRequired = true, possibleValueSourceName = WmsItem.TABLE_NAME)
   private Integer itemId;

   @QField(isRequired = true, possibleValueSourceName = WmsLocation.TABLE_NAME)
   private Integer pickLocationId;

   @QField(isRequired = true)
   private Integer minQuantity;

   @QField(isRequired = true)
   private Integer maxQuantity;

   @QField(maxLength = 20)
   private String replenishmentUom;

   @QField(possibleValueSourceName = WmsZone.TABLE_NAME)
   private Integer sourceZoneId;

   @QField()
   private Integer priority;

   @QField()
   private Boolean isActive;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsReplenishmentRule()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsReplenishmentRule(QRecord record)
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
   public WmsReplenishmentRule withId(Integer id)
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
   public WmsReplenishmentRule withWarehouseId(Integer warehouseId)
   {
      this.warehouseId = warehouseId;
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
   public WmsReplenishmentRule withItemId(Integer itemId)
   {
      this.itemId = itemId;
      return (this);
   }

   /*******************************************************************************
    ** Return the pick location ID.
    ******************************************************************************/
   public Integer getPickLocationId()
   {
      return (this.pickLocationId);
   }

   /*******************************************************************************
    ** Set the pick location ID.
    ******************************************************************************/
   public void setPickLocationId(Integer pickLocationId)
   {
      this.pickLocationId = pickLocationId;
   }

   /*******************************************************************************
    ** Set the pick location ID and return this record.
    ******************************************************************************/
   public WmsReplenishmentRule withPickLocationId(Integer pickLocationId)
   {
      this.pickLocationId = pickLocationId;
      return (this);
   }

   /*******************************************************************************
    ** Return the min quantity.
    ******************************************************************************/
   public Integer getMinQuantity()
   {
      return (this.minQuantity);
   }

   /*******************************************************************************
    ** Set the min quantity.
    ******************************************************************************/
   public void setMinQuantity(Integer minQuantity)
   {
      this.minQuantity = minQuantity;
   }

   /*******************************************************************************
    ** Set the min quantity and return this record.
    ******************************************************************************/
   public WmsReplenishmentRule withMinQuantity(Integer minQuantity)
   {
      this.minQuantity = minQuantity;
      return (this);
   }

   /*******************************************************************************
    ** Return the max quantity.
    ******************************************************************************/
   public Integer getMaxQuantity()
   {
      return (this.maxQuantity);
   }

   /*******************************************************************************
    ** Set the max quantity.
    ******************************************************************************/
   public void setMaxQuantity(Integer maxQuantity)
   {
      this.maxQuantity = maxQuantity;
   }

   /*******************************************************************************
    ** Set the max quantity and return this record.
    ******************************************************************************/
   public WmsReplenishmentRule withMaxQuantity(Integer maxQuantity)
   {
      this.maxQuantity = maxQuantity;
      return (this);
   }

   /*******************************************************************************
    ** Return the replenishment uom.
    ******************************************************************************/
   public String getReplenishmentUom()
   {
      return (this.replenishmentUom);
   }

   /*******************************************************************************
    ** Set the replenishment uom.
    ******************************************************************************/
   public void setReplenishmentUom(String replenishmentUom)
   {
      this.replenishmentUom = replenishmentUom;
   }

   /*******************************************************************************
    ** Set the replenishment uom and return this record.
    ******************************************************************************/
   public WmsReplenishmentRule withReplenishmentUom(String replenishmentUom)
   {
      this.replenishmentUom = replenishmentUom;
      return (this);
   }

   /*******************************************************************************
    ** Return the source zone ID.
    ******************************************************************************/
   public Integer getSourceZoneId()
   {
      return (this.sourceZoneId);
   }

   /*******************************************************************************
    ** Set the source zone ID.
    ******************************************************************************/
   public void setSourceZoneId(Integer sourceZoneId)
   {
      this.sourceZoneId = sourceZoneId;
   }

   /*******************************************************************************
    ** Set the source zone ID and return this record.
    ******************************************************************************/
   public WmsReplenishmentRule withSourceZoneId(Integer sourceZoneId)
   {
      this.sourceZoneId = sourceZoneId;
      return (this);
   }

   /*******************************************************************************
    ** Return the priority.
    ******************************************************************************/
   public Integer getPriority()
   {
      return (this.priority);
   }

   /*******************************************************************************
    ** Set the priority.
    ******************************************************************************/
   public void setPriority(Integer priority)
   {
      this.priority = priority;
   }

   /*******************************************************************************
    ** Set the priority and return this record.
    ******************************************************************************/
   public WmsReplenishmentRule withPriority(Integer priority)
   {
      this.priority = priority;
      return (this);
   }

   /*******************************************************************************
    ** Return the is active.
    ******************************************************************************/
   public Boolean getIsActive()
   {
      return (this.isActive);
   }

   /*******************************************************************************
    ** Set the is active.
    ******************************************************************************/
   public void setIsActive(Boolean isActive)
   {
      this.isActive = isActive;
   }

   /*******************************************************************************
    ** Set the is active and return this record.
    ******************************************************************************/
   public WmsReplenishmentRule withIsActive(Boolean isActive)
   {
      this.isActive = isActive;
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
   public WmsReplenishmentRule withCreateDate(Instant createDate)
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
   public WmsReplenishmentRule withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
