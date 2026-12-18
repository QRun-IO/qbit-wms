/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.billing.model;


import java.math.BigDecimal;
import java.time.Instant;
import com.kingsrook.qbits.wms.core.enums.BillingActivityType;
import com.kingsrook.qbits.wms.core.model.WmsClient;
import com.kingsrook.qbits.wms.core.model.WmsTask;
import com.kingsrook.qbits.wms.core.model.WmsWarehouse;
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
 ** QRecord Entity for WmsBillingActivity table -- records a single billable
 ** activity performed in the warehouse for a client.
 *******************************************************************************/
@QMetaDataProducingEntity(tableMetaDataCustomizer = WmsBillingActivity.TableMetaDataCustomizer.class, produceTableMetaData = true)
public class WmsBillingActivity extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsBillingActivity";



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
         // Scope rateId choices to the selected activityTypeId.
         table.getField("rateId").withPossibleValueSourceFilter(new QQueryFilter(
            new QFilterCriteria("activityTypeId", QCriteriaOperator.EQUALS, "${input.activityTypeId}")));

         return (table);
      }
   }



   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(possibleValueSourceName = WmsWarehouse.TABLE_NAME)
   private Integer warehouseId;

   @QField(possibleValueSourceName = WmsClient.TABLE_NAME)
   private Integer clientId;

   @QField(possibleValueSourceName = BillingActivityType.NAME, label = "Activity Type")
   private Integer activityTypeId;

   @QField()
   private Instant activityDate;

   @QField()
   private BigDecimal quantity;

   @QField(maxLength = 50)
   private String referenceType;

   @QField()
   private Integer referenceId;

   @QField(possibleValueSourceName = WmsBillingRate.TABLE_NAME)
   private Integer rateId;

   @QField()
   private BigDecimal unitRate;

   @QField()
   private BigDecimal totalCharge;

   @QField(possibleValueSourceName = WmsInvoice.TABLE_NAME)
   private Integer invoiceId;

   @QField()
   private Boolean isBilled;

   @QField(possibleValueSourceName = WmsTask.TABLE_NAME)
   private Integer taskId;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsBillingActivity()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsBillingActivity(QRecord record)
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
   public WmsBillingActivity withId(Integer id)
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
   public WmsBillingActivity withWarehouseId(Integer warehouseId)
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
   public WmsBillingActivity withClientId(Integer clientId)
   {
      this.clientId = clientId;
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
   public WmsBillingActivity withActivityTypeId(Integer activityTypeId)
   {
      this.activityTypeId = activityTypeId;
      return (this);
   }

   /*******************************************************************************
    ** Return the activity date.
    ******************************************************************************/
   public Instant getActivityDate()
   {
      return (this.activityDate);
   }

   /*******************************************************************************
    ** Set the activity date.
    ******************************************************************************/
   public void setActivityDate(Instant activityDate)
   {
      this.activityDate = activityDate;
   }

   /*******************************************************************************
    ** Set the activity date and return this record.
    ******************************************************************************/
   public WmsBillingActivity withActivityDate(Instant activityDate)
   {
      this.activityDate = activityDate;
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
   public WmsBillingActivity withQuantity(BigDecimal quantity)
   {
      this.quantity = quantity;
      return (this);
   }

   /*******************************************************************************
    ** Return the reference type.
    ******************************************************************************/
   public String getReferenceType()
   {
      return (this.referenceType);
   }

   /*******************************************************************************
    ** Set the reference type.
    ******************************************************************************/
   public void setReferenceType(String referenceType)
   {
      this.referenceType = referenceType;
   }

   /*******************************************************************************
    ** Set the reference type and return this record.
    ******************************************************************************/
   public WmsBillingActivity withReferenceType(String referenceType)
   {
      this.referenceType = referenceType;
      return (this);
   }

   /*******************************************************************************
    ** Return the reference ID.
    ******************************************************************************/
   public Integer getReferenceId()
   {
      return (this.referenceId);
   }

   /*******************************************************************************
    ** Set the reference ID.
    ******************************************************************************/
   public void setReferenceId(Integer referenceId)
   {
      this.referenceId = referenceId;
   }

   /*******************************************************************************
    ** Set the reference ID and return this record.
    ******************************************************************************/
   public WmsBillingActivity withReferenceId(Integer referenceId)
   {
      this.referenceId = referenceId;
      return (this);
   }

   /*******************************************************************************
    ** Return the rate ID.
    ******************************************************************************/
   public Integer getRateId()
   {
      return (this.rateId);
   }

   /*******************************************************************************
    ** Set the rate ID.
    ******************************************************************************/
   public void setRateId(Integer rateId)
   {
      this.rateId = rateId;
   }

   /*******************************************************************************
    ** Set the rate ID and return this record.
    ******************************************************************************/
   public WmsBillingActivity withRateId(Integer rateId)
   {
      this.rateId = rateId;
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
   public WmsBillingActivity withUnitRate(BigDecimal unitRate)
   {
      this.unitRate = unitRate;
      return (this);
   }

   /*******************************************************************************
    ** Return the total charge.
    ******************************************************************************/
   public BigDecimal getTotalCharge()
   {
      return (this.totalCharge);
   }

   /*******************************************************************************
    ** Set the total charge.
    ******************************************************************************/
   public void setTotalCharge(BigDecimal totalCharge)
   {
      this.totalCharge = totalCharge;
   }

   /*******************************************************************************
    ** Set the total charge and return this record.
    ******************************************************************************/
   public WmsBillingActivity withTotalCharge(BigDecimal totalCharge)
   {
      this.totalCharge = totalCharge;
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
   public WmsBillingActivity withInvoiceId(Integer invoiceId)
   {
      this.invoiceId = invoiceId;
      return (this);
   }

   /*******************************************************************************
    ** Return the is billed.
    ******************************************************************************/
   public Boolean getIsBilled()
   {
      return (this.isBilled);
   }

   /*******************************************************************************
    ** Set the is billed.
    ******************************************************************************/
   public void setIsBilled(Boolean isBilled)
   {
      this.isBilled = isBilled;
   }

   /*******************************************************************************
    ** Set the is billed and return this record.
    ******************************************************************************/
   public WmsBillingActivity withIsBilled(Boolean isBilled)
   {
      this.isBilled = isBilled;
      return (this);
   }

   /*******************************************************************************
    ** Return the task ID.
    ******************************************************************************/
   public Integer getTaskId()
   {
      return (this.taskId);
   }

   /*******************************************************************************
    ** Set the task ID.
    ******************************************************************************/
   public void setTaskId(Integer taskId)
   {
      this.taskId = taskId;
   }

   /*******************************************************************************
    ** Set the task ID and return this record.
    ******************************************************************************/
   public WmsBillingActivity withTaskId(Integer taskId)
   {
      this.taskId = taskId;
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
   public WmsBillingActivity withCreateDate(Instant createDate)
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
   public WmsBillingActivity withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
