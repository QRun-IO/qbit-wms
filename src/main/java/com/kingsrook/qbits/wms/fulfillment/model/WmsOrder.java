/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.fulfillment.model;


import java.math.BigDecimal;
import java.time.Instant;
import com.kingsrook.qbits.wms.core.enums.OrderStatus;
import com.kingsrook.qbits.wms.core.model.WmsClient;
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
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.ChildJoin;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.ChildRecordListWidget;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.ChildTable;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.QMetaDataProducingEntity;
import com.kingsrook.qqq.backend.core.model.metadata.tables.QFieldSection;
import com.kingsrook.qqq.backend.core.model.metadata.tables.QTableMetaData;
import com.kingsrook.qqq.backend.core.model.metadata.tables.SectionFactory;
import com.kingsrook.qqq.backend.core.model.metadata.tables.Tier;


/*******************************************************************************
 ** QRecord Entity for WmsOrder table -- represents an outbound customer order
 ** tracked through allocation, picking, packing, and shipping.
 *******************************************************************************/
@QMetaDataProducingEntity(
   producePossibleValueSource = true,
   produceTableMetaData = true,
   tableMetaDataCustomizer = WmsOrder.TableMetaDataCustomizer.class,
   childTables = {
      @ChildTable(
         childTableEntityClass = WmsOrderLine.class,
         joinFieldName = "orderId",
         childJoin = @ChildJoin(enabled = true),
         childRecordListWidget = @ChildRecordListWidget(label = "Order Lines", enabled = true, maxRows = 50))
   }
)
public class WmsOrder extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsOrder";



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
         String lineChildJoinName = com.kingsrook.qqq.backend.core.model.metadata.joins.QJoinMetaData.makeInferredJoinName(WmsOrder.TABLE_NAME, WmsOrderLine.TABLE_NAME);

         table
            .withIcon(new QIcon().withName("shopping_cart"))
            .withRecordLabelFormat("ORD-%s")
            .withRecordLabelFields("orderNumber")
            .withSection(new QFieldSection("identity", "Identity", new QIcon("badge"), Tier.T1,
               java.util.List.of("id", "orderNumber", "statusId", "priority", "orderSource")))
            .withSection(new QFieldSection("shipTo", "Ship To", new QIcon("local_shipping"), Tier.T2,
               java.util.List.of("shipToName", "shipToCompany", "shipToAddress1", "shipToAddress2", "shipToCity",
                  "shipToState", "shipToPostalCode", "shipToCountry", "shipToPhone", "shipToEmail", "isResidential")))
            .withSection(new QFieldSection("fulfillment", "Fulfillment", new QIcon("inventory"), Tier.T2,
               java.util.List.of("warehouseId", "clientId", "waveId", "allocatedDate", "pickedDate", "packedDate", "shippedDate")))
            .withSection(SectionFactory.customT2("orderLines", new QIcon("list")).withWidgetName(lineChildJoinName))
            .withSection(new QFieldSection("details", "Details", new QIcon("info"), Tier.T2,
               java.util.List.of("carrier", "serviceLevel", "shipByDate", "cancelDate", "externalOrderId",
                  "totalLineCount", "totalUnitCount", "orderValue", "specialInstructions")))
            .withSection(SectionFactory.defaultT3("createDate", "modifyDate"));

         // Scope waveId choices to the selected warehouseId.
         table.getField("waveId").withPossibleValueSourceFilter(new QQueryFilter(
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
   private String orderNumber;

   @QField(maxLength = 100)
   private String externalOrderId;

   @QField(maxLength = 50)
   private String orderSource;

   @QField(possibleValueSourceName = OrderStatus.NAME, label = "Status")
   private Integer statusId;

   @QField()
   private Integer priority;

   @QField()
   private Instant shipByDate;

   @QField()
   private Instant cancelDate;

   @QField(maxLength = 100)
   private String carrier;

   @QField(maxLength = 50)
   private String serviceLevel;

   @QField(maxLength = 100)
   private String shipToName;

   @QField(maxLength = 100)
   private String shipToCompany;

   @QField(maxLength = 200)
   private String shipToAddress1;

   @QField(maxLength = 200)
   private String shipToAddress2;

   @QField(maxLength = 100)
   private String shipToCity;

   @QField(maxLength = 50)
   private String shipToState;

   @QField(maxLength = 20)
   private String shipToPostalCode;

   @QField(maxLength = 50)
   private String shipToCountry;

   @QField(maxLength = 30)
   private String shipToPhone;

   @QField(maxLength = 100)
   private String shipToEmail;

   @QField()
   private Boolean isResidential;

   @QField(maxLength = 2000)
   private String specialInstructions;

   @QField(possibleValueSourceName = WmsWave.TABLE_NAME)
   private Integer waveId;

   @QField()
   private Instant allocatedDate;

   @QField()
   private Instant pickedDate;

   @QField()
   private Instant packedDate;

   @QField()
   private Instant shippedDate;

   @QField()
   private Integer totalLineCount;

   @QField()
   private Integer totalUnitCount;

   @QField()
   private BigDecimal orderValue;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsOrder()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsOrder(QRecord record)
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
   public WmsOrder withId(Integer id)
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
   public WmsOrder withWarehouseId(Integer warehouseId)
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
   public WmsOrder withClientId(Integer clientId)
   {
      this.clientId = clientId;
      return (this);
   }

   /*******************************************************************************
    ** Return the order number.
    ******************************************************************************/
   public String getOrderNumber()
   {
      return (this.orderNumber);
   }

   /*******************************************************************************
    ** Set the order number.
    ******************************************************************************/
   public void setOrderNumber(String orderNumber)
   {
      this.orderNumber = orderNumber;
   }

   /*******************************************************************************
    ** Set the order number and return this record.
    ******************************************************************************/
   public WmsOrder withOrderNumber(String orderNumber)
   {
      this.orderNumber = orderNumber;
      return (this);
   }

   /*******************************************************************************
    ** Return the external order ID.
    ******************************************************************************/
   public String getExternalOrderId()
   {
      return (this.externalOrderId);
   }

   /*******************************************************************************
    ** Set the external order ID.
    ******************************************************************************/
   public void setExternalOrderId(String externalOrderId)
   {
      this.externalOrderId = externalOrderId;
   }

   /*******************************************************************************
    ** Set the external order ID and return this record.
    ******************************************************************************/
   public WmsOrder withExternalOrderId(String externalOrderId)
   {
      this.externalOrderId = externalOrderId;
      return (this);
   }

   /*******************************************************************************
    ** Return the order source.
    ******************************************************************************/
   public String getOrderSource()
   {
      return (this.orderSource);
   }

   /*******************************************************************************
    ** Set the order source.
    ******************************************************************************/
   public void setOrderSource(String orderSource)
   {
      this.orderSource = orderSource;
   }

   /*******************************************************************************
    ** Set the order source and return this record.
    ******************************************************************************/
   public WmsOrder withOrderSource(String orderSource)
   {
      this.orderSource = orderSource;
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
   public WmsOrder withStatusId(Integer statusId)
   {
      this.statusId = statusId;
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
   public WmsOrder withPriority(Integer priority)
   {
      this.priority = priority;
      return (this);
   }

   /*******************************************************************************
    ** Return the ship by date.
    ******************************************************************************/
   public Instant getShipByDate()
   {
      return (this.shipByDate);
   }

   /*******************************************************************************
    ** Set the ship by date.
    ******************************************************************************/
   public void setShipByDate(Instant shipByDate)
   {
      this.shipByDate = shipByDate;
   }

   /*******************************************************************************
    ** Set the ship by date and return this record.
    ******************************************************************************/
   public WmsOrder withShipByDate(Instant shipByDate)
   {
      this.shipByDate = shipByDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the cancel date.
    ******************************************************************************/
   public Instant getCancelDate()
   {
      return (this.cancelDate);
   }

   /*******************************************************************************
    ** Set the cancel date.
    ******************************************************************************/
   public void setCancelDate(Instant cancelDate)
   {
      this.cancelDate = cancelDate;
   }

   /*******************************************************************************
    ** Set the cancel date and return this record.
    ******************************************************************************/
   public WmsOrder withCancelDate(Instant cancelDate)
   {
      this.cancelDate = cancelDate;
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
   public WmsOrder withCarrier(String carrier)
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
   public WmsOrder withServiceLevel(String serviceLevel)
   {
      this.serviceLevel = serviceLevel;
      return (this);
   }

   /*******************************************************************************
    ** Return the ship to name.
    ******************************************************************************/
   public String getShipToName()
   {
      return (this.shipToName);
   }

   /*******************************************************************************
    ** Set the ship to name.
    ******************************************************************************/
   public void setShipToName(String shipToName)
   {
      this.shipToName = shipToName;
   }

   /*******************************************************************************
    ** Set the ship to name and return this record.
    ******************************************************************************/
   public WmsOrder withShipToName(String shipToName)
   {
      this.shipToName = shipToName;
      return (this);
   }

   /*******************************************************************************
    ** Return the ship to company.
    ******************************************************************************/
   public String getShipToCompany()
   {
      return (this.shipToCompany);
   }

   /*******************************************************************************
    ** Set the ship to company.
    ******************************************************************************/
   public void setShipToCompany(String shipToCompany)
   {
      this.shipToCompany = shipToCompany;
   }

   /*******************************************************************************
    ** Set the ship to company and return this record.
    ******************************************************************************/
   public WmsOrder withShipToCompany(String shipToCompany)
   {
      this.shipToCompany = shipToCompany;
      return (this);
   }

   /*******************************************************************************
    ** Return the ship to address1.
    ******************************************************************************/
   public String getShipToAddress1()
   {
      return (this.shipToAddress1);
   }

   /*******************************************************************************
    ** Set the ship to address1.
    ******************************************************************************/
   public void setShipToAddress1(String shipToAddress1)
   {
      this.shipToAddress1 = shipToAddress1;
   }

   /*******************************************************************************
    ** Set the ship to address1 and return this record.
    ******************************************************************************/
   public WmsOrder withShipToAddress1(String shipToAddress1)
   {
      this.shipToAddress1 = shipToAddress1;
      return (this);
   }

   /*******************************************************************************
    ** Return the ship to address2.
    ******************************************************************************/
   public String getShipToAddress2()
   {
      return (this.shipToAddress2);
   }

   /*******************************************************************************
    ** Set the ship to address2.
    ******************************************************************************/
   public void setShipToAddress2(String shipToAddress2)
   {
      this.shipToAddress2 = shipToAddress2;
   }

   /*******************************************************************************
    ** Set the ship to address2 and return this record.
    ******************************************************************************/
   public WmsOrder withShipToAddress2(String shipToAddress2)
   {
      this.shipToAddress2 = shipToAddress2;
      return (this);
   }

   /*******************************************************************************
    ** Return the ship to city.
    ******************************************************************************/
   public String getShipToCity()
   {
      return (this.shipToCity);
   }

   /*******************************************************************************
    ** Set the ship to city.
    ******************************************************************************/
   public void setShipToCity(String shipToCity)
   {
      this.shipToCity = shipToCity;
   }

   /*******************************************************************************
    ** Set the ship to city and return this record.
    ******************************************************************************/
   public WmsOrder withShipToCity(String shipToCity)
   {
      this.shipToCity = shipToCity;
      return (this);
   }

   /*******************************************************************************
    ** Return the ship to state.
    ******************************************************************************/
   public String getShipToState()
   {
      return (this.shipToState);
   }

   /*******************************************************************************
    ** Set the ship to state.
    ******************************************************************************/
   public void setShipToState(String shipToState)
   {
      this.shipToState = shipToState;
   }

   /*******************************************************************************
    ** Set the ship to state and return this record.
    ******************************************************************************/
   public WmsOrder withShipToState(String shipToState)
   {
      this.shipToState = shipToState;
      return (this);
   }

   /*******************************************************************************
    ** Return the ship to postal code.
    ******************************************************************************/
   public String getShipToPostalCode()
   {
      return (this.shipToPostalCode);
   }

   /*******************************************************************************
    ** Set the ship to postal code.
    ******************************************************************************/
   public void setShipToPostalCode(String shipToPostalCode)
   {
      this.shipToPostalCode = shipToPostalCode;
   }

   /*******************************************************************************
    ** Set the ship to postal code and return this record.
    ******************************************************************************/
   public WmsOrder withShipToPostalCode(String shipToPostalCode)
   {
      this.shipToPostalCode = shipToPostalCode;
      return (this);
   }

   /*******************************************************************************
    ** Return the ship to country.
    ******************************************************************************/
   public String getShipToCountry()
   {
      return (this.shipToCountry);
   }

   /*******************************************************************************
    ** Set the ship to country.
    ******************************************************************************/
   public void setShipToCountry(String shipToCountry)
   {
      this.shipToCountry = shipToCountry;
   }

   /*******************************************************************************
    ** Set the ship to country and return this record.
    ******************************************************************************/
   public WmsOrder withShipToCountry(String shipToCountry)
   {
      this.shipToCountry = shipToCountry;
      return (this);
   }

   /*******************************************************************************
    ** Return the ship to phone.
    ******************************************************************************/
   public String getShipToPhone()
   {
      return (this.shipToPhone);
   }

   /*******************************************************************************
    ** Set the ship to phone.
    ******************************************************************************/
   public void setShipToPhone(String shipToPhone)
   {
      this.shipToPhone = shipToPhone;
   }

   /*******************************************************************************
    ** Set the ship to phone and return this record.
    ******************************************************************************/
   public WmsOrder withShipToPhone(String shipToPhone)
   {
      this.shipToPhone = shipToPhone;
      return (this);
   }

   /*******************************************************************************
    ** Return the ship to email.
    ******************************************************************************/
   public String getShipToEmail()
   {
      return (this.shipToEmail);
   }

   /*******************************************************************************
    ** Set the ship to email.
    ******************************************************************************/
   public void setShipToEmail(String shipToEmail)
   {
      this.shipToEmail = shipToEmail;
   }

   /*******************************************************************************
    ** Set the ship to email and return this record.
    ******************************************************************************/
   public WmsOrder withShipToEmail(String shipToEmail)
   {
      this.shipToEmail = shipToEmail;
      return (this);
   }

   /*******************************************************************************
    ** Return the is residential.
    ******************************************************************************/
   public Boolean getIsResidential()
   {
      return (this.isResidential);
   }

   /*******************************************************************************
    ** Set the is residential.
    ******************************************************************************/
   public void setIsResidential(Boolean isResidential)
   {
      this.isResidential = isResidential;
   }

   /*******************************************************************************
    ** Set the is residential and return this record.
    ******************************************************************************/
   public WmsOrder withIsResidential(Boolean isResidential)
   {
      this.isResidential = isResidential;
      return (this);
   }

   /*******************************************************************************
    ** Return the special instructions.
    ******************************************************************************/
   public String getSpecialInstructions()
   {
      return (this.specialInstructions);
   }

   /*******************************************************************************
    ** Set the special instructions.
    ******************************************************************************/
   public void setSpecialInstructions(String specialInstructions)
   {
      this.specialInstructions = specialInstructions;
   }

   /*******************************************************************************
    ** Set the special instructions and return this record.
    ******************************************************************************/
   public WmsOrder withSpecialInstructions(String specialInstructions)
   {
      this.specialInstructions = specialInstructions;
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
   public WmsOrder withWaveId(Integer waveId)
   {
      this.waveId = waveId;
      return (this);
   }

   /*******************************************************************************
    ** Return the allocated date.
    ******************************************************************************/
   public Instant getAllocatedDate()
   {
      return (this.allocatedDate);
   }

   /*******************************************************************************
    ** Set the allocated date.
    ******************************************************************************/
   public void setAllocatedDate(Instant allocatedDate)
   {
      this.allocatedDate = allocatedDate;
   }

   /*******************************************************************************
    ** Set the allocated date and return this record.
    ******************************************************************************/
   public WmsOrder withAllocatedDate(Instant allocatedDate)
   {
      this.allocatedDate = allocatedDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the picked date.
    ******************************************************************************/
   public Instant getPickedDate()
   {
      return (this.pickedDate);
   }

   /*******************************************************************************
    ** Set the picked date.
    ******************************************************************************/
   public void setPickedDate(Instant pickedDate)
   {
      this.pickedDate = pickedDate;
   }

   /*******************************************************************************
    ** Set the picked date and return this record.
    ******************************************************************************/
   public WmsOrder withPickedDate(Instant pickedDate)
   {
      this.pickedDate = pickedDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the packed date.
    ******************************************************************************/
   public Instant getPackedDate()
   {
      return (this.packedDate);
   }

   /*******************************************************************************
    ** Set the packed date.
    ******************************************************************************/
   public void setPackedDate(Instant packedDate)
   {
      this.packedDate = packedDate;
   }

   /*******************************************************************************
    ** Set the packed date and return this record.
    ******************************************************************************/
   public WmsOrder withPackedDate(Instant packedDate)
   {
      this.packedDate = packedDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the shipped date.
    ******************************************************************************/
   public Instant getShippedDate()
   {
      return (this.shippedDate);
   }

   /*******************************************************************************
    ** Set the shipped date.
    ******************************************************************************/
   public void setShippedDate(Instant shippedDate)
   {
      this.shippedDate = shippedDate;
   }

   /*******************************************************************************
    ** Set the shipped date and return this record.
    ******************************************************************************/
   public WmsOrder withShippedDate(Instant shippedDate)
   {
      this.shippedDate = shippedDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the total line count.
    ******************************************************************************/
   public Integer getTotalLineCount()
   {
      return (this.totalLineCount);
   }

   /*******************************************************************************
    ** Set the total line count.
    ******************************************************************************/
   public void setTotalLineCount(Integer totalLineCount)
   {
      this.totalLineCount = totalLineCount;
   }

   /*******************************************************************************
    ** Set the total line count and return this record.
    ******************************************************************************/
   public WmsOrder withTotalLineCount(Integer totalLineCount)
   {
      this.totalLineCount = totalLineCount;
      return (this);
   }

   /*******************************************************************************
    ** Return the total unit count.
    ******************************************************************************/
   public Integer getTotalUnitCount()
   {
      return (this.totalUnitCount);
   }

   /*******************************************************************************
    ** Set the total unit count.
    ******************************************************************************/
   public void setTotalUnitCount(Integer totalUnitCount)
   {
      this.totalUnitCount = totalUnitCount;
   }

   /*******************************************************************************
    ** Set the total unit count and return this record.
    ******************************************************************************/
   public WmsOrder withTotalUnitCount(Integer totalUnitCount)
   {
      this.totalUnitCount = totalUnitCount;
      return (this);
   }

   /*******************************************************************************
    ** Return the order value.
    ******************************************************************************/
   public BigDecimal getOrderValue()
   {
      return (this.orderValue);
   }

   /*******************************************************************************
    ** Set the order value.
    ******************************************************************************/
   public void setOrderValue(BigDecimal orderValue)
   {
      this.orderValue = orderValue;
   }

   /*******************************************************************************
    ** Set the order value and return this record.
    ******************************************************************************/
   public WmsOrder withOrderValue(BigDecimal orderValue)
   {
      this.orderValue = orderValue;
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
   public WmsOrder withCreateDate(Instant createDate)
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
   public WmsOrder withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
