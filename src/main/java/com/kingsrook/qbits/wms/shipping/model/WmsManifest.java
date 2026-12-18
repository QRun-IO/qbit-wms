/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.shipping.model;


import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import com.kingsrook.qbits.wms.core.enums.ManifestStatus;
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
 ** QRecord Entity for WmsManifest table -- represents a carrier manifest that
 ** groups multiple shipments for end-of-day closeout and carrier pickup.
 *******************************************************************************/
@QMetaDataProducingEntity(
   producePossibleValueSource = true,
   produceTableMetaData = true,
   tableMetaDataCustomizer = WmsManifest.TableMetaDataCustomizer.class
)
public class WmsManifest extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsManifest";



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
            .withIcon(new QIcon().withName("receipt_long"))
            .withRecordLabelFormat("MAN-%s")
            .withRecordLabelFields("manifestNumber")
            .withSection(new QFieldSection("identity", "Identity", new QIcon("badge"), Tier.T1,
               java.util.List.of("id", "manifestNumber", "carrier", "statusId", "manifestDate")))
            .withSection(new QFieldSection("details", "Details", new QIcon("info"), Tier.T2,
               java.util.List.of("warehouseId", "totalShipments", "totalWeightLbs", "closedDate")))
            .withSection(SectionFactory.defaultT3("createDate", "modifyDate"));

         return (table);
      }
   }



   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = WmsWarehouse.TABLE_NAME)
   private Integer warehouseId;

   @QField(maxLength = 100)
   private String carrier;

   @QField(maxLength = 50)
   private String manifestNumber;

   @QField()
   private LocalDate manifestDate;

   @QField()
   private Integer totalShipments;

   @QField()
   private BigDecimal totalWeightLbs;

   @QField(possibleValueSourceName = ManifestStatus.NAME, label = "Status")
   private Integer statusId;

   @QField()
   private Instant closedDate;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsManifest()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsManifest(QRecord record)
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
   public WmsManifest withId(Integer id)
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
   public WmsManifest withWarehouseId(Integer warehouseId)
   {
      this.warehouseId = warehouseId;
      return (this);
   }

   /*******************************************************************************
    ** Return the carrier.
    ******************************************************************************/
   public String getCarrier()
   {
      return (this.carrier);
   }

   /*******************************************************************************
    ** Set the carrier.
    ******************************************************************************/
   public void setCarrier(String carrier)
   {
      this.carrier = carrier;
   }

   /*******************************************************************************
    ** Set the carrier and return this record.
    ******************************************************************************/
   public WmsManifest withCarrier(String carrier)
   {
      this.carrier = carrier;
      return (this);
   }

   /*******************************************************************************
    ** Return the manifest number.
    ******************************************************************************/
   public String getManifestNumber()
   {
      return (this.manifestNumber);
   }

   /*******************************************************************************
    ** Set the manifest number.
    ******************************************************************************/
   public void setManifestNumber(String manifestNumber)
   {
      this.manifestNumber = manifestNumber;
   }

   /*******************************************************************************
    ** Set the manifest number and return this record.
    ******************************************************************************/
   public WmsManifest withManifestNumber(String manifestNumber)
   {
      this.manifestNumber = manifestNumber;
      return (this);
   }

   /*******************************************************************************
    ** Return the manifest date.
    ******************************************************************************/
   public LocalDate getManifestDate()
   {
      return (this.manifestDate);
   }

   /*******************************************************************************
    ** Set the manifest date.
    ******************************************************************************/
   public void setManifestDate(LocalDate manifestDate)
   {
      this.manifestDate = manifestDate;
   }

   /*******************************************************************************
    ** Set the manifest date and return this record.
    ******************************************************************************/
   public WmsManifest withManifestDate(LocalDate manifestDate)
   {
      this.manifestDate = manifestDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the total shipments.
    ******************************************************************************/
   public Integer getTotalShipments()
   {
      return (this.totalShipments);
   }

   /*******************************************************************************
    ** Set the total shipments.
    ******************************************************************************/
   public void setTotalShipments(Integer totalShipments)
   {
      this.totalShipments = totalShipments;
   }

   /*******************************************************************************
    ** Set the total shipments and return this record.
    ******************************************************************************/
   public WmsManifest withTotalShipments(Integer totalShipments)
   {
      this.totalShipments = totalShipments;
      return (this);
   }

   /*******************************************************************************
    ** Return the total weight lbs.
    ******************************************************************************/
   public BigDecimal getTotalWeightLbs()
   {
      return (this.totalWeightLbs);
   }

   /*******************************************************************************
    ** Set the total weight lbs.
    ******************************************************************************/
   public void setTotalWeightLbs(BigDecimal totalWeightLbs)
   {
      this.totalWeightLbs = totalWeightLbs;
   }

   /*******************************************************************************
    ** Set the total weight lbs and return this record.
    ******************************************************************************/
   public WmsManifest withTotalWeightLbs(BigDecimal totalWeightLbs)
   {
      this.totalWeightLbs = totalWeightLbs;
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
   public WmsManifest withStatusId(Integer statusId)
   {
      this.statusId = statusId;
      return (this);
   }

   /*******************************************************************************
    ** Return the closed date.
    ******************************************************************************/
   public Instant getClosedDate()
   {
      return (this.closedDate);
   }

   /*******************************************************************************
    ** Set the closed date.
    ******************************************************************************/
   public void setClosedDate(Instant closedDate)
   {
      this.closedDate = closedDate;
   }

   /*******************************************************************************
    ** Set the closed date and return this record.
    ******************************************************************************/
   public WmsManifest withClosedDate(Instant closedDate)
   {
      this.closedDate = closedDate;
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
   public WmsManifest withCreateDate(Instant createDate)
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
   public WmsManifest withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
