/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.core.model;


import java.time.Instant;
import com.kingsrook.qbits.wms.core.enums.ZoneType;
import com.kingsrook.qqq.backend.core.exceptions.QException;
import com.kingsrook.qqq.backend.core.model.data.QField;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import com.kingsrook.qqq.backend.core.model.data.QRecordEntity;
import com.kingsrook.qqq.backend.core.model.metadata.QInstance;
import com.kingsrook.qqq.backend.core.model.metadata.layout.QIcon;
import com.kingsrook.qqq.backend.core.model.metadata.producers.MetaDataCustomizerInterface;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.QMetaDataProducingEntity;
import com.kingsrook.qqq.backend.core.model.metadata.tables.QTableMetaData;
import com.kingsrook.qqq.backend.core.model.metadata.tables.SectionFactory;


/*******************************************************************************
 ** QRecord Entity for WmsZone table.
 *******************************************************************************/
@QMetaDataProducingEntity(
   producePossibleValueSource = true,
   produceTableMetaData = true,
   tableMetaDataCustomizer = WmsZone.TableMetaDataCustomizer.class
)
public class WmsZone extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsZone";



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
            .withIcon(new QIcon().withName("grid_view"))
            .withRecordLabelFormat("%s")
            .withRecordLabelFields("name")
            .withSection(SectionFactory.defaultT1("id", "warehouseId", "name", "code", "zoneTypeId", "pickSequence", "isActive"))
            .withSection(SectionFactory.defaultT3("createDate", "modifyDate"));

         return (table);
      }
   }



   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = WmsWarehouse.TABLE_NAME)
   private Integer warehouseId;

   @QField(isRequired = true, maxLength = 100)
   private String name;

   @QField(isRequired = true, maxLength = 20)
   private String code;

   @QField(possibleValueSourceName = ZoneType.NAME, label = "Zone Type")
   private Integer zoneTypeId;

   @QField()
   private Integer pickSequence;

   @QField()
   private Boolean isActive;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsZone()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsZone(QRecord record)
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
   public WmsZone withId(Integer id)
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
   public WmsZone withWarehouseId(Integer warehouseId)
   {
      this.warehouseId = warehouseId;
      return (this);
   }

   /*******************************************************************************
    ** Return the name.
    ******************************************************************************/
   public String getName()
   {
      return (this.name);
   }

   /*******************************************************************************
    ** Set the name.
    ******************************************************************************/
   public void setName(String name)
   {
      this.name = name;
   }

   /*******************************************************************************
    ** Set the name and return this record.
    ******************************************************************************/
   public WmsZone withName(String name)
   {
      this.name = name;
      return (this);
   }

   /*******************************************************************************
    ** Return the code.
    ******************************************************************************/
   public String getCode()
   {
      return (this.code);
   }

   /*******************************************************************************
    ** Set the code.
    ******************************************************************************/
   public void setCode(String code)
   {
      this.code = code;
   }

   /*******************************************************************************
    ** Set the code and return this record.
    ******************************************************************************/
   public WmsZone withCode(String code)
   {
      this.code = code;
      return (this);
   }

   /*******************************************************************************
    ** Return the zone type ID.
    ******************************************************************************/
   public Integer getZoneTypeId()
   {
      return (this.zoneTypeId);
   }

   /*******************************************************************************
    ** Set the zone type ID.
    ******************************************************************************/
   public void setZoneTypeId(Integer zoneTypeId)
   {
      this.zoneTypeId = zoneTypeId;
   }

   /*******************************************************************************
    ** Set the zone type ID and return this record.
    ******************************************************************************/
   public WmsZone withZoneTypeId(Integer zoneTypeId)
   {
      this.zoneTypeId = zoneTypeId;
      return (this);
   }

   /*******************************************************************************
    ** Return the pick sequence.
    ******************************************************************************/
   public Integer getPickSequence()
   {
      return (this.pickSequence);
   }

   /*******************************************************************************
    ** Set the pick sequence.
    ******************************************************************************/
   public void setPickSequence(Integer pickSequence)
   {
      this.pickSequence = pickSequence;
   }

   /*******************************************************************************
    ** Set the pick sequence and return this record.
    ******************************************************************************/
   public WmsZone withPickSequence(Integer pickSequence)
   {
      this.pickSequence = pickSequence;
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
   public WmsZone withIsActive(Boolean isActive)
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
   public WmsZone withCreateDate(Instant createDate)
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
   public WmsZone withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
