/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.shipping.model;


import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import com.kingsrook.qbits.wms.core.enums.ShipmentStatus;
import com.kingsrook.qbits.wms.core.enums.ShippingMode;
import com.kingsrook.qbits.wms.core.model.WmsClient;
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
 ** QRecord Entity for WmsShipment table -- represents a shipping container or
 ** parcel being shipped from the warehouse, with carrier, tracking, and cost
 ** information.
 *******************************************************************************/
@QMetaDataProducingEntity(
   producePossibleValueSource = true,
   produceTableMetaData = true,
   tableMetaDataCustomizer = WmsShipment.TableMetaDataCustomizer.class
)
public class WmsShipment extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsShipment";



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
            .withIcon(new QIcon().withName("local_shipping"))
            .withRecordLabelFormat("SHIP-%s")
            .withRecordLabelFields("shipmentNumber")
            .withSection(new QFieldSection("identity", "Identity", new QIcon("badge"), Tier.T1,
               java.util.List.of("id", "shipmentNumber", "statusId", "shippingModeId", "carrier", "serviceLevel")))
            .withSection(new QFieldSection("tracking", "Tracking", new QIcon("track_changes"), Tier.T2,
               java.util.List.of("trackingNumber", "shipDate", "estimatedDeliveryDate", "actualDeliveryDate")))
            .withSection(new QFieldSection("cost", "Cost", new QIcon("attach_money"), Tier.T2,
               java.util.List.of("shippingCost", "isInternational", "customsValue")))
            .withSection(new QFieldSection("warehouse", "Warehouse", new QIcon("warehouse"), Tier.T2,
               java.util.List.of("warehouseId", "clientId", "shipFromWarehouseId", "dockDoorId", "manifestId")))
            .withSection(new QFieldSection("documents", "Documents", new QIcon("description"), Tier.T2,
               java.util.List.of("labelUrl", "commercialInvoiceUrl")))
            .withSection(SectionFactory.defaultT3("createDate", "modifyDate"));

         // Scope dockDoorId choices to the selected warehouseId.
         table.getField("dockDoorId").withPossibleValueSourceFilter(new QQueryFilter(
            new QFilterCriteria("warehouseId", QCriteriaOperator.EQUALS, "${input.warehouseId}")));

         // Scope manifestId choices to the selected warehouseId.
         table.getField("manifestId").withPossibleValueSourceFilter(new QQueryFilter(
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

   @QField(isRequired = true, maxLength = 50)
   private String shipmentNumber;

   @QField(maxLength = 100)
   private String carrier;

   @QField(maxLength = 50)
   private String serviceLevel;

   @QField(maxLength = 100)
   private String trackingNumber;

   @QField()
   private Instant shipDate;

   @QField()
   private LocalDate estimatedDeliveryDate;

   @QField()
   private LocalDate actualDeliveryDate;

   @QField()
   private BigDecimal shippingCost;

   @QField(possibleValueSourceName = ShipmentStatus.NAME, label = "Status")
   private Integer statusId;

   @QField(possibleValueSourceName = WmsLocation.TABLE_NAME, label = "Dock Door")
   private Integer dockDoorId;

   @QField(possibleValueSourceName = WmsManifest.TABLE_NAME, label = "Manifest")
   private Integer manifestId;

   @QField(maxLength = 500)
   private String labelUrl;

   @QField(maxLength = 500)
   private String commercialInvoiceUrl;

   @QField()
   private Boolean isInternational;

   @QField()
   private BigDecimal customsValue;

   @QField(possibleValueSourceName = ShippingMode.NAME, label = "Shipping Mode")
   private Integer shippingModeId;

   @QField(possibleValueSourceName = WmsWarehouse.TABLE_NAME, label = "Ship From Warehouse")
   private Integer shipFromWarehouseId;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsShipment()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsShipment(QRecord record)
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
   public WmsShipment withId(Integer id)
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
   public WmsShipment withWarehouseId(Integer warehouseId)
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
   public WmsShipment withClientId(Integer clientId)
   {
      this.clientId = clientId;
      return (this);
   }

   /*******************************************************************************
    ** Return the shipment number.
    ******************************************************************************/
   public String getShipmentNumber()
   {
      return (this.shipmentNumber);
   }

   /*******************************************************************************
    ** Set the shipment number.
    ******************************************************************************/
   public void setShipmentNumber(String shipmentNumber)
   {
      this.shipmentNumber = shipmentNumber;
   }

   /*******************************************************************************
    ** Set the shipment number and return this record.
    ******************************************************************************/
   public WmsShipment withShipmentNumber(String shipmentNumber)
   {
      this.shipmentNumber = shipmentNumber;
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
   public WmsShipment withCarrier(String carrier)
   {
      this.carrier = carrier;
      return (this);
   }

   /*******************************************************************************
    ** Return the service level.
    ******************************************************************************/
   public String getServiceLevel()
   {
      return (this.serviceLevel);
   }

   /*******************************************************************************
    ** Set the service level.
    ******************************************************************************/
   public void setServiceLevel(String serviceLevel)
   {
      this.serviceLevel = serviceLevel;
   }

   /*******************************************************************************
    ** Set the service level and return this record.
    ******************************************************************************/
   public WmsShipment withServiceLevel(String serviceLevel)
   {
      this.serviceLevel = serviceLevel;
      return (this);
   }

   /*******************************************************************************
    ** Return the tracking number.
    ******************************************************************************/
   public String getTrackingNumber()
   {
      return (this.trackingNumber);
   }

   /*******************************************************************************
    ** Set the tracking number.
    ******************************************************************************/
   public void setTrackingNumber(String trackingNumber)
   {
      this.trackingNumber = trackingNumber;
   }

   /*******************************************************************************
    ** Set the tracking number and return this record.
    ******************************************************************************/
   public WmsShipment withTrackingNumber(String trackingNumber)
   {
      this.trackingNumber = trackingNumber;
      return (this);
   }

   /*******************************************************************************
    ** Return the ship date.
    ******************************************************************************/
   public Instant getShipDate()
   {
      return (this.shipDate);
   }

   /*******************************************************************************
    ** Set the ship date.
    ******************************************************************************/
   public void setShipDate(Instant shipDate)
   {
      this.shipDate = shipDate;
   }

   /*******************************************************************************
    ** Set the ship date and return this record.
    ******************************************************************************/
   public WmsShipment withShipDate(Instant shipDate)
   {
      this.shipDate = shipDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the estimated delivery date.
    ******************************************************************************/
   public LocalDate getEstimatedDeliveryDate()
   {
      return (this.estimatedDeliveryDate);
   }

   /*******************************************************************************
    ** Set the estimated delivery date.
    ******************************************************************************/
   public void setEstimatedDeliveryDate(LocalDate estimatedDeliveryDate)
   {
      this.estimatedDeliveryDate = estimatedDeliveryDate;
   }

   /*******************************************************************************
    ** Set the estimated delivery date and return this record.
    ******************************************************************************/
   public WmsShipment withEstimatedDeliveryDate(LocalDate estimatedDeliveryDate)
   {
      this.estimatedDeliveryDate = estimatedDeliveryDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the actual delivery date.
    ******************************************************************************/
   public LocalDate getActualDeliveryDate()
   {
      return (this.actualDeliveryDate);
   }

   /*******************************************************************************
    ** Set the actual delivery date.
    ******************************************************************************/
   public void setActualDeliveryDate(LocalDate actualDeliveryDate)
   {
      this.actualDeliveryDate = actualDeliveryDate;
   }

   /*******************************************************************************
    ** Set the actual delivery date and return this record.
    ******************************************************************************/
   public WmsShipment withActualDeliveryDate(LocalDate actualDeliveryDate)
   {
      this.actualDeliveryDate = actualDeliveryDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the shipping cost.
    ******************************************************************************/
   public BigDecimal getShippingCost()
   {
      return (this.shippingCost);
   }

   /*******************************************************************************
    ** Set the shipping cost.
    ******************************************************************************/
   public void setShippingCost(BigDecimal shippingCost)
   {
      this.shippingCost = shippingCost;
   }

   /*******************************************************************************
    ** Set the shipping cost and return this record.
    ******************************************************************************/
   public WmsShipment withShippingCost(BigDecimal shippingCost)
   {
      this.shippingCost = shippingCost;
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
   public WmsShipment withStatusId(Integer statusId)
   {
      this.statusId = statusId;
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
   public WmsShipment withDockDoorId(Integer dockDoorId)
   {
      this.dockDoorId = dockDoorId;
      return (this);
   }

   /*******************************************************************************
    ** Return the manifest ID.
    ******************************************************************************/
   public Integer getManifestId()
   {
      return (this.manifestId);
   }

   /*******************************************************************************
    ** Set the manifest ID.
    ******************************************************************************/
   public void setManifestId(Integer manifestId)
   {
      this.manifestId = manifestId;
   }

   /*******************************************************************************
    ** Set the manifest ID and return this record.
    ******************************************************************************/
   public WmsShipment withManifestId(Integer manifestId)
   {
      this.manifestId = manifestId;
      return (this);
   }

   /*******************************************************************************
    ** Return the label url.
    ******************************************************************************/
   public String getLabelUrl()
   {
      return (this.labelUrl);
   }

   /*******************************************************************************
    ** Set the label url.
    ******************************************************************************/
   public void setLabelUrl(String labelUrl)
   {
      this.labelUrl = labelUrl;
   }

   /*******************************************************************************
    ** Set the label url and return this record.
    ******************************************************************************/
   public WmsShipment withLabelUrl(String labelUrl)
   {
      this.labelUrl = labelUrl;
      return (this);
   }

   /*******************************************************************************
    ** Return the commercial invoice url.
    ******************************************************************************/
   public String getCommercialInvoiceUrl()
   {
      return (this.commercialInvoiceUrl);
   }

   /*******************************************************************************
    ** Set the commercial invoice url.
    ******************************************************************************/
   public void setCommercialInvoiceUrl(String commercialInvoiceUrl)
   {
      this.commercialInvoiceUrl = commercialInvoiceUrl;
   }

   /*******************************************************************************
    ** Set the commercial invoice url and return this record.
    ******************************************************************************/
   public WmsShipment withCommercialInvoiceUrl(String commercialInvoiceUrl)
   {
      this.commercialInvoiceUrl = commercialInvoiceUrl;
      return (this);
   }

   /*******************************************************************************
    ** Return the is international.
    ******************************************************************************/
   public Boolean getIsInternational()
   {
      return (this.isInternational);
   }

   /*******************************************************************************
    ** Set the is international.
    ******************************************************************************/
   public void setIsInternational(Boolean isInternational)
   {
      this.isInternational = isInternational;
   }

   /*******************************************************************************
    ** Set the is international and return this record.
    ******************************************************************************/
   public WmsShipment withIsInternational(Boolean isInternational)
   {
      this.isInternational = isInternational;
      return (this);
   }

   /*******************************************************************************
    ** Return the customs value.
    ******************************************************************************/
   public BigDecimal getCustomsValue()
   {
      return (this.customsValue);
   }

   /*******************************************************************************
    ** Set the customs value.
    ******************************************************************************/
   public void setCustomsValue(BigDecimal customsValue)
   {
      this.customsValue = customsValue;
   }

   /*******************************************************************************
    ** Set the customs value and return this record.
    ******************************************************************************/
   public WmsShipment withCustomsValue(BigDecimal customsValue)
   {
      this.customsValue = customsValue;
      return (this);
   }

   /*******************************************************************************
    ** Return the shipping mode ID.
    ******************************************************************************/
   public Integer getShippingModeId()
   {
      return (this.shippingModeId);
   }

   /*******************************************************************************
    ** Set the shipping mode ID.
    ******************************************************************************/
   public void setShippingModeId(Integer shippingModeId)
   {
      this.shippingModeId = shippingModeId;
   }

   /*******************************************************************************
    ** Set the shipping mode ID and return this record.
    ******************************************************************************/
   public WmsShipment withShippingModeId(Integer shippingModeId)
   {
      this.shippingModeId = shippingModeId;
      return (this);
   }

   /*******************************************************************************
    ** Return the ship from warehouse ID.
    ******************************************************************************/
   public Integer getShipFromWarehouseId()
   {
      return (this.shipFromWarehouseId);
   }

   /*******************************************************************************
    ** Set the ship from warehouse ID.
    ******************************************************************************/
   public void setShipFromWarehouseId(Integer shipFromWarehouseId)
   {
      this.shipFromWarehouseId = shipFromWarehouseId;
   }

   /*******************************************************************************
    ** Set the ship from warehouse ID and return this record.
    ******************************************************************************/
   public WmsShipment withShipFromWarehouseId(Integer shipFromWarehouseId)
   {
      this.shipFromWarehouseId = shipFromWarehouseId;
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
   public WmsShipment withCreateDate(Instant createDate)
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
   public WmsShipment withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
