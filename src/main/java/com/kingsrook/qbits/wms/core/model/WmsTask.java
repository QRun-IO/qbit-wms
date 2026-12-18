/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.core.model;


import java.math.BigDecimal;
import java.time.Instant;
import com.kingsrook.qbits.wms.core.enums.EquipmentType;
import com.kingsrook.qbits.wms.core.enums.TaskStatus;
import com.kingsrook.qbits.wms.core.enums.TaskType;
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
 ** QRecord Entity for WmsTask table -- the central work execution entity.
 *******************************************************************************/
@QMetaDataProducingEntity(
   producePossibleValueSource = true,
   produceTableMetaData = true,
   tableMetaDataCustomizer = WmsTask.TableMetaDataCustomizer.class
)
public class WmsTask extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsTask";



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
            .withIcon(new QIcon().withName("assignment"))
            .withRecordLabelFormat("%s")
            .withRecordLabelFields("id")
            .withSection(new QFieldSection("taskInfo", "Task Info", new QIcon("info"), Tier.T1,
               java.util.List.of("id", "warehouseId", "clientId", "taskTypeId", "taskStatusId", "priority", "equipmentTypeId")))
            .withSection(new QFieldSection("what", "What", new QIcon("inventory_2"), Tier.T2,
               java.util.List.of("itemId", "quantityRequested", "quantityCompleted", "lotNumber", "serialNumber", "lpnId")))
            .withSection(new QFieldSection("where", "Where", new QIcon("place"), Tier.T2,
               java.util.List.of("sourceLocationId", "destinationLocationId", "zoneId")))
            .withSection(new QFieldSection("who", "Who", new QIcon("person"), Tier.T2,
               java.util.List.of("assignedTo", "assignedDate", "startedDate", "completedDate", "completedBy")))
            .withSection(new QFieldSection("grouping", "Grouping", new QIcon("workspaces"), Tier.T2,
               java.util.List.of("waveId", "taskGroupId", "sequence")))
            .withSection(new QFieldSection("references", "References", new QIcon("link"), Tier.T2,
               java.util.List.of("referenceType", "referenceId", "orderId", "orderLineId", "receiptId", "receiptLineId", "cycleCountId", "returnAuthorizationId")))
            .withSection(new QFieldSection("countSpecific", "Count Specific", new QIcon("exposure"), Tier.T2,
               java.util.List.of("expectedQuantity", "countedQuantity", "variance", "isBlindCount", "recountRequired")))
            .withSection(new QFieldSection("notes", "Notes", new QIcon("notes"), Tier.T2,
               java.util.List.of("notes", "shortReason")))
            .withSection(SectionFactory.defaultT3("createDate", "modifyDate"));

         // Scope lpnId choices to the selected warehouseId.
         table.getField("lpnId").withPossibleValueSourceFilter(new QQueryFilter(
            new QFilterCriteria("warehouseId", QCriteriaOperator.EQUALS, "${input.warehouseId}")));

         // Scope sourceLocationId choices to the selected warehouseId.
         table.getField("sourceLocationId").withPossibleValueSourceFilter(new QQueryFilter(
            new QFilterCriteria("warehouseId", QCriteriaOperator.EQUALS, "${input.warehouseId}")));

         // Scope destinationLocationId choices to the selected warehouseId.
         table.getField("destinationLocationId").withPossibleValueSourceFilter(new QQueryFilter(
            new QFilterCriteria("warehouseId", QCriteriaOperator.EQUALS, "${input.warehouseId}")));

         // Scope zoneId choices to the selected warehouseId.
         table.getField("zoneId").withPossibleValueSourceFilter(new QQueryFilter(
            new QFilterCriteria("warehouseId", QCriteriaOperator.EQUALS, "${input.warehouseId}")));

         return (table);
      }
   }



   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = WmsWarehouse.TABLE_NAME)
   private Integer warehouseId;

   @QField(possibleValueSourceName = WmsClient.TABLE_NAME)
   private Integer clientId;

   @QField(isRequired = true, possibleValueSourceName = TaskType.NAME, label = "Task Type")
   private Integer taskTypeId;

   @QField(isRequired = true, possibleValueSourceName = TaskStatus.NAME, label = "Status")
   private Integer taskStatusId;

   @QField()
   private Integer priority;

   @QField(possibleValueSourceName = WmsItem.TABLE_NAME)
   private Integer itemId;

   @QField()
   private BigDecimal quantityRequested;

   @QField()
   private BigDecimal quantityCompleted;

   @QField(maxLength = 50)
   private String lotNumber;

   @QField(maxLength = 50)
   private String serialNumber;

   @QField(possibleValueSourceName = WmsLicensePlate.TABLE_NAME)
   private Integer lpnId;

   @QField(possibleValueSourceName = WmsLocation.TABLE_NAME, label = "Source Location")
   private Integer sourceLocationId;

   @QField(possibleValueSourceName = WmsLocation.TABLE_NAME, label = "Destination Location")
   private Integer destinationLocationId;

   @QField(possibleValueSourceName = "wmsZone")
   private Integer zoneId;

   @QField(maxLength = 100)
   private String assignedTo;

   @QField()
   private Instant assignedDate;

   @QField()
   private Instant startedDate;

   @QField()
   private Instant completedDate;

   @QField(maxLength = 100)
   private String completedBy;

   @QField()
   private Integer waveId;

   @QField(maxLength = 50)
   private String taskGroupId;

   @QField()
   private Integer sequence;

   @QField(possibleValueSourceName = EquipmentType.NAME, label = "Equipment Type")
   private Integer equipmentTypeId;

   @QField(maxLength = 50)
   private String referenceType;

   @QField()
   private Integer referenceId;

   @QField()
   private Integer orderId;

   @QField()
   private Integer orderLineId;

   @QField()
   private Integer receiptId;

   @QField()
   private Integer receiptLineId;

   @QField()
   private Integer cycleCountId;

   @QField()
   private Integer returnAuthorizationId;

   @QField()
   private BigDecimal expectedQuantity;

   @QField()
   private BigDecimal countedQuantity;

   @QField()
   private BigDecimal variance;

   @QField()
   private Boolean isBlindCount;

   @QField()
   private Boolean recountRequired;

   @QField(maxLength = 500)
   private String notes;

   @QField(maxLength = 250)
   private String shortReason;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsTask()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsTask(QRecord record)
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
   public WmsTask withId(Integer id)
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
   public WmsTask withWarehouseId(Integer warehouseId)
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
   public WmsTask withClientId(Integer clientId)
   {
      this.clientId = clientId;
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
   public WmsTask withTaskTypeId(Integer taskTypeId)
   {
      this.taskTypeId = taskTypeId;
      return (this);
   }

   /*******************************************************************************
    ** Return the task status ID.
    ******************************************************************************/
   public Integer getTaskStatusId()
   {
      return (this.taskStatusId);
   }

   /*******************************************************************************
    ** Set the task status ID.
    ******************************************************************************/
   public void setTaskStatusId(Integer taskStatusId)
   {
      this.taskStatusId = taskStatusId;
   }

   /*******************************************************************************
    ** Set the task status ID and return this record.
    ******************************************************************************/
   public WmsTask withTaskStatusId(Integer taskStatusId)
   {
      this.taskStatusId = taskStatusId;
      return (this);
   }

   /*******************************************************************************
    ** Return the priority.
    ******************************************************************************/
   public Integer getPriority()
   {
      return (this.priority);
   }

   /*******************************************************************************
    ** Set the priority.
    ******************************************************************************/
   public void setPriority(Integer priority)
   {
      this.priority = priority;
   }

   /*******************************************************************************
    ** Set the priority and return this record.
    ******************************************************************************/
   public WmsTask withPriority(Integer priority)
   {
      this.priority = priority;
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
   public WmsTask withItemId(Integer itemId)
   {
      this.itemId = itemId;
      return (this);
   }

   /*******************************************************************************
    ** Return the quantity requested.
    ******************************************************************************/
   public BigDecimal getQuantityRequested()
   {
      return (this.quantityRequested);
   }

   /*******************************************************************************
    ** Set the quantity requested.
    ******************************************************************************/
   public void setQuantityRequested(BigDecimal quantityRequested)
   {
      this.quantityRequested = quantityRequested;
   }

   /*******************************************************************************
    ** Set the quantity requested and return this record.
    ******************************************************************************/
   public WmsTask withQuantityRequested(BigDecimal quantityRequested)
   {
      this.quantityRequested = quantityRequested;
      return (this);
   }

   /*******************************************************************************
    ** Return the quantity completed.
    ******************************************************************************/
   public BigDecimal getQuantityCompleted()
   {
      return (this.quantityCompleted);
   }

   /*******************************************************************************
    ** Set the quantity completed.
    ******************************************************************************/
   public void setQuantityCompleted(BigDecimal quantityCompleted)
   {
      this.quantityCompleted = quantityCompleted;
   }

   /*******************************************************************************
    ** Set the quantity completed and return this record.
    ******************************************************************************/
   public WmsTask withQuantityCompleted(BigDecimal quantityCompleted)
   {
      this.quantityCompleted = quantityCompleted;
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
   public WmsTask withLotNumber(String lotNumber)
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
   public WmsTask withSerialNumber(String serialNumber)
   {
      this.serialNumber = serialNumber;
      return (this);
   }

   /*******************************************************************************
    ** Return the lpn ID.
    ******************************************************************************/
   public Integer getLpnId()
   {
      return (this.lpnId);
   }

   /*******************************************************************************
    ** Set the lpn ID.
    ******************************************************************************/
   public void setLpnId(Integer lpnId)
   {
      this.lpnId = lpnId;
   }

   /*******************************************************************************
    ** Set the lpn ID and return this record.
    ******************************************************************************/
   public WmsTask withLpnId(Integer lpnId)
   {
      this.lpnId = lpnId;
      return (this);
   }

   /*******************************************************************************
    ** Return the source location ID.
    ******************************************************************************/
   public Integer getSourceLocationId()
   {
      return (this.sourceLocationId);
   }

   /*******************************************************************************
    ** Set the source location ID.
    ******************************************************************************/
   public void setSourceLocationId(Integer sourceLocationId)
   {
      this.sourceLocationId = sourceLocationId;
   }

   /*******************************************************************************
    ** Set the source location ID and return this record.
    ******************************************************************************/
   public WmsTask withSourceLocationId(Integer sourceLocationId)
   {
      this.sourceLocationId = sourceLocationId;
      return (this);
   }

   /*******************************************************************************
    ** Return the destination location ID.
    ******************************************************************************/
   public Integer getDestinationLocationId()
   {
      return (this.destinationLocationId);
   }

   /*******************************************************************************
    ** Set the destination location ID.
    ******************************************************************************/
   public void setDestinationLocationId(Integer destinationLocationId)
   {
      this.destinationLocationId = destinationLocationId;
   }

   /*******************************************************************************
    ** Set the destination location ID and return this record.
    ******************************************************************************/
   public WmsTask withDestinationLocationId(Integer destinationLocationId)
   {
      this.destinationLocationId = destinationLocationId;
      return (this);
   }

   /*******************************************************************************
    ** Return the zone ID.
    ******************************************************************************/
   public Integer getZoneId()
   {
      return (this.zoneId);
   }

   /*******************************************************************************
    ** Set the zone ID.
    ******************************************************************************/
   public void setZoneId(Integer zoneId)
   {
      this.zoneId = zoneId;
   }

   /*******************************************************************************
    ** Set the zone ID and return this record.
    ******************************************************************************/
   public WmsTask withZoneId(Integer zoneId)
   {
      this.zoneId = zoneId;
      return (this);
   }

   /*******************************************************************************
    ** Return the assigned to.
    ******************************************************************************/
   public String getAssignedTo()
   {
      return (this.assignedTo);
   }

   /*******************************************************************************
    ** Set the assigned to.
    ******************************************************************************/
   public void setAssignedTo(String assignedTo)
   {
      this.assignedTo = assignedTo;
   }

   /*******************************************************************************
    ** Set the assigned to and return this record.
    ******************************************************************************/
   public WmsTask withAssignedTo(String assignedTo)
   {
      this.assignedTo = assignedTo;
      return (this);
   }

   /*******************************************************************************
    ** Return the assigned date.
    ******************************************************************************/
   public Instant getAssignedDate()
   {
      return (this.assignedDate);
   }

   /*******************************************************************************
    ** Set the assigned date.
    ******************************************************************************/
   public void setAssignedDate(Instant assignedDate)
   {
      this.assignedDate = assignedDate;
   }

   /*******************************************************************************
    ** Set the assigned date and return this record.
    ******************************************************************************/
   public WmsTask withAssignedDate(Instant assignedDate)
   {
      this.assignedDate = assignedDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the started date.
    ******************************************************************************/
   public Instant getStartedDate()
   {
      return (this.startedDate);
   }

   /*******************************************************************************
    ** Set the started date.
    ******************************************************************************/
   public void setStartedDate(Instant startedDate)
   {
      this.startedDate = startedDate;
   }

   /*******************************************************************************
    ** Set the started date and return this record.
    ******************************************************************************/
   public WmsTask withStartedDate(Instant startedDate)
   {
      this.startedDate = startedDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the completed date.
    ******************************************************************************/
   public Instant getCompletedDate()
   {
      return (this.completedDate);
   }

   /*******************************************************************************
    ** Set the completed date.
    ******************************************************************************/
   public void setCompletedDate(Instant completedDate)
   {
      this.completedDate = completedDate;
   }

   /*******************************************************************************
    ** Set the completed date and return this record.
    ******************************************************************************/
   public WmsTask withCompletedDate(Instant completedDate)
   {
      this.completedDate = completedDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the completed by.
    ******************************************************************************/
   public String getCompletedBy()
   {
      return (this.completedBy);
   }

   /*******************************************************************************
    ** Set the completed by.
    ******************************************************************************/
   public void setCompletedBy(String completedBy)
   {
      this.completedBy = completedBy;
   }

   /*******************************************************************************
    ** Set the completed by and return this record.
    ******************************************************************************/
   public WmsTask withCompletedBy(String completedBy)
   {
      this.completedBy = completedBy;
      return (this);
   }

   /*******************************************************************************
    ** Return the wave ID.
    ******************************************************************************/
   public Integer getWaveId()
   {
      return (this.waveId);
   }

   /*******************************************************************************
    ** Set the wave ID.
    ******************************************************************************/
   public void setWaveId(Integer waveId)
   {
      this.waveId = waveId;
   }

   /*******************************************************************************
    ** Set the wave ID and return this record.
    ******************************************************************************/
   public WmsTask withWaveId(Integer waveId)
   {
      this.waveId = waveId;
      return (this);
   }

   /*******************************************************************************
    ** Return the task group ID.
    ******************************************************************************/
   public String getTaskGroupId()
   {
      return (this.taskGroupId);
   }

   /*******************************************************************************
    ** Set the task group ID.
    ******************************************************************************/
   public void setTaskGroupId(String taskGroupId)
   {
      this.taskGroupId = taskGroupId;
   }

   /*******************************************************************************
    ** Set the task group ID and return this record.
    ******************************************************************************/
   public WmsTask withTaskGroupId(String taskGroupId)
   {
      this.taskGroupId = taskGroupId;
      return (this);
   }

   /*******************************************************************************
    ** Return the sequence.
    ******************************************************************************/
   public Integer getSequence()
   {
      return (this.sequence);
   }

   /*******************************************************************************
    ** Set the sequence.
    ******************************************************************************/
   public void setSequence(Integer sequence)
   {
      this.sequence = sequence;
   }

   /*******************************************************************************
    ** Set the sequence and return this record.
    ******************************************************************************/
   public WmsTask withSequence(Integer sequence)
   {
      this.sequence = sequence;
      return (this);
   }

   /*******************************************************************************
    ** Return the equipment type ID.
    ******************************************************************************/
   public Integer getEquipmentTypeId()
   {
      return (this.equipmentTypeId);
   }

   /*******************************************************************************
    ** Set the equipment type ID.
    ******************************************************************************/
   public void setEquipmentTypeId(Integer equipmentTypeId)
   {
      this.equipmentTypeId = equipmentTypeId;
   }

   /*******************************************************************************
    ** Set the equipment type ID and return this record.
    ******************************************************************************/
   public WmsTask withEquipmentTypeId(Integer equipmentTypeId)
   {
      this.equipmentTypeId = equipmentTypeId;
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
   public WmsTask withReferenceType(String referenceType)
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
   public WmsTask withReferenceId(Integer referenceId)
   {
      this.referenceId = referenceId;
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
   public WmsTask withOrderId(Integer orderId)
   {
      this.orderId = orderId;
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
   public WmsTask withOrderLineId(Integer orderLineId)
   {
      this.orderLineId = orderLineId;
      return (this);
   }

   /*******************************************************************************
    ** Return the receipt ID.
    ******************************************************************************/
   public Integer getReceiptId()
   {
      return (this.receiptId);
   }

   /*******************************************************************************
    ** Set the receipt ID.
    ******************************************************************************/
   public void setReceiptId(Integer receiptId)
   {
      this.receiptId = receiptId;
   }

   /*******************************************************************************
    ** Set the receipt ID and return this record.
    ******************************************************************************/
   public WmsTask withReceiptId(Integer receiptId)
   {
      this.receiptId = receiptId;
      return (this);
   }

   /*******************************************************************************
    ** Return the receipt line ID.
    ******************************************************************************/
   public Integer getReceiptLineId()
   {
      return (this.receiptLineId);
   }

   /*******************************************************************************
    ** Set the receipt line ID.
    ******************************************************************************/
   public void setReceiptLineId(Integer receiptLineId)
   {
      this.receiptLineId = receiptLineId;
   }

   /*******************************************************************************
    ** Set the receipt line ID and return this record.
    ******************************************************************************/
   public WmsTask withReceiptLineId(Integer receiptLineId)
   {
      this.receiptLineId = receiptLineId;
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
   public WmsTask withCycleCountId(Integer cycleCountId)
   {
      this.cycleCountId = cycleCountId;
      return (this);
   }

   /*******************************************************************************
    ** Return the return authorization ID.
    ******************************************************************************/
   public Integer getReturnAuthorizationId()
   {
      return (this.returnAuthorizationId);
   }

   /*******************************************************************************
    ** Set the return authorization ID.
    ******************************************************************************/
   public void setReturnAuthorizationId(Integer returnAuthorizationId)
   {
      this.returnAuthorizationId = returnAuthorizationId;
   }

   /*******************************************************************************
    ** Set the return authorization ID and return this record.
    ******************************************************************************/
   public WmsTask withReturnAuthorizationId(Integer returnAuthorizationId)
   {
      this.returnAuthorizationId = returnAuthorizationId;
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
   public WmsTask withExpectedQuantity(BigDecimal expectedQuantity)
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
   public WmsTask withCountedQuantity(BigDecimal countedQuantity)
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
   public WmsTask withVariance(BigDecimal variance)
   {
      this.variance = variance;
      return (this);
   }

   /*******************************************************************************
    ** Return the is blind count.
    ******************************************************************************/
   public Boolean getIsBlindCount()
   {
      return (this.isBlindCount);
   }

   /*******************************************************************************
    ** Set the is blind count.
    ******************************************************************************/
   public void setIsBlindCount(Boolean isBlindCount)
   {
      this.isBlindCount = isBlindCount;
   }

   /*******************************************************************************
    ** Set the is blind count and return this record.
    ******************************************************************************/
   public WmsTask withIsBlindCount(Boolean isBlindCount)
   {
      this.isBlindCount = isBlindCount;
      return (this);
   }

   /*******************************************************************************
    ** Return the recount required.
    ******************************************************************************/
   public Boolean getRecountRequired()
   {
      return (this.recountRequired);
   }

   /*******************************************************************************
    ** Set the recount required.
    ******************************************************************************/
   public void setRecountRequired(Boolean recountRequired)
   {
      this.recountRequired = recountRequired;
   }

   /*******************************************************************************
    ** Set the recount required and return this record.
    ******************************************************************************/
   public WmsTask withRecountRequired(Boolean recountRequired)
   {
      this.recountRequired = recountRequired;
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
   public WmsTask withNotes(String notes)
   {
      this.notes = notes;
      return (this);
   }

   /*******************************************************************************
    ** Return the short reason.
    ******************************************************************************/
   public String getShortReason()
   {
      return (this.shortReason);
   }

   /*******************************************************************************
    ** Set the short reason.
    ******************************************************************************/
   public void setShortReason(String shortReason)
   {
      this.shortReason = shortReason;
   }

   /*******************************************************************************
    ** Set the short reason and return this record.
    ******************************************************************************/
   public WmsTask withShortReason(String shortReason)
   {
      this.shortReason = shortReason;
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
   public WmsTask withCreateDate(Instant createDate)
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
   public WmsTask withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
