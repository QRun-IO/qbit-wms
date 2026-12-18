/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.core.model;


import java.math.BigDecimal;
import java.time.Instant;
import com.kingsrook.qbits.wms.core.enums.LocationType;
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
 ** QRecord Entity for WmsLocation table.
 *******************************************************************************/
@QMetaDataProducingEntity(
   producePossibleValueSource = true,
   produceTableMetaData = true,
   tableMetaDataCustomizer = WmsLocation.TableMetaDataCustomizer.class
)
public class WmsLocation extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsLocation";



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
            .withIcon(new QIcon().withName("place"))
            .withRecordLabelFormat("%s")
            .withRecordLabelFields("barcode")
            .withSection(SectionFactory.defaultT1("id", "warehouseId", "zoneId", "barcode", "label", "locationTypeId", "isActive"))
            .withSection(new QFieldSection("position", "Position", new QIcon("pin_drop"), Tier.T2,
               java.util.List.of("aisle", "rack", "shelf", "position", "pickSequence")))
            .withSection(new QFieldSection("capacity", "Capacity", new QIcon("straighten"), Tier.T2,
               java.util.List.of("maxWeightLbs", "maxVolumeCubicFt", "currentWeightLbs", "currentVolumeCubicFt", "isMixedSkuAllowed")))
            .withSection(SectionFactory.defaultT3("createDate", "modifyDate"));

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

   @QField(possibleValueSourceName = "wmsZone")
   private Integer zoneId;

   @QField(isRequired = true, maxLength = 50)
   private String barcode;

   @QField(maxLength = 100)
   private String label;

   @QField(maxLength = 10)
   private String aisle;

   @QField(maxLength = 10)
   private String rack;

   @QField(maxLength = 10)
   private String shelf;

   @QField(maxLength = 10)
   private String position;

   @QField(possibleValueSourceName = LocationType.NAME, label = "Location Type")
   private Integer locationTypeId;

   @QField()
   private BigDecimal maxWeightLbs;

   @QField()
   private BigDecimal maxVolumeCubicFt;

   @QField()
   private BigDecimal currentWeightLbs;

   @QField()
   private BigDecimal currentVolumeCubicFt;

   @QField()
   private Boolean isMixedSkuAllowed;

   @QField()
   private Integer pickSequence;

   @QField()
   private Boolean isActive;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsLocation()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsLocation(QRecord record)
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
   public WmsLocation withId(Integer id)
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
   public WmsLocation withWarehouseId(Integer warehouseId)
   {
      this.warehouseId = warehouseId;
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
   public WmsLocation withZoneId(Integer zoneId)
   {
      this.zoneId = zoneId;
      return (this);
   }

   /*******************************************************************************
    ** Return the barcode.
    ******************************************************************************/
   public String getBarcode()
   {
      return (this.barcode);
   }

   /*******************************************************************************
    ** Set the barcode.
    ******************************************************************************/
   public void setBarcode(String barcode)
   {
      this.barcode = barcode;
   }

   /*******************************************************************************
    ** Set the barcode and return this record.
    ******************************************************************************/
   public WmsLocation withBarcode(String barcode)
   {
      this.barcode = barcode;
      return (this);
   }

   /*******************************************************************************
    ** Return the label.
    ******************************************************************************/
   public String getLabel()
   {
      return (this.label);
   }

   /*******************************************************************************
    ** Set the label.
    ******************************************************************************/
   public void setLabel(String label)
   {
      this.label = label;
   }

   /*******************************************************************************
    ** Set the label and return this record.
    ******************************************************************************/
   public WmsLocation withLabel(String label)
   {
      this.label = label;
      return (this);
   }

   /*******************************************************************************
    ** Return the aisle.
    ******************************************************************************/
   public String getAisle()
   {
      return (this.aisle);
   }

   /*******************************************************************************
    ** Set the aisle.
    ******************************************************************************/
   public void setAisle(String aisle)
   {
      this.aisle = aisle;
   }

   /*******************************************************************************
    ** Set the aisle and return this record.
    ******************************************************************************/
   public WmsLocation withAisle(String aisle)
   {
      this.aisle = aisle;
      return (this);
   }

   /*******************************************************************************
    ** Return the rack.
    ******************************************************************************/
   public String getRack()
   {
      return (this.rack);
   }

   /*******************************************************************************
    ** Set the rack.
    ******************************************************************************/
   public void setRack(String rack)
   {
      this.rack = rack;
   }

   /*******************************************************************************
    ** Set the rack and return this record.
    ******************************************************************************/
   public WmsLocation withRack(String rack)
   {
      this.rack = rack;
      return (this);
   }

   /*******************************************************************************
    ** Return the shelf.
    ******************************************************************************/
   public String getShelf()
   {
      return (this.shelf);
   }

   /*******************************************************************************
    ** Set the shelf.
    ******************************************************************************/
   public void setShelf(String shelf)
   {
      this.shelf = shelf;
   }

   /*******************************************************************************
    ** Set the shelf and return this record.
    ******************************************************************************/
   public WmsLocation withShelf(String shelf)
   {
      this.shelf = shelf;
      return (this);
   }

   /*******************************************************************************
    ** Return the position.
    ******************************************************************************/
   public String getPosition()
   {
      return (this.position);
   }

   /*******************************************************************************
    ** Set the position.
    ******************************************************************************/
   public void setPosition(String position)
   {
      this.position = position;
   }

   /*******************************************************************************
    ** Set the position and return this record.
    ******************************************************************************/
   public WmsLocation withPosition(String position)
   {
      this.position = position;
      return (this);
   }

   /*******************************************************************************
    ** Return the location type ID.
    ******************************************************************************/
   public Integer getLocationTypeId()
   {
      return (this.locationTypeId);
   }

   /*******************************************************************************
    ** Set the location type ID.
    ******************************************************************************/
   public void setLocationTypeId(Integer locationTypeId)
   {
      this.locationTypeId = locationTypeId;
   }

   /*******************************************************************************
    ** Set the location type ID and return this record.
    ******************************************************************************/
   public WmsLocation withLocationTypeId(Integer locationTypeId)
   {
      this.locationTypeId = locationTypeId;
      return (this);
   }

   /*******************************************************************************
    ** Return the max weight lbs.
    ******************************************************************************/
   public BigDecimal getMaxWeightLbs()
   {
      return (this.maxWeightLbs);
   }

   /*******************************************************************************
    ** Set the max weight lbs.
    ******************************************************************************/
   public void setMaxWeightLbs(BigDecimal maxWeightLbs)
   {
      this.maxWeightLbs = maxWeightLbs;
   }

   /*******************************************************************************
    ** Set the max weight lbs and return this record.
    ******************************************************************************/
   public WmsLocation withMaxWeightLbs(BigDecimal maxWeightLbs)
   {
      this.maxWeightLbs = maxWeightLbs;
      return (this);
   }

   /*******************************************************************************
    ** Return the max volume cubic ft.
    ******************************************************************************/
   public BigDecimal getMaxVolumeCubicFt()
   {
      return (this.maxVolumeCubicFt);
   }

   /*******************************************************************************
    ** Set the max volume cubic ft.
    ******************************************************************************/
   public void setMaxVolumeCubicFt(BigDecimal maxVolumeCubicFt)
   {
      this.maxVolumeCubicFt = maxVolumeCubicFt;
   }

   /*******************************************************************************
    ** Set the max volume cubic ft and return this record.
    ******************************************************************************/
   public WmsLocation withMaxVolumeCubicFt(BigDecimal maxVolumeCubicFt)
   {
      this.maxVolumeCubicFt = maxVolumeCubicFt;
      return (this);
   }

   /*******************************************************************************
    ** Return the current weight lbs.
    ******************************************************************************/
   public BigDecimal getCurrentWeightLbs()
   {
      return (this.currentWeightLbs);
   }

   /*******************************************************************************
    ** Set the current weight lbs.
    ******************************************************************************/
   public void setCurrentWeightLbs(BigDecimal currentWeightLbs)
   {
      this.currentWeightLbs = currentWeightLbs;
   }

   /*******************************************************************************
    ** Set the current weight lbs and return this record.
    ******************************************************************************/
   public WmsLocation withCurrentWeightLbs(BigDecimal currentWeightLbs)
   {
      this.currentWeightLbs = currentWeightLbs;
      return (this);
   }

   /*******************************************************************************
    ** Return the current volume cubic ft.
    ******************************************************************************/
   public BigDecimal getCurrentVolumeCubicFt()
   {
      return (this.currentVolumeCubicFt);
   }

   /*******************************************************************************
    ** Set the current volume cubic ft.
    ******************************************************************************/
   public void setCurrentVolumeCubicFt(BigDecimal currentVolumeCubicFt)
   {
      this.currentVolumeCubicFt = currentVolumeCubicFt;
   }

   /*******************************************************************************
    ** Set the current volume cubic ft and return this record.
    ******************************************************************************/
   public WmsLocation withCurrentVolumeCubicFt(BigDecimal currentVolumeCubicFt)
   {
      this.currentVolumeCubicFt = currentVolumeCubicFt;
      return (this);
   }

   /*******************************************************************************
    ** Return the is mixed sku allowed.
    ******************************************************************************/
   public Boolean getIsMixedSkuAllowed()
   {
      return (this.isMixedSkuAllowed);
   }

   /*******************************************************************************
    ** Set the is mixed sku allowed.
    ******************************************************************************/
   public void setIsMixedSkuAllowed(Boolean isMixedSkuAllowed)
   {
      this.isMixedSkuAllowed = isMixedSkuAllowed;
   }

   /*******************************************************************************
    ** Set the is mixed sku allowed and return this record.
    ******************************************************************************/
   public WmsLocation withIsMixedSkuAllowed(Boolean isMixedSkuAllowed)
   {
      this.isMixedSkuAllowed = isMixedSkuAllowed;
      return (this);
   }

   /*******************************************************************************
    ** Return the pick sequence.
    ******************************************************************************/
   public Integer getPickSequence()
   {
      return (this.pickSequence);
   }

   /*******************************************************************************
    ** Set the pick sequence.
    ******************************************************************************/
   public void setPickSequence(Integer pickSequence)
   {
      this.pickSequence = pickSequence;
   }

   /*******************************************************************************
    ** Set the pick sequence and return this record.
    ******************************************************************************/
   public WmsLocation withPickSequence(Integer pickSequence)
   {
      this.pickSequence = pickSequence;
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
   public WmsLocation withIsActive(Boolean isActive)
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
   public WmsLocation withCreateDate(Instant createDate)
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
   public WmsLocation withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
