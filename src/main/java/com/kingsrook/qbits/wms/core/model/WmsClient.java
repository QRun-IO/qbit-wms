/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.core.model;


import java.time.Instant;
import com.kingsrook.qqq.backend.core.model.data.QField;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import com.kingsrook.qqq.backend.core.model.data.QRecordEntity;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.QMetaDataProducingEntity;


/*******************************************************************************
 ** QRecord Entity for WmsClient table (3PL client/tenant).
 *******************************************************************************/
@QMetaDataProducingEntity(producePossibleValueSource = true, produceTableMetaData = true)
public class WmsClient extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsClient";

   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, maxLength = 100)
   private String name;

   @QField(isRequired = true, maxLength = 20)
   private String code;

   @QField(maxLength = 100)
   private String contactName;

   @QField(maxLength = 200)
   private String contactEmail;

   @QField(maxLength = 30)
   private String contactPhone;

   @QField(maxLength = 200)
   private String billingEmail;

   @QField(maxLength = 100)
   private String defaultCarrier;

   @QField(maxLength = 100)
   private String defaultServiceLevel;

   @QField()
   private Boolean isActive;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsClient()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsClient(QRecord record)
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
   public WmsClient withId(Integer id)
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
   public WmsClient withName(String name)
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
   public WmsClient withCode(String code)
   {
      this.code = code;
      return (this);
   }

   /*******************************************************************************
    ** Return the contact name.
    ******************************************************************************/
   public String getContactName()
   {
      return (this.contactName);
   }

   /*******************************************************************************
    ** Set the contact name.
    ******************************************************************************/
   public void setContactName(String contactName)
   {
      this.contactName = contactName;
   }

   /*******************************************************************************
    ** Set the contact name and return this record.
    ******************************************************************************/
   public WmsClient withContactName(String contactName)
   {
      this.contactName = contactName;
      return (this);
   }

   /*******************************************************************************
    ** Return the contact email.
    ******************************************************************************/
   public String getContactEmail()
   {
      return (this.contactEmail);
   }

   /*******************************************************************************
    ** Set the contact email.
    ******************************************************************************/
   public void setContactEmail(String contactEmail)
   {
      this.contactEmail = contactEmail;
   }

   /*******************************************************************************
    ** Set the contact email and return this record.
    ******************************************************************************/
   public WmsClient withContactEmail(String contactEmail)
   {
      this.contactEmail = contactEmail;
      return (this);
   }

   /*******************************************************************************
    ** Return the contact phone.
    ******************************************************************************/
   public String getContactPhone()
   {
      return (this.contactPhone);
   }

   /*******************************************************************************
    ** Set the contact phone.
    ******************************************************************************/
   public void setContactPhone(String contactPhone)
   {
      this.contactPhone = contactPhone;
   }

   /*******************************************************************************
    ** Set the contact phone and return this record.
    ******************************************************************************/
   public WmsClient withContactPhone(String contactPhone)
   {
      this.contactPhone = contactPhone;
      return (this);
   }

   /*******************************************************************************
    ** Return the billing email.
    ******************************************************************************/
   public String getBillingEmail()
   {
      return (this.billingEmail);
   }

   /*******************************************************************************
    ** Set the billing email.
    ******************************************************************************/
   public void setBillingEmail(String billingEmail)
   {
      this.billingEmail = billingEmail;
   }

   /*******************************************************************************
    ** Set the billing email and return this record.
    ******************************************************************************/
   public WmsClient withBillingEmail(String billingEmail)
   {
      this.billingEmail = billingEmail;
      return (this);
   }

   /*******************************************************************************
    ** Return the default carrier.
    ******************************************************************************/
   public String getDefaultCarrier()
   {
      return (this.defaultCarrier);
   }

   /*******************************************************************************
    ** Set the default carrier.
    ******************************************************************************/
   public void setDefaultCarrier(String defaultCarrier)
   {
      this.defaultCarrier = defaultCarrier;
   }

   /*******************************************************************************
    ** Set the default carrier and return this record.
    ******************************************************************************/
   public WmsClient withDefaultCarrier(String defaultCarrier)
   {
      this.defaultCarrier = defaultCarrier;
      return (this);
   }

   /*******************************************************************************
    ** Return the default service level.
    ******************************************************************************/
   public String getDefaultServiceLevel()
   {
      return (this.defaultServiceLevel);
   }

   /*******************************************************************************
    ** Set the default service level.
    ******************************************************************************/
   public void setDefaultServiceLevel(String defaultServiceLevel)
   {
      this.defaultServiceLevel = defaultServiceLevel;
   }

   /*******************************************************************************
    ** Set the default service level and return this record.
    ******************************************************************************/
   public WmsClient withDefaultServiceLevel(String defaultServiceLevel)
   {
      this.defaultServiceLevel = defaultServiceLevel;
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
   public WmsClient withIsActive(Boolean isActive)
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
   public WmsClient withCreateDate(Instant createDate)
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
   public WmsClient withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
