/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.core.model;


import java.math.BigDecimal;
import java.time.Instant;
import com.kingsrook.qqq.backend.core.model.data.QField;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import com.kingsrook.qqq.backend.core.model.data.QRecordEntity;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.QMetaDataProducingEntity;


/*******************************************************************************
 ** QRecord Entity for WmsUnitOfMeasure table.
 *******************************************************************************/
@QMetaDataProducingEntity(producePossibleValueSource = true, produceTableMetaData = true)
public class WmsUnitOfMeasure extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsUnitOfMeasure";

   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = WmsItem.TABLE_NAME)
   private Integer itemId;

   @QField(maxLength = 20)
   private String uomType;

   @QField(maxLength = 50)
   private String label;

   @QField()
   private Integer quantityOfBase;

   @QField(maxLength = 50)
   private String barcode;

   @QField()
   private BigDecimal weightLbs;

   @QField()
   private BigDecimal lengthIn;

   @QField()
   private BigDecimal widthIn;

   @QField()
   private BigDecimal heightIn;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsUnitOfMeasure()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsUnitOfMeasure(QRecord record)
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
   public WmsUnitOfMeasure withId(Integer id)
   {
      this.id = id;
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
   public WmsUnitOfMeasure withItemId(Integer itemId)
   {
      this.itemId = itemId;
      return (this);
   }

   /*******************************************************************************
    ** Return the uom type.
    ******************************************************************************/
   public String getUomType()
   {
      return (this.uomType);
   }

   /*******************************************************************************
    ** Set the uom type.
    ******************************************************************************/
   public void setUomType(String uomType)
   {
      this.uomType = uomType;
   }

   /*******************************************************************************
    ** Set the uom type and return this record.
    ******************************************************************************/
   public WmsUnitOfMeasure withUomType(String uomType)
   {
      this.uomType = uomType;
      return (this);
   }

   /*******************************************************************************
    ** Return the label.
    ******************************************************************************/
   public String getLabel()
   {
      return (this.label);
   }

   /*******************************************************************************
    ** Set the label.
    ******************************************************************************/
   public void setLabel(String label)
   {
      this.label = label;
   }

   /*******************************************************************************
    ** Set the label and return this record.
    ******************************************************************************/
   public WmsUnitOfMeasure withLabel(String label)
   {
      this.label = label;
      return (this);
   }

   /*******************************************************************************
    ** Return the quantity of base.
    ******************************************************************************/
   public Integer getQuantityOfBase()
   {
      return (this.quantityOfBase);
   }

   /*******************************************************************************
    ** Set the quantity of base.
    ******************************************************************************/
   public void setQuantityOfBase(Integer quantityOfBase)
   {
      this.quantityOfBase = quantityOfBase;
   }

   /*******************************************************************************
    ** Set the quantity of base and return this record.
    ******************************************************************************/
   public WmsUnitOfMeasure withQuantityOfBase(Integer quantityOfBase)
   {
      this.quantityOfBase = quantityOfBase;
      return (this);
   }

   /*******************************************************************************
    ** Return the barcode.
    ******************************************************************************/
   public String getBarcode()
   {
      return (this.barcode);
   }

   /*******************************************************************************
    ** Set the barcode.
    ******************************************************************************/
   public void setBarcode(String barcode)
   {
      this.barcode = barcode;
   }

   /*******************************************************************************
    ** Set the barcode and return this record.
    ******************************************************************************/
   public WmsUnitOfMeasure withBarcode(String barcode)
   {
      this.barcode = barcode;
      return (this);
   }

   /*******************************************************************************
    ** Return the weight lbs.
    ******************************************************************************/
   public BigDecimal getWeightLbs()
   {
      return (this.weightLbs);
   }

   /*******************************************************************************
    ** Set the weight lbs.
    ******************************************************************************/
   public void setWeightLbs(BigDecimal weightLbs)
   {
      this.weightLbs = weightLbs;
   }

   /*******************************************************************************
    ** Set the weight lbs and return this record.
    ******************************************************************************/
   public WmsUnitOfMeasure withWeightLbs(BigDecimal weightLbs)
   {
      this.weightLbs = weightLbs;
      return (this);
   }

   /*******************************************************************************
    ** Return the length in.
    ******************************************************************************/
   public BigDecimal getLengthIn()
   {
      return (this.lengthIn);
   }

   /*******************************************************************************
    ** Set the length in.
    ******************************************************************************/
   public void setLengthIn(BigDecimal lengthIn)
   {
      this.lengthIn = lengthIn;
   }

   /*******************************************************************************
    ** Set the length in and return this record.
    ******************************************************************************/
   public WmsUnitOfMeasure withLengthIn(BigDecimal lengthIn)
   {
      this.lengthIn = lengthIn;
      return (this);
   }

   /*******************************************************************************
    ** Return the width in.
    ******************************************************************************/
   public BigDecimal getWidthIn()
   {
      return (this.widthIn);
   }

   /*******************************************************************************
    ** Set the width in.
    ******************************************************************************/
   public void setWidthIn(BigDecimal widthIn)
   {
      this.widthIn = widthIn;
   }

   /*******************************************************************************
    ** Set the width in and return this record.
    ******************************************************************************/
   public WmsUnitOfMeasure withWidthIn(BigDecimal widthIn)
   {
      this.widthIn = widthIn;
      return (this);
   }

   /*******************************************************************************
    ** Return the height in.
    ******************************************************************************/
   public BigDecimal getHeightIn()
   {
      return (this.heightIn);
   }

   /*******************************************************************************
    ** Set the height in.
    ******************************************************************************/
   public void setHeightIn(BigDecimal heightIn)
   {
      this.heightIn = heightIn;
   }

   /*******************************************************************************
    ** Set the height in and return this record.
    ******************************************************************************/
   public WmsUnitOfMeasure withHeightIn(BigDecimal heightIn)
   {
      this.heightIn = heightIn;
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
   public WmsUnitOfMeasure withCreateDate(Instant createDate)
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
   public WmsUnitOfMeasure withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
