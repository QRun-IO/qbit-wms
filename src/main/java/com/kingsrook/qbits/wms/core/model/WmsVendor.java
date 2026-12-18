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
 ** QRecord Entity for WmsVendor table.
 *******************************************************************************/
@QMetaDataProducingEntity(producePossibleValueSource = true, produceTableMetaData = true)
public class WmsVendor extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsVendor";

   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, maxLength = 20)
   private String code;

   @QField(isRequired = true, maxLength = 100)
   private String name;

   @QField(maxLength = 100)
   private String contactName;

   @QField(maxLength = 200)
   private String contactEmail;

   @QField(maxLength = 30)
   private String contactPhone;

   @QField()
   private Integer defaultLeadTimeDays;

   @QField()
   private Boolean isActive;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsVendor()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsVendor(QRecord record)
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
   public WmsVendor withId(Integer id)
   {
      this.id = id;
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
   public WmsVendor withCode(String code)
   {
      this.code = code;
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
   public WmsVendor withName(String name)
   {
      this.name = name;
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
   public WmsVendor withContactName(String contactName)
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
   public WmsVendor withContactEmail(String contactEmail)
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
   public WmsVendor withContactPhone(String contactPhone)
   {
      this.contactPhone = contactPhone;
      return (this);
   }

   /*******************************************************************************
    ** Return the default lead time days.
    ******************************************************************************/
   public Integer getDefaultLeadTimeDays()
   {
      return (this.defaultLeadTimeDays);
   }

   /*******************************************************************************
    ** Set the default lead time days.
    ******************************************************************************/
   public void setDefaultLeadTimeDays(Integer defaultLeadTimeDays)
   {
      this.defaultLeadTimeDays = defaultLeadTimeDays;
   }

   /*******************************************************************************
    ** Set the default lead time days and return this record.
    ******************************************************************************/
   public WmsVendor withDefaultLeadTimeDays(Integer defaultLeadTimeDays)
   {
      this.defaultLeadTimeDays = defaultLeadTimeDays;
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
   public WmsVendor withIsActive(Boolean isActive)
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
   public WmsVendor withCreateDate(Instant createDate)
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
   public WmsVendor withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
