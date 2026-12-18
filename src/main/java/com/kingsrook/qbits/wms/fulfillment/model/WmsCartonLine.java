/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.fulfillment.model;


import java.time.Instant;
import com.kingsrook.qbits.wms.core.model.WmsItem;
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
 ** QRecord Entity for WmsCartonLine table -- represents an individual item line
 ** packed into a carton, with optional lot and serial tracking.
 *******************************************************************************/
@QMetaDataProducingEntity(
   produceTableMetaData = true,
   tableMetaDataCustomizer = WmsCartonLine.TableMetaDataCustomizer.class
)
public class WmsCartonLine extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsCartonLine";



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
            .withIcon(new QIcon().withName("view_in_ar"))
            .withRecordLabelFormat("%s")
            .withRecordLabelFields("id")
            .withSection(new QFieldSection("identity", "Identity", new QIcon("badge"), Tier.T1,
               java.util.List.of("id", "cartonId", "orderLineId", "itemId", "quantity")))
            .withSection(new QFieldSection("tracking", "Tracking", new QIcon("track_changes"), Tier.T2,
               java.util.List.of("lotNumber", "serialNumber")))
            .withSection(SectionFactory.defaultT3("createDate", "modifyDate"));

         return (table);
      }
   }



   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = WmsCarton.TABLE_NAME)
   private Integer cartonId;

   @QField()
   private Integer orderLineId;

   @QField(isRequired = true, possibleValueSourceName = WmsItem.TABLE_NAME)
   private Integer itemId;

   @QField(isRequired = true)
   private Integer quantity;

   @QField(maxLength = 50)
   private String lotNumber;

   @QField(maxLength = 50)
   private String serialNumber;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsCartonLine()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsCartonLine(QRecord record)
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
   public WmsCartonLine withId(Integer id)
   {
      this.id = id;
      return (this);
   }

   /*******************************************************************************
    ** Return the carton ID.
    ******************************************************************************/
   public Integer getCartonId()
   {
      return (this.cartonId);
   }

   /*******************************************************************************
    ** Set the carton ID.
    ******************************************************************************/
   public void setCartonId(Integer cartonId)
   {
      this.cartonId = cartonId;
   }

   /*******************************************************************************
    ** Set the carton ID and return this record.
    ******************************************************************************/
   public WmsCartonLine withCartonId(Integer cartonId)
   {
      this.cartonId = cartonId;
      return (this);
   }

   /*******************************************************************************
    ** Return the order line ID.
    ******************************************************************************/
   public Integer getOrderLineId()
   {
      return (this.orderLineId);
   }

   /*******************************************************************************
    ** Set the order line ID.
    ******************************************************************************/
   public void setOrderLineId(Integer orderLineId)
   {
      this.orderLineId = orderLineId;
   }

   /*******************************************************************************
    ** Set the order line ID and return this record.
    ******************************************************************************/
   public WmsCartonLine withOrderLineId(Integer orderLineId)
   {
      this.orderLineId = orderLineId;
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
   public WmsCartonLine withItemId(Integer itemId)
   {
      this.itemId = itemId;
      return (this);
   }

   /*******************************************************************************
    ** Return the quantity.
    ******************************************************************************/
   public Integer getQuantity()
   {
      return (this.quantity);
   }

   /*******************************************************************************
    ** Set the quantity.
    ******************************************************************************/
   public void setQuantity(Integer quantity)
   {
      this.quantity = quantity;
   }

   /*******************************************************************************
    ** Set the quantity and return this record.
    ******************************************************************************/
   public WmsCartonLine withQuantity(Integer quantity)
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
   public WmsCartonLine withLotNumber(String lotNumber)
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
   public WmsCartonLine withSerialNumber(String serialNumber)
   {
      this.serialNumber = serialNumber;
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
   public WmsCartonLine withCreateDate(Instant createDate)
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
   public WmsCartonLine withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
