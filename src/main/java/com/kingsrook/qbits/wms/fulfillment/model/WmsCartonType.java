/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.fulfillment.model;


import java.math.BigDecimal;
import java.time.Instant;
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
 ** QRecord Entity for WmsCartonType table -- defines standard carton sizes
 ** with dimensions, weight limits, and cost for packing operations.
 *******************************************************************************/
@QMetaDataProducingEntity(
   producePossibleValueSource = true,
   produceTableMetaData = true,
   tableMetaDataCustomizer = WmsCartonType.TableMetaDataCustomizer.class
)
public class WmsCartonType extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsCartonType";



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
            .withIcon(new QIcon().withName("all_inbox"))
            .withRecordLabelFormat("%s")
            .withRecordLabelFields("name")
            .withSection(SectionFactory.defaultT1("id", "name", "isActive"))
            .withSection(new QFieldSection("dimensions", "Dimensions", new QIcon("straighten"), Tier.T2,
               java.util.List.of("lengthIn", "widthIn", "heightIn")))
            .withSection(new QFieldSection("weight", "Weight", new QIcon("fitness_center"), Tier.T2,
               java.util.List.of("maxWeightLbs", "tareWeightLbs")))
            .withSection(new QFieldSection("cost", "Cost", new QIcon("attach_money"), Tier.T2,
               java.util.List.of("cost")))
            .withSection(SectionFactory.defaultT3("createDate", "modifyDate"));

         return (table);
      }
   }



   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, maxLength = 100)
   private String name;

   @QField()
   private BigDecimal lengthIn;

   @QField()
   private BigDecimal widthIn;

   @QField()
   private BigDecimal heightIn;

   @QField()
   private BigDecimal maxWeightLbs;

   @QField()
   private BigDecimal tareWeightLbs;

   @QField()
   private BigDecimal cost;

   @QField()
   private Boolean isActive;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsCartonType()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsCartonType(QRecord record)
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
   public WmsCartonType withId(Integer id)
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
   public WmsCartonType withName(String name)
   {
      this.name = name;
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
   public WmsCartonType withLengthIn(BigDecimal lengthIn)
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
   public WmsCartonType withWidthIn(BigDecimal widthIn)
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
   public WmsCartonType withHeightIn(BigDecimal heightIn)
   {
      this.heightIn = heightIn;
      return (this);
   }

   /*******************************************************************************
    ** Return the max weight lbs.
    ******************************************************************************/
   public BigDecimal getMaxWeightLbs()
   {
      return (this.maxWeightLbs);
   }

   /*******************************************************************************
    ** Set the max weight lbs.
    ******************************************************************************/
   public void setMaxWeightLbs(BigDecimal maxWeightLbs)
   {
      this.maxWeightLbs = maxWeightLbs;
   }

   /*******************************************************************************
    ** Set the max weight lbs and return this record.
    ******************************************************************************/
   public WmsCartonType withMaxWeightLbs(BigDecimal maxWeightLbs)
   {
      this.maxWeightLbs = maxWeightLbs;
      return (this);
   }

   /*******************************************************************************
    ** Return the tare weight lbs.
    ******************************************************************************/
   public BigDecimal getTareWeightLbs()
   {
      return (this.tareWeightLbs);
   }

   /*******************************************************************************
    ** Set the tare weight lbs.
    ******************************************************************************/
   public void setTareWeightLbs(BigDecimal tareWeightLbs)
   {
      this.tareWeightLbs = tareWeightLbs;
   }

   /*******************************************************************************
    ** Set the tare weight lbs and return this record.
    ******************************************************************************/
   public WmsCartonType withTareWeightLbs(BigDecimal tareWeightLbs)
   {
      this.tareWeightLbs = tareWeightLbs;
      return (this);
   }

   /*******************************************************************************
    ** Return the cost.
    ******************************************************************************/
   public BigDecimal getCost()
   {
      return (this.cost);
   }

   /*******************************************************************************
    ** Set the cost.
    ******************************************************************************/
   public void setCost(BigDecimal cost)
   {
      this.cost = cost;
   }

   /*******************************************************************************
    ** Set the cost and return this record.
    ******************************************************************************/
   public WmsCartonType withCost(BigDecimal cost)
   {
      this.cost = cost;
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
   public WmsCartonType withIsActive(Boolean isActive)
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
   public WmsCartonType withCreateDate(Instant createDate)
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
   public WmsCartonType withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
