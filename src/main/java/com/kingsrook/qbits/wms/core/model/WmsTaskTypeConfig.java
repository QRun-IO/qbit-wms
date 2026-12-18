/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.core.model;


import java.time.Instant;
import com.kingsrook.qbits.wms.core.enums.EquipmentType;
import com.kingsrook.qbits.wms.core.enums.TaskType;
import com.kingsrook.qqq.backend.core.model.data.QField;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import com.kingsrook.qqq.backend.core.model.data.QRecordEntity;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.QMetaDataProducingEntity;


/*******************************************************************************
 ** QRecord Entity for WmsTaskTypeConfig table.
 *******************************************************************************/
@QMetaDataProducingEntity(producePossibleValueSource = true, produceTableMetaData = true)
public class WmsTaskTypeConfig extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsTaskTypeConfig";

   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = TaskType.NAME, label = "Task Type")
   private Integer taskTypeId;

   @QField()
   private Integer defaultPriority;

   @QField(possibleValueSourceName = EquipmentType.NAME, label = "Default Equipment Type")
   private Integer defaultEquipmentTypeId;

   @QField()
   private Boolean autoAssignEnabled;

   @QField()
   private Boolean scanSourceLocation;

   @QField()
   private Boolean scanDestinationLocation;

   @QField()
   private Boolean scanItem;

   @QField()
   private Integer escalationMinutes;

   @QField(maxLength = 500)
   private String description;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsTaskTypeConfig()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsTaskTypeConfig(QRecord record)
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
   public WmsTaskTypeConfig withId(Integer id)
   {
      this.id = id;
      return (this);
   }

   /*******************************************************************************
    ** Return the task type ID.
    ******************************************************************************/
   public Integer getTaskTypeId()
   {
      return (this.taskTypeId);
   }

   /*******************************************************************************
    ** Set the task type ID.
    ******************************************************************************/
   public void setTaskTypeId(Integer taskTypeId)
   {
      this.taskTypeId = taskTypeId;
   }

   /*******************************************************************************
    ** Set the task type ID and return this record.
    ******************************************************************************/
   public WmsTaskTypeConfig withTaskTypeId(Integer taskTypeId)
   {
      this.taskTypeId = taskTypeId;
      return (this);
   }

   /*******************************************************************************
    ** Return the default priority.
    ******************************************************************************/
   public Integer getDefaultPriority()
   {
      return (this.defaultPriority);
   }

   /*******************************************************************************
    ** Set the default priority.
    ******************************************************************************/
   public void setDefaultPriority(Integer defaultPriority)
   {
      this.defaultPriority = defaultPriority;
   }

   /*******************************************************************************
    ** Set the default priority and return this record.
    ******************************************************************************/
   public WmsTaskTypeConfig withDefaultPriority(Integer defaultPriority)
   {
      this.defaultPriority = defaultPriority;
      return (this);
   }

   /*******************************************************************************
    ** Return the default equipment type ID.
    ******************************************************************************/
   public Integer getDefaultEquipmentTypeId()
   {
      return (this.defaultEquipmentTypeId);
   }

   /*******************************************************************************
    ** Set the default equipment type ID.
    ******************************************************************************/
   public void setDefaultEquipmentTypeId(Integer defaultEquipmentTypeId)
   {
      this.defaultEquipmentTypeId = defaultEquipmentTypeId;
   }

   /*******************************************************************************
    ** Set the default equipment type ID and return this record.
    ******************************************************************************/
   public WmsTaskTypeConfig withDefaultEquipmentTypeId(Integer defaultEquipmentTypeId)
   {
      this.defaultEquipmentTypeId = defaultEquipmentTypeId;
      return (this);
   }

   /*******************************************************************************
    ** Return the auto assign enabled.
    ******************************************************************************/
   public Boolean getAutoAssignEnabled()
   {
      return (this.autoAssignEnabled);
   }

   /*******************************************************************************
    ** Set the auto assign enabled.
    ******************************************************************************/
   public void setAutoAssignEnabled(Boolean autoAssignEnabled)
   {
      this.autoAssignEnabled = autoAssignEnabled;
   }

   /*******************************************************************************
    ** Set the auto assign enabled and return this record.
    ******************************************************************************/
   public WmsTaskTypeConfig withAutoAssignEnabled(Boolean autoAssignEnabled)
   {
      this.autoAssignEnabled = autoAssignEnabled;
      return (this);
   }

   /*******************************************************************************
    ** Return the scan source location.
    ******************************************************************************/
   public Boolean getScanSourceLocation()
   {
      return (this.scanSourceLocation);
   }

   /*******************************************************************************
    ** Set the scan source location.
    ******************************************************************************/
   public void setScanSourceLocation(Boolean scanSourceLocation)
   {
      this.scanSourceLocation = scanSourceLocation;
   }

   /*******************************************************************************
    ** Set the scan source location and return this record.
    ******************************************************************************/
   public WmsTaskTypeConfig withScanSourceLocation(Boolean scanSourceLocation)
   {
      this.scanSourceLocation = scanSourceLocation;
      return (this);
   }

   /*******************************************************************************
    ** Return the scan destination location.
    ******************************************************************************/
   public Boolean getScanDestinationLocation()
   {
      return (this.scanDestinationLocation);
   }

   /*******************************************************************************
    ** Set the scan destination location.
    ******************************************************************************/
   public void setScanDestinationLocation(Boolean scanDestinationLocation)
   {
      this.scanDestinationLocation = scanDestinationLocation;
   }

   /*******************************************************************************
    ** Set the scan destination location and return this record.
    ******************************************************************************/
   public WmsTaskTypeConfig withScanDestinationLocation(Boolean scanDestinationLocation)
   {
      this.scanDestinationLocation = scanDestinationLocation;
      return (this);
   }

   /*******************************************************************************
    ** Return the scan item.
    ******************************************************************************/
   public Boolean getScanItem()
   {
      return (this.scanItem);
   }

   /*******************************************************************************
    ** Set the scan item.
    ******************************************************************************/
   public void setScanItem(Boolean scanItem)
   {
      this.scanItem = scanItem;
   }

   /*******************************************************************************
    ** Set the scan item and return this record.
    ******************************************************************************/
   public WmsTaskTypeConfig withScanItem(Boolean scanItem)
   {
      this.scanItem = scanItem;
      return (this);
   }

   /*******************************************************************************
    ** Return the escalation minutes.
    ******************************************************************************/
   public Integer getEscalationMinutes()
   {
      return (this.escalationMinutes);
   }

   /*******************************************************************************
    ** Set the escalation minutes.
    ******************************************************************************/
   public void setEscalationMinutes(Integer escalationMinutes)
   {
      this.escalationMinutes = escalationMinutes;
   }

   /*******************************************************************************
    ** Set the escalation minutes and return this record.
    ******************************************************************************/
   public WmsTaskTypeConfig withEscalationMinutes(Integer escalationMinutes)
   {
      this.escalationMinutes = escalationMinutes;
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
   public WmsTaskTypeConfig withDescription(String description)
   {
      this.description = description;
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
   public WmsTaskTypeConfig withCreateDate(Instant createDate)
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
   public WmsTaskTypeConfig withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
