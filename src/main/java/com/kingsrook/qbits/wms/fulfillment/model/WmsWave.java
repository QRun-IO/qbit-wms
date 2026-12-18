/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.fulfillment.model;


import java.time.Instant;
import java.time.LocalDate;
import com.kingsrook.qbits.wms.core.enums.WaveStatus;
import com.kingsrook.qbits.wms.core.enums.WaveType;
import com.kingsrook.qbits.wms.core.model.WmsClient;
import com.kingsrook.qbits.wms.core.model.WmsWarehouse;
import com.kingsrook.qqq.backend.core.exceptions.QException;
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
 ** QRecord Entity for WmsWave table -- groups orders into a wave for batch
 ** picking and fulfillment processing.
 *******************************************************************************/
@QMetaDataProducingEntity(
   producePossibleValueSource = true,
   produceTableMetaData = true,
   tableMetaDataCustomizer = WmsWave.TableMetaDataCustomizer.class
)
public class WmsWave extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsWave";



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
            .withIcon(new QIcon().withName("waves"))
            .withRecordLabelFormat("WAVE-%s")
            .withRecordLabelFields("waveNumber")
            .withSection(new QFieldSection("identity", "Identity", new QIcon("badge"), Tier.T1,
               java.util.List.of("id", "waveNumber", "statusId", "waveTypeId")))
            .withSection(new QFieldSection("details", "Details", new QIcon("info"), Tier.T2,
               java.util.List.of("warehouseId", "clientId", "carrierFilter", "serviceLevelFilter", "shipByFilter")))
            .withSection(new QFieldSection("timing", "Timing", new QIcon("schedule"), Tier.T2,
               java.util.List.of("plannedReleaseTime", "releasedDate", "completedDate")))
            .withSection(new QFieldSection("totals", "Totals", new QIcon("bar_chart"), Tier.T2,
               java.util.List.of("totalOrders", "totalLines", "totalUnits")))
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

   @QField(isRequired = true, maxLength = 50)
   private String waveNumber;

   @QField(possibleValueSourceName = WaveStatus.NAME, label = "Status")
   private Integer statusId;

   @QField(possibleValueSourceName = WaveType.NAME, label = "Wave Type")
   private Integer waveTypeId;

   @QField(maxLength = 100)
   private String carrierFilter;

   @QField(maxLength = 50)
   private String serviceLevelFilter;

   @QField()
   private LocalDate shipByFilter;

   @QField()
   private Instant plannedReleaseTime;

   @QField()
   private Instant releasedDate;

   @QField()
   private Instant completedDate;

   @QField()
   private Integer totalOrders;

   @QField()
   private Integer totalLines;

   @QField()
   private Integer totalUnits;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsWave()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsWave(QRecord record)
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
   public WmsWave withId(Integer id)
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
   public WmsWave withWarehouseId(Integer warehouseId)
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
   public WmsWave withClientId(Integer clientId)
   {
      this.clientId = clientId;
      return (this);
   }

   /*******************************************************************************
    ** Return the wave number.
    ******************************************************************************/
   public String getWaveNumber()
   {
      return (this.waveNumber);
   }

   /*******************************************************************************
    ** Set the wave number.
    ******************************************************************************/
   public void setWaveNumber(String waveNumber)
   {
      this.waveNumber = waveNumber;
   }

   /*******************************************************************************
    ** Set the wave number and return this record.
    ******************************************************************************/
   public WmsWave withWaveNumber(String waveNumber)
   {
      this.waveNumber = waveNumber;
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
   public WmsWave withStatusId(Integer statusId)
   {
      this.statusId = statusId;
      return (this);
   }

   /*******************************************************************************
    ** Return the wave type ID.
    ******************************************************************************/
   public Integer getWaveTypeId()
   {
      return (this.waveTypeId);
   }

   /*******************************************************************************
    ** Set the wave type ID.
    ******************************************************************************/
   public void setWaveTypeId(Integer waveTypeId)
   {
      this.waveTypeId = waveTypeId;
   }

   /*******************************************************************************
    ** Set the wave type ID and return this record.
    ******************************************************************************/
   public WmsWave withWaveTypeId(Integer waveTypeId)
   {
      this.waveTypeId = waveTypeId;
      return (this);
   }

   /*******************************************************************************
    ** Return the carrier filter.
    ******************************************************************************/
   public String getCarrierFilter()
   {
      return (this.carrierFilter);
   }

   /*******************************************************************************
    ** Set the carrier filter.
    ******************************************************************************/
   public void setCarrierFilter(String carrierFilter)
   {
      this.carrierFilter = carrierFilter;
   }

   /*******************************************************************************
    ** Set the carrier filter and return this record.
    ******************************************************************************/
   public WmsWave withCarrierFilter(String carrierFilter)
   {
      this.carrierFilter = carrierFilter;
      return (this);
   }

   /*******************************************************************************
    ** Return the service level filter.
    ******************************************************************************/
   public String getServiceLevelFilter()
   {
      return (this.serviceLevelFilter);
   }

   /*******************************************************************************
    ** Set the service level filter.
    ******************************************************************************/
   public void setServiceLevelFilter(String serviceLevelFilter)
   {
      this.serviceLevelFilter = serviceLevelFilter;
   }

   /*******************************************************************************
    ** Set the service level filter and return this record.
    ******************************************************************************/
   public WmsWave withServiceLevelFilter(String serviceLevelFilter)
   {
      this.serviceLevelFilter = serviceLevelFilter;
      return (this);
   }

   /*******************************************************************************
    ** Return the ship by filter.
    ******************************************************************************/
   public LocalDate getShipByFilter()
   {
      return (this.shipByFilter);
   }

   /*******************************************************************************
    ** Set the ship by filter.
    ******************************************************************************/
   public void setShipByFilter(LocalDate shipByFilter)
   {
      this.shipByFilter = shipByFilter;
   }

   /*******************************************************************************
    ** Set the ship by filter and return this record.
    ******************************************************************************/
   public WmsWave withShipByFilter(LocalDate shipByFilter)
   {
      this.shipByFilter = shipByFilter;
      return (this);
   }

   /*******************************************************************************
    ** Return the planned release time.
    ******************************************************************************/
   public Instant getPlannedReleaseTime()
   {
      return (this.plannedReleaseTime);
   }

   /*******************************************************************************
    ** Set the planned release time.
    ******************************************************************************/
   public void setPlannedReleaseTime(Instant plannedReleaseTime)
   {
      this.plannedReleaseTime = plannedReleaseTime;
   }

   /*******************************************************************************
    ** Set the planned release time and return this record.
    ******************************************************************************/
   public WmsWave withPlannedReleaseTime(Instant plannedReleaseTime)
   {
      this.plannedReleaseTime = plannedReleaseTime;
      return (this);
   }

   /*******************************************************************************
    ** Return the released date.
    ******************************************************************************/
   public Instant getReleasedDate()
   {
      return (this.releasedDate);
   }

   /*******************************************************************************
    ** Set the released date.
    ******************************************************************************/
   public void setReleasedDate(Instant releasedDate)
   {
      this.releasedDate = releasedDate;
   }

   /*******************************************************************************
    ** Set the released date and return this record.
    ******************************************************************************/
   public WmsWave withReleasedDate(Instant releasedDate)
   {
      this.releasedDate = releasedDate;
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
   public WmsWave withCompletedDate(Instant completedDate)
   {
      this.completedDate = completedDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the total orders.
    ******************************************************************************/
   public Integer getTotalOrders()
   {
      return (this.totalOrders);
   }

   /*******************************************************************************
    ** Set the total orders.
    ******************************************************************************/
   public void setTotalOrders(Integer totalOrders)
   {
      this.totalOrders = totalOrders;
   }

   /*******************************************************************************
    ** Set the total orders and return this record.
    ******************************************************************************/
   public WmsWave withTotalOrders(Integer totalOrders)
   {
      this.totalOrders = totalOrders;
      return (this);
   }

   /*******************************************************************************
    ** Return the total lines.
    ******************************************************************************/
   public Integer getTotalLines()
   {
      return (this.totalLines);
   }

   /*******************************************************************************
    ** Set the total lines.
    ******************************************************************************/
   public void setTotalLines(Integer totalLines)
   {
      this.totalLines = totalLines;
   }

   /*******************************************************************************
    ** Set the total lines and return this record.
    ******************************************************************************/
   public WmsWave withTotalLines(Integer totalLines)
   {
      this.totalLines = totalLines;
      return (this);
   }

   /*******************************************************************************
    ** Return the total units.
    ******************************************************************************/
   public Integer getTotalUnits()
   {
      return (this.totalUnits);
   }

   /*******************************************************************************
    ** Set the total units.
    ******************************************************************************/
   public void setTotalUnits(Integer totalUnits)
   {
      this.totalUnits = totalUnits;
   }

   /*******************************************************************************
    ** Set the total units and return this record.
    ******************************************************************************/
   public WmsWave withTotalUnits(Integer totalUnits)
   {
      this.totalUnits = totalUnits;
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
   public WmsWave withCreateDate(Instant createDate)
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
   public WmsWave withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
