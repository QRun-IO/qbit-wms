/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.core.model;


import java.math.BigDecimal;
import java.time.Instant;
import com.kingsrook.qqq.backend.core.model.data.QField;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import com.kingsrook.qqq.backend.core.model.data.QRecordEntity;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.QMetaDataProducingEntity;


/*******************************************************************************
 ** QRecord Entity for WmsCycleCountLine table.
 *******************************************************************************/
@QMetaDataProducingEntity(producePossibleValueSource = true, produceTableMetaData = true)
public class WmsCycleCountLine extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsCycleCountLine";

   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = WmsCycleCount.TABLE_NAME)
   private Integer cycleCountId;

   @QField(isRequired = true, possibleValueSourceName = WmsLocation.TABLE_NAME)
   private Integer locationId;

   @QField(isRequired = true, possibleValueSourceName = WmsItem.TABLE_NAME)
   private Integer itemId;

   @QField(maxLength = 50)
   private String lotNumber;

   @QField()
   private BigDecimal expectedQuantity;

   @QField()
   private BigDecimal countedQuantity;

   @QField()
   private BigDecimal variance;

   @QField()
   private Boolean varianceApproved;

   @QField(maxLength = 100)
   private String approvedBy;

   @QField(maxLength = 20)
   private String status;

   @QField()
   private Integer taskId;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsCycleCountLine()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsCycleCountLine(QRecord record)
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
   public WmsCycleCountLine withId(Integer id)
   {
      this.id = id;
      return (this);
   }

   /*******************************************************************************
    ** Return the cycle count ID.
    ******************************************************************************/
   public Integer getCycleCountId()
   {
      return (this.cycleCountId);
   }

   /*******************************************************************************
    ** Set the cycle count ID.
    ******************************************************************************/
   public void setCycleCountId(Integer cycleCountId)
   {
      this.cycleCountId = cycleCountId;
   }

   /*******************************************************************************
    ** Set the cycle count ID and return this record.
    ******************************************************************************/
   public WmsCycleCountLine withCycleCountId(Integer cycleCountId)
   {
      this.cycleCountId = cycleCountId;
      return (this);
   }

   /*******************************************************************************
    ** Return the location ID.
    ******************************************************************************/
   public Integer getLocationId()
   {
      return (this.locationId);
   }

   /*******************************************************************************
    ** Set the location ID.
    ******************************************************************************/
   public void setLocationId(Integer locationId)
   {
      this.locationId = locationId;
   }

   /*******************************************************************************
    ** Set the location ID and return this record.
    ******************************************************************************/
   public WmsCycleCountLine withLocationId(Integer locationId)
   {
      this.locationId = locationId;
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
   public WmsCycleCountLine withItemId(Integer itemId)
   {
      this.itemId = itemId;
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
   public WmsCycleCountLine withLotNumber(String lotNumber)
   {
      this.lotNumber = lotNumber;
      return (this);
   }

   /*******************************************************************************
    ** Return the expected quantity.
    ******************************************************************************/
   public BigDecimal getExpectedQuantity()
   {
      return (this.expectedQuantity);
   }

   /*******************************************************************************
    ** Set the expected quantity.
    ******************************************************************************/
   public void setExpectedQuantity(BigDecimal expectedQuantity)
   {
      this.expectedQuantity = expectedQuantity;
   }

   /*******************************************************************************
    ** Set the expected quantity and return this record.
    ******************************************************************************/
   public WmsCycleCountLine withExpectedQuantity(BigDecimal expectedQuantity)
   {
      this.expectedQuantity = expectedQuantity;
      return (this);
   }

   /*******************************************************************************
    ** Return the counted quantity.
    ******************************************************************************/
   public BigDecimal getCountedQuantity()
   {
      return (this.countedQuantity);
   }

   /*******************************************************************************
    ** Set the counted quantity.
    ******************************************************************************/
   public void setCountedQuantity(BigDecimal countedQuantity)
   {
      this.countedQuantity = countedQuantity;
   }

   /*******************************************************************************
    ** Set the counted quantity and return this record.
    ******************************************************************************/
   public WmsCycleCountLine withCountedQuantity(BigDecimal countedQuantity)
   {
      this.countedQuantity = countedQuantity;
      return (this);
   }

   /*******************************************************************************
    ** Return the variance.
    ******************************************************************************/
   public BigDecimal getVariance()
   {
      return (this.variance);
   }

   /*******************************************************************************
    ** Set the variance.
    ******************************************************************************/
   public void setVariance(BigDecimal variance)
   {
      this.variance = variance;
   }

   /*******************************************************************************
    ** Set the variance and return this record.
    ******************************************************************************/
   public WmsCycleCountLine withVariance(BigDecimal variance)
   {
      this.variance = variance;
      return (this);
   }

   /*******************************************************************************
    ** Return the variance approved.
    ******************************************************************************/
   public Boolean getVarianceApproved()
   {
      return (this.varianceApproved);
   }

   /*******************************************************************************
    ** Set the variance approved.
    ******************************************************************************/
   public void setVarianceApproved(Boolean varianceApproved)
   {
      this.varianceApproved = varianceApproved;
   }

   /*******************************************************************************
    ** Set the variance approved and return this record.
    ******************************************************************************/
   public WmsCycleCountLine withVarianceApproved(Boolean varianceApproved)
   {
      this.varianceApproved = varianceApproved;
      return (this);
   }

   /*******************************************************************************
    ** Return the approved by.
    ******************************************************************************/
   public String getApprovedBy()
   {
      return (this.approvedBy);
   }

   /*******************************************************************************
    ** Set the approved by.
    ******************************************************************************/
   public void setApprovedBy(String approvedBy)
   {
      this.approvedBy = approvedBy;
   }

   /*******************************************************************************
    ** Set the approved by and return this record.
    ******************************************************************************/
   public WmsCycleCountLine withApprovedBy(String approvedBy)
   {
      this.approvedBy = approvedBy;
      return (this);
   }

   /*******************************************************************************
    ** Return the status.
    ******************************************************************************/
   public String getStatus()
   {
      return (this.status);
   }

   /*******************************************************************************
    ** Set the status.
    ******************************************************************************/
   public void setStatus(String status)
   {
      this.status = status;
   }

   /*******************************************************************************
    ** Set the status and return this record.
    ******************************************************************************/
   public WmsCycleCountLine withStatus(String status)
   {
      this.status = status;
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
   public WmsCycleCountLine withTaskId(Integer taskId)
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
   public WmsCycleCountLine withCreateDate(Instant createDate)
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
   public WmsCycleCountLine withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
