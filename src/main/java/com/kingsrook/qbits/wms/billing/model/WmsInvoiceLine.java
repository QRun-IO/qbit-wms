/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.billing.model;


import java.math.BigDecimal;
import java.time.Instant;
import com.kingsrook.qbits.wms.core.enums.BillingActivityType;
import com.kingsrook.qqq.backend.core.model.data.QField;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import com.kingsrook.qqq.backend.core.model.data.QRecordEntity;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.QMetaDataProducingEntity;


/*******************************************************************************
 ** QRecord Entity for WmsInvoiceLine table -- represents a single line item
 ** on a billing invoice, aggregated from billing activities by type.
 *******************************************************************************/
@QMetaDataProducingEntity(produceTableMetaData = true)
public class WmsInvoiceLine extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsInvoiceLine";

   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = WmsInvoice.TABLE_NAME)
   private Integer invoiceId;

   @QField(possibleValueSourceName = BillingActivityType.NAME, label = "Activity Type")
   private Integer activityTypeId;

   @QField(maxLength = 500)
   private String description;

   @QField()
   private BigDecimal quantity;

   @QField()
   private BigDecimal unitRate;

   @QField()
   private BigDecimal lineTotal;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsInvoiceLine()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsInvoiceLine(QRecord record)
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
   public WmsInvoiceLine withId(Integer id)
   {
      this.id = id;
      return (this);
   }

   /*******************************************************************************
    ** Return the invoice ID.
    ******************************************************************************/
   public Integer getInvoiceId()
   {
      return (this.invoiceId);
   }

   /*******************************************************************************
    ** Set the invoice ID.
    ******************************************************************************/
   public void setInvoiceId(Integer invoiceId)
   {
      this.invoiceId = invoiceId;
   }

   /*******************************************************************************
    ** Set the invoice ID and return this record.
    ******************************************************************************/
   public WmsInvoiceLine withInvoiceId(Integer invoiceId)
   {
      this.invoiceId = invoiceId;
      return (this);
   }

   /*******************************************************************************
    ** Return the activity type ID.
    ******************************************************************************/
   public Integer getActivityTypeId()
   {
      return (this.activityTypeId);
   }

   /*******************************************************************************
    ** Set the activity type ID.
    ******************************************************************************/
   public void setActivityTypeId(Integer activityTypeId)
   {
      this.activityTypeId = activityTypeId;
   }

   /*******************************************************************************
    ** Set the activity type ID and return this record.
    ******************************************************************************/
   public WmsInvoiceLine withActivityTypeId(Integer activityTypeId)
   {
      this.activityTypeId = activityTypeId;
      return (this);
   }

   /*******************************************************************************
    ** Return the description.
    ******************************************************************************/
   public String getDescription()
   {
      return (this.description);
   }

   /*******************************************************************************
    ** Set the description.
    ******************************************************************************/
   public void setDescription(String description)
   {
      this.description = description;
   }

   /*******************************************************************************
    ** Set the description and return this record.
    ******************************************************************************/
   public WmsInvoiceLine withDescription(String description)
   {
      this.description = description;
      return (this);
   }

   /*******************************************************************************
    ** Return the quantity.
    ******************************************************************************/
   public BigDecimal getQuantity()
   {
      return (this.quantity);
   }

   /*******************************************************************************
    ** Set the quantity.
    ******************************************************************************/
   public void setQuantity(BigDecimal quantity)
   {
      this.quantity = quantity;
   }

   /*******************************************************************************
    ** Set the quantity and return this record.
    ******************************************************************************/
   public WmsInvoiceLine withQuantity(BigDecimal quantity)
   {
      this.quantity = quantity;
      return (this);
   }

   /*******************************************************************************
    ** Return the unit rate.
    ******************************************************************************/
   public BigDecimal getUnitRate()
   {
      return (this.unitRate);
   }

   /*******************************************************************************
    ** Set the unit rate.
    ******************************************************************************/
   public void setUnitRate(BigDecimal unitRate)
   {
      this.unitRate = unitRate;
   }

   /*******************************************************************************
    ** Set the unit rate and return this record.
    ******************************************************************************/
   public WmsInvoiceLine withUnitRate(BigDecimal unitRate)
   {
      this.unitRate = unitRate;
      return (this);
   }

   /*******************************************************************************
    ** Return the line total.
    ******************************************************************************/
   public BigDecimal getLineTotal()
   {
      return (this.lineTotal);
   }

   /*******************************************************************************
    ** Set the line total.
    ******************************************************************************/
   public void setLineTotal(BigDecimal lineTotal)
   {
      this.lineTotal = lineTotal;
   }

   /*******************************************************************************
    ** Set the line total and return this record.
    ******************************************************************************/
   public WmsInvoiceLine withLineTotal(BigDecimal lineTotal)
   {
      this.lineTotal = lineTotal;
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
   public WmsInvoiceLine withCreateDate(Instant createDate)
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
   public WmsInvoiceLine withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
