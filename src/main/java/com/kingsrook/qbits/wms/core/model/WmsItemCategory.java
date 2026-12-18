/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.core.model;


import java.time.Instant;
import com.kingsrook.qbits.wms.core.enums.StorageRequirements;
import com.kingsrook.qqq.backend.core.model.data.QField;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import com.kingsrook.qqq.backend.core.model.data.QRecordEntity;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.QMetaDataProducingEntity;


/*******************************************************************************
 ** QRecord Entity for WmsItemCategory table.
 *******************************************************************************/
@QMetaDataProducingEntity(producePossibleValueSource = true, produceTableMetaData = true)
public class WmsItemCategory extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsItemCategory";

   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, maxLength = 100)
   private String name;

   @QField(possibleValueSourceName = "wmsItemCategory")
   private Integer parentCategoryId;

   @QField(possibleValueSourceName = StorageRequirements.NAME, label = "Default Storage Requirements")
   private Integer defaultStorageRequirementsId;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsItemCategory()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsItemCategory(QRecord record)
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
   public WmsItemCategory withId(Integer id)
   {
      this.id = id;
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
   public WmsItemCategory withName(String name)
   {
      this.name = name;
      return (this);
   }

   /*******************************************************************************
    ** Return the parent category ID.
    ******************************************************************************/
   public Integer getParentCategoryId()
   {
      return (this.parentCategoryId);
   }

   /*******************************************************************************
    ** Set the parent category ID.
    ******************************************************************************/
   public void setParentCategoryId(Integer parentCategoryId)
   {
      this.parentCategoryId = parentCategoryId;
   }

   /*******************************************************************************
    ** Set the parent category ID and return this record.
    ******************************************************************************/
   public WmsItemCategory withParentCategoryId(Integer parentCategoryId)
   {
      this.parentCategoryId = parentCategoryId;
      return (this);
   }

   /*******************************************************************************
    ** Return the default storage requirements ID.
    ******************************************************************************/
   public Integer getDefaultStorageRequirementsId()
   {
      return (this.defaultStorageRequirementsId);
   }

   /*******************************************************************************
    ** Set the default storage requirements ID.
    ******************************************************************************/
   public void setDefaultStorageRequirementsId(Integer defaultStorageRequirementsId)
   {
      this.defaultStorageRequirementsId = defaultStorageRequirementsId;
   }

   /*******************************************************************************
    ** Set the default storage requirements ID and return this record.
    ******************************************************************************/
   public WmsItemCategory withDefaultStorageRequirementsId(Integer defaultStorageRequirementsId)
   {
      this.defaultStorageRequirementsId = defaultStorageRequirementsId;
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
   public WmsItemCategory withCreateDate(Instant createDate)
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
   public WmsItemCategory withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
