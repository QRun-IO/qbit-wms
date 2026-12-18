/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.shipping.model;


import java.time.Instant;
import java.time.LocalDate;
import com.kingsrook.qbits.wms.core.enums.DockAppointmentStatus;
import com.kingsrook.qbits.wms.core.enums.DockAppointmentType;
import com.kingsrook.qbits.wms.core.model.WmsLocation;
import com.kingsrook.qbits.wms.core.model.WmsWarehouse;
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
 ** QRecord Entity for WmsDockAppointment table -- represents a scheduled
 ** inbound or outbound dock appointment for carrier pickup or delivery.
 *******************************************************************************/
@QMetaDataProducingEntity(
   produceTableMetaData = true,
   tableMetaDataCustomizer = WmsDockAppointment.TableMetaDataCustomizer.class
)
public class WmsDockAppointment extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsDockAppointment";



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
            .withIcon(new QIcon().withName("event"))
            .withRecordLabelFormat("APPT-%s")
            .withRecordLabelFields("id")
            .withSection(new QFieldSection("identity", "Identity", new QIcon("badge"), Tier.T1,
               java.util.List.of("id", "appointmentTypeId", "carrierName", "statusId", "scheduledDate")))
            .withSection(new QFieldSection("schedule", "Schedule", new QIcon("schedule"), Tier.T2,
               java.util.List.of("scheduledTimeStart", "scheduledTimeEnd", "actualArrivalTime", "actualDepartureTime")))
            .withSection(new QFieldSection("location", "Location", new QIcon("place"), Tier.T2,
               java.util.List.of("warehouseId", "dockDoorId")))
            .withSection(new QFieldSection("reference", "Reference", new QIcon("link"), Tier.T2,
               java.util.List.of("referenceType", "referenceId", "notes")))
            .withSection(SectionFactory.defaultT3("createDate", "modifyDate"));

         // Scope dockDoorId choices to the selected warehouseId.
         table.getField("dockDoorId").withPossibleValueSourceFilter(new QQueryFilter(
            new QFilterCriteria("warehouseId", QCriteriaOperator.EQUALS, "${input.warehouseId}")));

         return (table);
      }
   }



   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = WmsWarehouse.TABLE_NAME)
   private Integer warehouseId;

   @QField(possibleValueSourceName = WmsLocation.TABLE_NAME, label = "Dock Door")
   private Integer dockDoorId;

   @QField(possibleValueSourceName = DockAppointmentType.NAME, label = "Type")
   private Integer appointmentTypeId;

   @QField(maxLength = 100)
   private String carrierName;

   @QField()
   private LocalDate scheduledDate;

   @QField(maxLength = 10)
   private String scheduledTimeStart;

   @QField(maxLength = 10)
   private String scheduledTimeEnd;

   @QField()
   private Instant actualArrivalTime;

   @QField()
   private Instant actualDepartureTime;

   @QField(possibleValueSourceName = DockAppointmentStatus.NAME, label = "Status")
   private Integer statusId;

   @QField(maxLength = 50)
   private String referenceType;

   @QField()
   private Integer referenceId;

   @QField(maxLength = 2000)
   private String notes;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsDockAppointment()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsDockAppointment(QRecord record)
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
   public WmsDockAppointment withId(Integer id)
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
   public WmsDockAppointment withWarehouseId(Integer warehouseId)
   {
      this.warehouseId = warehouseId;
      return (this);
   }

   /*******************************************************************************
    ** Return the dock door ID.
    ******************************************************************************/
   public Integer getDockDoorId()
   {
      return (this.dockDoorId);
   }

   /*******************************************************************************
    ** Set the dock door ID.
    ******************************************************************************/
   public void setDockDoorId(Integer dockDoorId)
   {
      this.dockDoorId = dockDoorId;
   }

   /*******************************************************************************
    ** Set the dock door ID and return this record.
    ******************************************************************************/
   public WmsDockAppointment withDockDoorId(Integer dockDoorId)
   {
      this.dockDoorId = dockDoorId;
      return (this);
   }

   /*******************************************************************************
    ** Return the appointment type ID.
    ******************************************************************************/
   public Integer getAppointmentTypeId()
   {
      return (this.appointmentTypeId);
   }

   /*******************************************************************************
    ** Set the appointment type ID.
    ******************************************************************************/
   public void setAppointmentTypeId(Integer appointmentTypeId)
   {
      this.appointmentTypeId = appointmentTypeId;
   }

   /*******************************************************************************
    ** Set the appointment type ID and return this record.
    ******************************************************************************/
   public WmsDockAppointment withAppointmentTypeId(Integer appointmentTypeId)
   {
      this.appointmentTypeId = appointmentTypeId;
      return (this);
   }

   /*******************************************************************************
    ** Return the carrier name.
    ******************************************************************************/
   public String getCarrierName()
   {
      return (this.carrierName);
   }

   /*******************************************************************************
    ** Set the carrier name.
    ******************************************************************************/
   public void setCarrierName(String carrierName)
   {
      this.carrierName = carrierName;
   }

   /*******************************************************************************
    ** Set the carrier name and return this record.
    ******************************************************************************/
   public WmsDockAppointment withCarrierName(String carrierName)
   {
      this.carrierName = carrierName;
      return (this);
   }

   /*******************************************************************************
    ** Return the scheduled date.
    ******************************************************************************/
   public LocalDate getScheduledDate()
   {
      return (this.scheduledDate);
   }

   /*******************************************************************************
    ** Set the scheduled date.
    ******************************************************************************/
   public void setScheduledDate(LocalDate scheduledDate)
   {
      this.scheduledDate = scheduledDate;
   }

   /*******************************************************************************
    ** Set the scheduled date and return this record.
    ******************************************************************************/
   public WmsDockAppointment withScheduledDate(LocalDate scheduledDate)
   {
      this.scheduledDate = scheduledDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the scheduled time start.
    ******************************************************************************/
   public String getScheduledTimeStart()
   {
      return (this.scheduledTimeStart);
   }

   /*******************************************************************************
    ** Set the scheduled time start.
    ******************************************************************************/
   public void setScheduledTimeStart(String scheduledTimeStart)
   {
      this.scheduledTimeStart = scheduledTimeStart;
   }

   /*******************************************************************************
    ** Set the scheduled time start and return this record.
    ******************************************************************************/
   public WmsDockAppointment withScheduledTimeStart(String scheduledTimeStart)
   {
      this.scheduledTimeStart = scheduledTimeStart;
      return (this);
   }

   /*******************************************************************************
    ** Return the scheduled time end.
    ******************************************************************************/
   public String getScheduledTimeEnd()
   {
      return (this.scheduledTimeEnd);
   }

   /*******************************************************************************
    ** Set the scheduled time end.
    ******************************************************************************/
   public void setScheduledTimeEnd(String scheduledTimeEnd)
   {
      this.scheduledTimeEnd = scheduledTimeEnd;
   }

   /*******************************************************************************
    ** Set the scheduled time end and return this record.
    ******************************************************************************/
   public WmsDockAppointment withScheduledTimeEnd(String scheduledTimeEnd)
   {
      this.scheduledTimeEnd = scheduledTimeEnd;
      return (this);
   }

   /*******************************************************************************
    ** Return the actual arrival time.
    ******************************************************************************/
   public Instant getActualArrivalTime()
   {
      return (this.actualArrivalTime);
   }

   /*******************************************************************************
    ** Set the actual arrival time.
    ******************************************************************************/
   public void setActualArrivalTime(Instant actualArrivalTime)
   {
      this.actualArrivalTime = actualArrivalTime;
   }

   /*******************************************************************************
    ** Set the actual arrival time and return this record.
    ******************************************************************************/
   public WmsDockAppointment withActualArrivalTime(Instant actualArrivalTime)
   {
      this.actualArrivalTime = actualArrivalTime;
      return (this);
   }

   /*******************************************************************************
    ** Return the actual departure time.
    ******************************************************************************/
   public Instant getActualDepartureTime()
   {
      return (this.actualDepartureTime);
   }

   /*******************************************************************************
    ** Set the actual departure time.
    ******************************************************************************/
   public void setActualDepartureTime(Instant actualDepartureTime)
   {
      this.actualDepartureTime = actualDepartureTime;
   }

   /*******************************************************************************
    ** Set the actual departure time and return this record.
    ******************************************************************************/
   public WmsDockAppointment withActualDepartureTime(Instant actualDepartureTime)
   {
      this.actualDepartureTime = actualDepartureTime;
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
   public WmsDockAppointment withStatusId(Integer statusId)
   {
      this.statusId = statusId;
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
   public WmsDockAppointment withReferenceType(String referenceType)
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
   public WmsDockAppointment withReferenceId(Integer referenceId)
   {
      this.referenceId = referenceId;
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
   public WmsDockAppointment withNotes(String notes)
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
   public WmsDockAppointment withCreateDate(Instant createDate)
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
   public WmsDockAppointment withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
