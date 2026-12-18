/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.fulfillment.model;


import java.time.Instant;
import com.kingsrook.qbits.wms.core.enums.OrderLineStatus;
import com.kingsrook.qbits.wms.core.model.WmsItem;
import com.kingsrook.qbits.wms.core.model.WmsUnitOfMeasure;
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
 ** QRecord Entity for WmsOrderLine table -- represents an individual line item
 ** within a customer order, tracking quantities through the fulfillment pipeline.
 *******************************************************************************/
@QMetaDataProducingEntity(
   produceTableMetaData = true,
   tableMetaDataCustomizer = WmsOrderLine.TableMetaDataCustomizer.class
)
public class WmsOrderLine extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsOrderLine";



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
            .withIcon(new QIcon().withName("list_alt"))
            .withRecordLabelFormat("%s")
            .withRecordLabelFields("id")
            .withSection(new QFieldSection("identity", "Identity", new QIcon("badge"), Tier.T1,
               java.util.List.of("id", "orderId", "itemId", "lineNumber", "statusId")))
            .withSection(new QFieldSection("quantities", "Quantities", new QIcon("inventory_2"), Tier.T2,
               java.util.List.of("quantityOrdered", "quantityAllocated", "quantityPicked", "quantityPacked",
                  "quantityShipped", "quantityBackordered")))
            .withSection(new QFieldSection("details", "Details", new QIcon("info"), Tier.T2,
               java.util.List.of("uomId", "lotPreference")))
            .withSection(SectionFactory.defaultT3("createDate", "modifyDate"));

         // Scope uomId choices to the selected itemId.
         table.getField("uomId").withPossibleValueSourceFilter(new QQueryFilter(
            new QFilterCriteria("itemId", QCriteriaOperator.EQUALS, "${input.itemId}")));

         return (table);
      }
   }



   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = WmsOrder.TABLE_NAME)
   private Integer orderId;

   @QField(isRequired = true, possibleValueSourceName = WmsItem.TABLE_NAME)
   private Integer itemId;

   @QField(isRequired = true)
   private Integer quantityOrdered;

   @QField()
   private Integer quantityAllocated;

   @QField()
   private Integer quantityPicked;

   @QField()
   private Integer quantityPacked;

   @QField()
   private Integer quantityShipped;

   @QField()
   private Integer quantityBackordered;

   @QField(possibleValueSourceName = WmsUnitOfMeasure.TABLE_NAME)
   private Integer uomId;

   @QField()
   private Integer lineNumber;

   @QField(maxLength = 50)
   private String lotPreference;

   @QField(possibleValueSourceName = OrderLineStatus.NAME, label = "Status")
   private Integer statusId;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsOrderLine()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsOrderLine(QRecord record)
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
   public WmsOrderLine withId(Integer id)
   {
      this.id = id;
      return (this);
   }

   /*******************************************************************************
    ** Return the order ID.
    ******************************************************************************/
   public Integer getOrderId()
   {
      return (this.orderId);
   }

   /*******************************************************************************
    ** Set the order ID.
    ******************************************************************************/
   public void setOrderId(Integer orderId)
   {
      this.orderId = orderId;
   }

   /*******************************************************************************
    ** Set the order ID and return this record.
    ******************************************************************************/
   public WmsOrderLine withOrderId(Integer orderId)
   {
      this.orderId = orderId;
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
   public WmsOrderLine withItemId(Integer itemId)
   {
      this.itemId = itemId;
      return (this);
   }

   /*******************************************************************************
    ** Return the quantity ordered.
    ******************************************************************************/
   public Integer getQuantityOrdered()
   {
      return (this.quantityOrdered);
   }

   /*******************************************************************************
    ** Set the quantity ordered.
    ******************************************************************************/
   public void setQuantityOrdered(Integer quantityOrdered)
   {
      this.quantityOrdered = quantityOrdered;
   }

   /*******************************************************************************
    ** Set the quantity ordered and return this record.
    ******************************************************************************/
   public WmsOrderLine withQuantityOrdered(Integer quantityOrdered)
   {
      this.quantityOrdered = quantityOrdered;
      return (this);
   }

   /*******************************************************************************
    ** Return the quantity allocated.
    ******************************************************************************/
   public Integer getQuantityAllocated()
   {
      return (this.quantityAllocated);
   }

   /*******************************************************************************
    ** Set the quantity allocated.
    ******************************************************************************/
   public void setQuantityAllocated(Integer quantityAllocated)
   {
      this.quantityAllocated = quantityAllocated;
   }

   /*******************************************************************************
    ** Set the quantity allocated and return this record.
    ******************************************************************************/
   public WmsOrderLine withQuantityAllocated(Integer quantityAllocated)
   {
      this.quantityAllocated = quantityAllocated;
      return (this);
   }

   /*******************************************************************************
    ** Return the quantity picked.
    ******************************************************************************/
   public Integer getQuantityPicked()
   {
      return (this.quantityPicked);
   }

   /*******************************************************************************
    ** Set the quantity picked.
    ******************************************************************************/
   public void setQuantityPicked(Integer quantityPicked)
   {
      this.quantityPicked = quantityPicked;
   }

   /*******************************************************************************
    ** Set the quantity picked and return this record.
    ******************************************************************************/
   public WmsOrderLine withQuantityPicked(Integer quantityPicked)
   {
      this.quantityPicked = quantityPicked;
      return (this);
   }

   /*******************************************************************************
    ** Return the quantity packed.
    ******************************************************************************/
   public Integer getQuantityPacked()
   {
      return (this.quantityPacked);
   }

   /*******************************************************************************
    ** Set the quantity packed.
    ******************************************************************************/
   public void setQuantityPacked(Integer quantityPacked)
   {
      this.quantityPacked = quantityPacked;
   }

   /*******************************************************************************
    ** Set the quantity packed and return this record.
    ******************************************************************************/
   public WmsOrderLine withQuantityPacked(Integer quantityPacked)
   {
      this.quantityPacked = quantityPacked;
      return (this);
   }

   /*******************************************************************************
    ** Return the quantity shipped.
    ******************************************************************************/
   public Integer getQuantityShipped()
   {
      return (this.quantityShipped);
   }

   /*******************************************************************************
    ** Set the quantity shipped.
    ******************************************************************************/
   public void setQuantityShipped(Integer quantityShipped)
   {
      this.quantityShipped = quantityShipped;
   }

   /*******************************************************************************
    ** Set the quantity shipped and return this record.
    ******************************************************************************/
   public WmsOrderLine withQuantityShipped(Integer quantityShipped)
   {
      this.quantityShipped = quantityShipped;
      return (this);
   }

   /*******************************************************************************
    ** Return the quantity backordered.
    ******************************************************************************/
   public Integer getQuantityBackordered()
   {
      return (this.quantityBackordered);
   }

   /*******************************************************************************
    ** Set the quantity backordered.
    ******************************************************************************/
   public void setQuantityBackordered(Integer quantityBackordered)
   {
      this.quantityBackordered = quantityBackordered;
   }

   /*******************************************************************************
    ** Set the quantity backordered and return this record.
    ******************************************************************************/
   public WmsOrderLine withQuantityBackordered(Integer quantityBackordered)
   {
      this.quantityBackordered = quantityBackordered;
      return (this);
   }

   /*******************************************************************************
    ** Return the uom ID.
    ******************************************************************************/
   public Integer getUomId()
   {
      return (this.uomId);
   }

   /*******************************************************************************
    ** Set the uom ID.
    ******************************************************************************/
   public void setUomId(Integer uomId)
   {
      this.uomId = uomId;
   }

   /*******************************************************************************
    ** Set the uom ID and return this record.
    ******************************************************************************/
   public WmsOrderLine withUomId(Integer uomId)
   {
      this.uomId = uomId;
      return (this);
   }

   /*******************************************************************************
    ** Return the line number.
    ******************************************************************************/
   public Integer getLineNumber()
   {
      return (this.lineNumber);
   }

   /*******************************************************************************
    ** Set the line number.
    ******************************************************************************/
   public void setLineNumber(Integer lineNumber)
   {
      this.lineNumber = lineNumber;
   }

   /*******************************************************************************
    ** Set the line number and return this record.
    ******************************************************************************/
   public WmsOrderLine withLineNumber(Integer lineNumber)
   {
      this.lineNumber = lineNumber;
      return (this);
   }

   /*******************************************************************************
    ** Return the lot preference.
    ******************************************************************************/
   public String getLotPreference()
   {
      return (this.lotPreference);
   }

   /*******************************************************************************
    ** Set the lot preference.
    ******************************************************************************/
   public void setLotPreference(String lotPreference)
   {
      this.lotPreference = lotPreference;
   }

   /*******************************************************************************
    ** Set the lot preference and return this record.
    ******************************************************************************/
   public WmsOrderLine withLotPreference(String lotPreference)
   {
      this.lotPreference = lotPreference;
      return (this);
   }

   /*******************************************************************************
    ** Return the status ID.
    ******************************************************************************/
   public Integer getStatusId()
   {
      return (this.statusId);
   }

   /*******************************************************************************
    ** Set the status ID.
    ******************************************************************************/
   public void setStatusId(Integer statusId)
   {
      this.statusId = statusId;
   }

   /*******************************************************************************
    ** Set the status ID and return this record.
    ******************************************************************************/
   public WmsOrderLine withStatusId(Integer statusId)
   {
      this.statusId = statusId;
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
   public WmsOrderLine withCreateDate(Instant createDate)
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
   public WmsOrderLine withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
