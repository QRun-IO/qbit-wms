/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.receiving.model;


import java.math.BigDecimal;
import java.time.Instant;
import com.kingsrook.qbits.wms.core.enums.PurchaseOrderStatus;
import com.kingsrook.qbits.wms.core.model.WmsItem;
import com.kingsrook.qbits.wms.core.model.WmsUnitOfMeasure;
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
 ** QRecord Entity for WmsPurchaseOrderLine table -- individual line items on a
 ** purchase order, tracking expected and received quantities per item.
 *******************************************************************************/
@QMetaDataProducingEntity(tableMetaDataCustomizer = WmsPurchaseOrderLine.TableMetaDataCustomizer.class, producePossibleValueSource = true, produceTableMetaData = true)
public class WmsPurchaseOrderLine extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsPurchaseOrderLine";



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
         // Scope uomId choices to the selected itemId.
         table.getField("uomId").withPossibleValueSourceFilter(new QQueryFilter(
            new QFilterCriteria("itemId", QCriteriaOperator.EQUALS, "${input.itemId}")));

         return (table);
      }
   }



   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = WmsPurchaseOrder.TABLE_NAME)
   private Integer purchaseOrderId;

   @QField(isRequired = true, possibleValueSourceName = WmsItem.TABLE_NAME)
   private Integer itemId;

   @QField(isRequired = true)
   private Integer expectedQuantity;

   @QField(defaultValue = "0")
   private Integer receivedQuantity;

   @QField(possibleValueSourceName = WmsUnitOfMeasure.TABLE_NAME, label = "UOM")
   private Integer uomId;

   @QField()
   private Integer lineNumber;

   @QField(possibleValueSourceName = PurchaseOrderStatus.NAME, label = "Status")
   private Integer statusId;

   @QField()
   private BigDecimal overReceiveTolerancePct;

   @QField()
   private BigDecimal underReceiveTolerancePct;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsPurchaseOrderLine()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsPurchaseOrderLine(QRecord record)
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
   public WmsPurchaseOrderLine withId(Integer id)
   {
      this.id = id;
      return (this);
   }

   /*******************************************************************************
    ** Return the purchase order ID.
    ******************************************************************************/
   public Integer getPurchaseOrderId()
   {
      return (this.purchaseOrderId);
   }

   /*******************************************************************************
    ** Set the purchase order ID.
    ******************************************************************************/
   public void setPurchaseOrderId(Integer purchaseOrderId)
   {
      this.purchaseOrderId = purchaseOrderId;
   }

   /*******************************************************************************
    ** Set the purchase order ID and return this record.
    ******************************************************************************/
   public WmsPurchaseOrderLine withPurchaseOrderId(Integer purchaseOrderId)
   {
      this.purchaseOrderId = purchaseOrderId;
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
   public WmsPurchaseOrderLine withItemId(Integer itemId)
   {
      this.itemId = itemId;
      return (this);
   }

   /*******************************************************************************
    ** Return the expected quantity.
    ******************************************************************************/
   public Integer getExpectedQuantity()
   {
      return (this.expectedQuantity);
   }

   /*******************************************************************************
    ** Set the expected quantity.
    ******************************************************************************/
   public void setExpectedQuantity(Integer expectedQuantity)
   {
      this.expectedQuantity = expectedQuantity;
   }

   /*******************************************************************************
    ** Set the expected quantity and return this record.
    ******************************************************************************/
   public WmsPurchaseOrderLine withExpectedQuantity(Integer expectedQuantity)
   {
      this.expectedQuantity = expectedQuantity;
      return (this);
   }

   /*******************************************************************************
    ** Return the received quantity.
    ******************************************************************************/
   public Integer getReceivedQuantity()
   {
      return (this.receivedQuantity);
   }

   /*******************************************************************************
    ** Set the received quantity.
    ******************************************************************************/
   public void setReceivedQuantity(Integer receivedQuantity)
   {
      this.receivedQuantity = receivedQuantity;
   }

   /*******************************************************************************
    ** Set the received quantity and return this record.
    ******************************************************************************/
   public WmsPurchaseOrderLine withReceivedQuantity(Integer receivedQuantity)
   {
      this.receivedQuantity = receivedQuantity;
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
   public WmsPurchaseOrderLine withUomId(Integer uomId)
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
   public WmsPurchaseOrderLine withLineNumber(Integer lineNumber)
   {
      this.lineNumber = lineNumber;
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
   public WmsPurchaseOrderLine withStatusId(Integer statusId)
   {
      this.statusId = statusId;
      return (this);
   }

   /*******************************************************************************
    ** Return the over receive tolerance pct.
    ******************************************************************************/
   public BigDecimal getOverReceiveTolerancePct()
   {
      return (this.overReceiveTolerancePct);
   }

   /*******************************************************************************
    ** Set the over receive tolerance pct.
    ******************************************************************************/
   public void setOverReceiveTolerancePct(BigDecimal overReceiveTolerancePct)
   {
      this.overReceiveTolerancePct = overReceiveTolerancePct;
   }

   /*******************************************************************************
    ** Set the over receive tolerance pct and return this record.
    ******************************************************************************/
   public WmsPurchaseOrderLine withOverReceiveTolerancePct(BigDecimal overReceiveTolerancePct)
   {
      this.overReceiveTolerancePct = overReceiveTolerancePct;
      return (this);
   }

   /*******************************************************************************
    ** Return the under receive tolerance pct.
    ******************************************************************************/
   public BigDecimal getUnderReceiveTolerancePct()
   {
      return (this.underReceiveTolerancePct);
   }

   /*******************************************************************************
    ** Set the under receive tolerance pct.
    ******************************************************************************/
   public void setUnderReceiveTolerancePct(BigDecimal underReceiveTolerancePct)
   {
      this.underReceiveTolerancePct = underReceiveTolerancePct;
   }

   /*******************************************************************************
    ** Set the under receive tolerance pct and return this record.
    ******************************************************************************/
   public WmsPurchaseOrderLine withUnderReceiveTolerancePct(BigDecimal underReceiveTolerancePct)
   {
      this.underReceiveTolerancePct = underReceiveTolerancePct;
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
   public WmsPurchaseOrderLine withCreateDate(Instant createDate)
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
   public WmsPurchaseOrderLine withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
