/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.core.model;


import java.time.Instant;
import com.kingsrook.qbits.wms.core.enums.CycleCountStatus;
import com.kingsrook.qbits.wms.core.enums.CycleCountType;
import com.kingsrook.qqq.backend.core.exceptions.QException;
import com.kingsrook.qqq.backend.core.model.data.QField;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import com.kingsrook.qqq.backend.core.model.data.QRecordEntity;
import com.kingsrook.qqq.backend.core.model.metadata.QInstance;
import com.kingsrook.qqq.backend.core.model.metadata.joins.QJoinMetaData;
import com.kingsrook.qqq.backend.core.model.metadata.layout.QIcon;
import com.kingsrook.qqq.backend.core.model.metadata.producers.MetaDataCustomizerInterface;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.ChildJoin;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.ChildRecordListWidget;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.ChildTable;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.QMetaDataProducingEntity;
import com.kingsrook.qqq.backend.core.model.metadata.tables.QTableMetaData;
import com.kingsrook.qqq.backend.core.model.metadata.tables.SectionFactory;


/*******************************************************************************
 ** QRecord Entity for WmsCycleCount table.
 *******************************************************************************/
@QMetaDataProducingEntity(
   producePossibleValueSource = true,
   produceTableMetaData = true,
   tableMetaDataCustomizer = WmsCycleCount.TableMetaDataCustomizer.class,
   childTables = {
      @ChildTable(
         childTableEntityClass = WmsCycleCountLine.class,
         joinFieldName = "cycleCountId",
         childJoin = @ChildJoin(enabled = true),
         childRecordListWidget = @ChildRecordListWidget(label = "Count Lines", enabled = true, maxRows = 100))
   }
)
public class WmsCycleCount extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsCycleCount";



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
         String lineChildJoinName = QJoinMetaData.makeInferredJoinName(WmsCycleCount.TABLE_NAME, WmsCycleCountLine.TABLE_NAME);

         table
            .withIcon(new QIcon().withName("exposure"))
            .withRecordLabelFormat("%s")
            .withRecordLabelFields("id")
            .withSection(SectionFactory.defaultT1("id", "warehouseId", "clientId", "countTypeId", "cycleCountStatusId", "assignedTo"))
            .withSection(SectionFactory.defaultT2("plannedDate", "startedDate", "completedDate", "notes"))
            .withSection(SectionFactory.customT2("countLines", new QIcon("list")).withWidgetName(lineChildJoinName))
            .withSection(SectionFactory.defaultT3("createDate", "modifyDate"));

         return (table);
      }
   }



   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = WmsWarehouse.TABLE_NAME)
   private Integer warehouseId;

   @QField(possibleValueSourceName = WmsClient.TABLE_NAME)
   private Integer clientId;

   @QField(isRequired = true, possibleValueSourceName = CycleCountType.NAME, label = "Count Type")
   private Integer countTypeId;

   @QField(isRequired = true, possibleValueSourceName = CycleCountStatus.NAME, label = "Status")
   private Integer cycleCountStatusId;

   @QField()
   private Instant plannedDate;

   @QField()
   private Instant startedDate;

   @QField()
   private Instant completedDate;

   @QField(maxLength = 100)
   private String assignedTo;

   @QField(maxLength = 500)
   private String notes;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsCycleCount()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsCycleCount(QRecord record)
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
   public WmsCycleCount withId(Integer id)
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
   public WmsCycleCount withWarehouseId(Integer warehouseId)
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
   public WmsCycleCount withClientId(Integer clientId)
   {
      this.clientId = clientId;
      return (this);
   }

   /*******************************************************************************
    ** Return the count type ID.
    ******************************************************************************/
   public Integer getCountTypeId()
   {
      return (this.countTypeId);
   }

   /*******************************************************************************
    ** Set the count type ID.
    ******************************************************************************/
   public void setCountTypeId(Integer countTypeId)
   {
      this.countTypeId = countTypeId;
   }

   /*******************************************************************************
    ** Set the count type ID and return this record.
    ******************************************************************************/
   public WmsCycleCount withCountTypeId(Integer countTypeId)
   {
      this.countTypeId = countTypeId;
      return (this);
   }

   /*******************************************************************************
    ** Return the cycle count status ID.
    ******************************************************************************/
   public Integer getCycleCountStatusId()
   {
      return (this.cycleCountStatusId);
   }

   /*******************************************************************************
    ** Set the cycle count status ID.
    ******************************************************************************/
   public void setCycleCountStatusId(Integer cycleCountStatusId)
   {
      this.cycleCountStatusId = cycleCountStatusId;
   }

   /*******************************************************************************
    ** Set the cycle count status ID and return this record.
    ******************************************************************************/
   public WmsCycleCount withCycleCountStatusId(Integer cycleCountStatusId)
   {
      this.cycleCountStatusId = cycleCountStatusId;
      return (this);
   }

   /*******************************************************************************
    ** Return the planned date.
    ******************************************************************************/
   public Instant getPlannedDate()
   {
      return (this.plannedDate);
   }

   /*******************************************************************************
    ** Set the planned date.
    ******************************************************************************/
   public void setPlannedDate(Instant plannedDate)
   {
      this.plannedDate = plannedDate;
   }

   /*******************************************************************************
    ** Set the planned date and return this record.
    ******************************************************************************/
   public WmsCycleCount withPlannedDate(Instant plannedDate)
   {
      this.plannedDate = plannedDate;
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
   public WmsCycleCount withStartedDate(Instant startedDate)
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
   public WmsCycleCount withCompletedDate(Instant completedDate)
   {
      this.completedDate = completedDate;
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
   public WmsCycleCount withAssignedTo(String assignedTo)
   {
      this.assignedTo = assignedTo;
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
   public WmsCycleCount withNotes(String notes)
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
   public WmsCycleCount withCreateDate(Instant createDate)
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
   public WmsCycleCount withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
