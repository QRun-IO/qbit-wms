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
 ** QRecord Entity for WmsBillingRate table -- defines a per-activity-type rate
 ** within a billing rate card.
 *******************************************************************************/
@QMetaDataProducingEntity(producePossibleValueSource = true, produceTableMetaData = true)
public class WmsBillingRate extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsBillingRate";

   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = WmsBillingRateCard.TABLE_NAME)
   private Integer rateCardId;

   @QField(possibleValueSourceName = BillingActivityType.NAME, label = "Activity Type")
   private Integer activityTypeId;

   @QField(isRequired = true)
   private BigDecimal rate;

   @QField()
   private BigDecimal minimumCharge;

   @QField(maxLength = 500)
   private String notes;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsBillingRate()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsBillingRate(QRecord record)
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
   public WmsBillingRate withId(Integer id)
   {
      this.id = id;
      return (this);
   }

   /*******************************************************************************
    ** Return the rate card ID.
    ******************************************************************************/
   public Integer getRateCardId()
   {
      return (this.rateCardId);
   }

   /*******************************************************************************
    ** Set the rate card ID.
    ******************************************************************************/
   public void setRateCardId(Integer rateCardId)
   {
      this.rateCardId = rateCardId;
   }

   /*******************************************************************************
    ** Set the rate card ID and return this record.
    ******************************************************************************/
   public WmsBillingRate withRateCardId(Integer rateCardId)
   {
      this.rateCardId = rateCardId;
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
   public WmsBillingRate withActivityTypeId(Integer activityTypeId)
   {
      this.activityTypeId = activityTypeId;
      return (this);
   }

   /*******************************************************************************
    ** Return the rate.
    ******************************************************************************/
   public BigDecimal getRate()
   {
      return (this.rate);
   }

   /*******************************************************************************
    ** Set the rate.
    ******************************************************************************/
   public void setRate(BigDecimal rate)
   {
      this.rate = rate;
   }

   /*******************************************************************************
    ** Set the rate and return this record.
    ******************************************************************************/
   public WmsBillingRate withRate(BigDecimal rate)
   {
      this.rate = rate;
      return (this);
   }

   /*******************************************************************************
    ** Return the minimum charge.
    ******************************************************************************/
   public BigDecimal getMinimumCharge()
   {
      return (this.minimumCharge);
   }

   /*******************************************************************************
    ** Set the minimum charge.
    ******************************************************************************/
   public void setMinimumCharge(BigDecimal minimumCharge)
   {
      this.minimumCharge = minimumCharge;
   }

   /*******************************************************************************
    ** Set the minimum charge and return this record.
    ******************************************************************************/
   public WmsBillingRate withMinimumCharge(BigDecimal minimumCharge)
   {
      this.minimumCharge = minimumCharge;
      return (this);
   }

   /*******************************************************************************
    ** Return the notes.
    ******************************************************************************/
   public String getNotes()
   {
      return (this.notes);
   }

   /*******************************************************************************
    ** Set the notes.
    ******************************************************************************/
   public void setNotes(String notes)
   {
      this.notes = notes;
   }

   /*******************************************************************************
    ** Set the notes and return this record.
    ******************************************************************************/
   public WmsBillingRate withNotes(String notes)
   {
      this.notes = notes;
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
   public WmsBillingRate withCreateDate(Instant createDate)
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
   public WmsBillingRate withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
