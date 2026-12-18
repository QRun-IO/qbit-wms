/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.fulfillment.model;


import java.time.Instant;
import com.kingsrook.qbits.wms.core.enums.AllocationStrategy;
import com.kingsrook.qbits.wms.core.model.WmsClient;
import com.kingsrook.qbits.wms.core.model.WmsItemCategory;
import com.kingsrook.qbits.wms.core.model.WmsWarehouse;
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
 ** QRecord Entity for WmsAllocationRule table -- defines rules that control
 ** how inventory is allocated to orders (strategy, zone preference, priority).
 *******************************************************************************/
@QMetaDataProducingEntity(
   produceTableMetaData = true,
   tableMetaDataCustomizer = WmsAllocationRule.TableMetaDataCustomizer.class
)
public class WmsAllocationRule extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsAllocationRule";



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
            .withIcon(new QIcon().withName("rule"))
            .withRecordLabelFormat("%s")
            .withRecordLabelFields("id")
            .withSection(new QFieldSection("identity", "Identity", new QIcon("badge"), Tier.T1,
               java.util.List.of("id", "warehouseId", "clientId", "itemCategoryId", "strategyId")))
            .withSection(new QFieldSection("details", "Details", new QIcon("info"), Tier.T2,
               java.util.List.of("zonePreference", "priority", "isActive")))
            .withSection(SectionFactory.defaultT3("createDate", "modifyDate"));

         return (table);
      }
   }



   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = WmsWarehouse.TABLE_NAME)
   private Integer warehouseId;

   @QField(possibleValueSourceName = WmsClient.TABLE_NAME)
   private Integer clientId;

   @QField(possibleValueSourceName = WmsItemCategory.TABLE_NAME, label = "Item Category")
   private Integer itemCategoryId;

   @QField(possibleValueSourceName = AllocationStrategy.NAME, label = "Strategy")
   private Integer strategyId;

   @QField(maxLength = 100)
   private String zonePreference;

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
   public WmsAllocationRule()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsAllocationRule(QRecord record)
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
   public WmsAllocationRule withId(Integer id)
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
   public WmsAllocationRule withWarehouseId(Integer warehouseId)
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
   public WmsAllocationRule withClientId(Integer clientId)
   {
      this.clientId = clientId;
      return (this);
   }

   /*******************************************************************************
    ** Return the item category ID.
    ******************************************************************************/
   public Integer getItemCategoryId()
   {
      return (this.itemCategoryId);
   }

   /*******************************************************************************
    ** Set the item category ID.
    ******************************************************************************/
   public void setItemCategoryId(Integer itemCategoryId)
   {
      this.itemCategoryId = itemCategoryId;
   }

   /*******************************************************************************
    ** Set the item category ID and return this record.
    ******************************************************************************/
   public WmsAllocationRule withItemCategoryId(Integer itemCategoryId)
   {
      this.itemCategoryId = itemCategoryId;
      return (this);
   }

   /*******************************************************************************
    ** Return the strategy ID.
    ******************************************************************************/
   public Integer getStrategyId()
   {
      return (this.strategyId);
   }

   /*******************************************************************************
    ** Set the strategy ID.
    ******************************************************************************/
   public void setStrategyId(Integer strategyId)
   {
      this.strategyId = strategyId;
   }

   /*******************************************************************************
    ** Set the strategy ID and return this record.
    ******************************************************************************/
   public WmsAllocationRule withStrategyId(Integer strategyId)
   {
      this.strategyId = strategyId;
      return (this);
   }

   /*******************************************************************************
    ** Return the zone preference.
    ******************************************************************************/
   public String getZonePreference()
   {
      return (this.zonePreference);
   }

   /*******************************************************************************
    ** Set the zone preference.
    ******************************************************************************/
   public void setZonePreference(String zonePreference)
   {
      this.zonePreference = zonePreference;
   }

   /*******************************************************************************
    ** Set the zone preference and return this record.
    ******************************************************************************/
   public WmsAllocationRule withZonePreference(String zonePreference)
   {
      this.zonePreference = zonePreference;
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
   public WmsAllocationRule withPriority(Integer priority)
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
   public WmsAllocationRule withIsActive(Boolean isActive)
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
   public WmsAllocationRule withCreateDate(Instant createDate)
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
   public WmsAllocationRule withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
