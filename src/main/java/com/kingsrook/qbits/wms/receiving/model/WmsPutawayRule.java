/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.receiving.model;


import java.time.Instant;
import com.kingsrook.qbits.wms.core.enums.StorageRequirements;
import com.kingsrook.qbits.wms.core.enums.VelocityClass;
import com.kingsrook.qbits.wms.core.enums.ZoneType;
import com.kingsrook.qbits.wms.core.model.WmsClient;
import com.kingsrook.qbits.wms.core.model.WmsItemCategory;
import com.kingsrook.qbits.wms.core.model.WmsWarehouse;
import com.kingsrook.qbits.wms.core.model.WmsZone;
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
 ** QRecord Entity for WmsPutawayRule table -- configurable rules that determine
 ** the target zone for putaway tasks based on item attributes such as zone type,
 ** category, velocity class, and storage requirements.
 *******************************************************************************/
@QMetaDataProducingEntity(tableMetaDataCustomizer = WmsPutawayRule.TableMetaDataCustomizer.class, produceTableMetaData = true)
public class WmsPutawayRule extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsPutawayRule";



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
         // Scope targetZoneId choices to the selected warehouseId.
         table.getField("targetZoneId").withPossibleValueSourceFilter(new QQueryFilter(
            new QFilterCriteria("warehouseId", QCriteriaOperator.EQUALS, "${input.warehouseId}")));

         return (table);
      }
   }



   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = WmsWarehouse.TABLE_NAME)
   private Integer warehouseId;

   @QField(possibleValueSourceName = WmsClient.TABLE_NAME)
   private Integer clientId;

   @QField(isRequired = true, maxLength = 100)
   private String ruleName;

   @QField(defaultValue = "5")
   private Integer priority;

   @QField(possibleValueSourceName = ZoneType.NAME, label = "Zone Type Match")
   private Integer zoneTypeMatch;

   @QField(possibleValueSourceName = WmsItemCategory.TABLE_NAME, label = "Item Category Match")
   private Integer itemCategoryMatch;

   @QField(possibleValueSourceName = VelocityClass.NAME, label = "Velocity Class Match")
   private Integer velocityClassMatch;

   @QField(possibleValueSourceName = StorageRequirements.NAME, label = "Storage Requirements Match")
   private Integer storageRequirementsMatch;

   @QField(isRequired = true, possibleValueSourceName = WmsZone.TABLE_NAME, label = "Target Zone")
   private Integer targetZoneId;

   @QField(defaultValue = "true")
   private Boolean isActive;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsPutawayRule()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsPutawayRule(QRecord record)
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
   public WmsPutawayRule withId(Integer id)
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
   public WmsPutawayRule withWarehouseId(Integer warehouseId)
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
   public WmsPutawayRule withClientId(Integer clientId)
   {
      this.clientId = clientId;
      return (this);
   }

   /*******************************************************************************
    ** Return the rule name.
    ******************************************************************************/
   public String getRuleName()
   {
      return (this.ruleName);
   }

   /*******************************************************************************
    ** Set the rule name.
    ******************************************************************************/
   public void setRuleName(String ruleName)
   {
      this.ruleName = ruleName;
   }

   /*******************************************************************************
    ** Set the rule name and return this record.
    ******************************************************************************/
   public WmsPutawayRule withRuleName(String ruleName)
   {
      this.ruleName = ruleName;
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
   public WmsPutawayRule withPriority(Integer priority)
   {
      this.priority = priority;
      return (this);
   }

   /*******************************************************************************
    ** Return the zone type match.
    ******************************************************************************/
   public Integer getZoneTypeMatch()
   {
      return (this.zoneTypeMatch);
   }

   /*******************************************************************************
    ** Set the zone type match.
    ******************************************************************************/
   public void setZoneTypeMatch(Integer zoneTypeMatch)
   {
      this.zoneTypeMatch = zoneTypeMatch;
   }

   /*******************************************************************************
    ** Set the zone type match and return this record.
    ******************************************************************************/
   public WmsPutawayRule withZoneTypeMatch(Integer zoneTypeMatch)
   {
      this.zoneTypeMatch = zoneTypeMatch;
      return (this);
   }

   /*******************************************************************************
    ** Return the item category match.
    ******************************************************************************/
   public Integer getItemCategoryMatch()
   {
      return (this.itemCategoryMatch);
   }

   /*******************************************************************************
    ** Set the item category match.
    ******************************************************************************/
   public void setItemCategoryMatch(Integer itemCategoryMatch)
   {
      this.itemCategoryMatch = itemCategoryMatch;
   }

   /*******************************************************************************
    ** Set the item category match and return this record.
    ******************************************************************************/
   public WmsPutawayRule withItemCategoryMatch(Integer itemCategoryMatch)
   {
      this.itemCategoryMatch = itemCategoryMatch;
      return (this);
   }

   /*******************************************************************************
    ** Return the velocity class match.
    ******************************************************************************/
   public Integer getVelocityClassMatch()
   {
      return (this.velocityClassMatch);
   }

   /*******************************************************************************
    ** Set the velocity class match.
    ******************************************************************************/
   public void setVelocityClassMatch(Integer velocityClassMatch)
   {
      this.velocityClassMatch = velocityClassMatch;
   }

   /*******************************************************************************
    ** Set the velocity class match and return this record.
    ******************************************************************************/
   public WmsPutawayRule withVelocityClassMatch(Integer velocityClassMatch)
   {
      this.velocityClassMatch = velocityClassMatch;
      return (this);
   }

   /*******************************************************************************
    ** Return the storage requirements match.
    ******************************************************************************/
   public Integer getStorageRequirementsMatch()
   {
      return (this.storageRequirementsMatch);
   }

   /*******************************************************************************
    ** Set the storage requirements match.
    ******************************************************************************/
   public void setStorageRequirementsMatch(Integer storageRequirementsMatch)
   {
      this.storageRequirementsMatch = storageRequirementsMatch;
   }

   /*******************************************************************************
    ** Set the storage requirements match and return this record.
    ******************************************************************************/
   public WmsPutawayRule withStorageRequirementsMatch(Integer storageRequirementsMatch)
   {
      this.storageRequirementsMatch = storageRequirementsMatch;
      return (this);
   }

   /*******************************************************************************
    ** Return the target zone ID.
    ******************************************************************************/
   public Integer getTargetZoneId()
   {
      return (this.targetZoneId);
   }

   /*******************************************************************************
    ** Set the target zone ID.
    ******************************************************************************/
   public void setTargetZoneId(Integer targetZoneId)
   {
      this.targetZoneId = targetZoneId;
   }

   /*******************************************************************************
    ** Set the target zone ID and return this record.
    ******************************************************************************/
   public WmsPutawayRule withTargetZoneId(Integer targetZoneId)
   {
      this.targetZoneId = targetZoneId;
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
   public WmsPutawayRule withIsActive(Boolean isActive)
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
   public WmsPutawayRule withCreateDate(Instant createDate)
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
   public WmsPutawayRule withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
