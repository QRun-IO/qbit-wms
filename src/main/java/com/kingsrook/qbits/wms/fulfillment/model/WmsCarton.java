/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.fulfillment.model;


import java.math.BigDecimal;
import java.time.Instant;
import com.kingsrook.qbits.wms.core.enums.CartonStatus;
import com.kingsrook.qqq.backend.core.exceptions.QException;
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
 ** QRecord Entity for WmsCarton table -- represents a physical shipping carton
 ** within an order, tracking dimensions, weight, and shipping label status.
 *******************************************************************************/
@QMetaDataProducingEntity(
   producePossibleValueSource = true,
   produceTableMetaData = true,
   tableMetaDataCustomizer = WmsCarton.TableMetaDataCustomizer.class,
   childTables = {
      @ChildTable(
         childTableEntityClass = WmsCartonLine.class,
         joinFieldName = "cartonId",
         childJoin = @ChildJoin(enabled = true),
         childRecordListWidget = @ChildRecordListWidget(label = "Carton Lines", enabled = true, maxRows = 50))
   }
)
public class WmsCarton extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsCarton";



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
         String lineChildJoinName = com.kingsrook.qqq.backend.core.model.metadata.joins.QJoinMetaData.makeInferredJoinName(WmsCarton.TABLE_NAME, WmsCartonLine.TABLE_NAME);

         table
            .withIcon(new QIcon().withName("inventory_2"))
            .withRecordLabelFormat("%s")
            .withRecordLabelFields("cartonNumber")
            .withSection(new QFieldSection("identity", "Identity", new QIcon("badge"), Tier.T1,
               java.util.List.of("id", "orderId", "cartonNumber", "cartonTypeId", "statusId")))
            .withSection(new QFieldSection("dimensions", "Dimensions", new QIcon("straighten"), Tier.T2,
               java.util.List.of("weightLbs", "lengthIn", "widthIn", "heightIn")))
            .withSection(new QFieldSection("shipping", "Shipping", new QIcon("local_shipping"), Tier.T2,
               java.util.List.of("trackingNumber", "labelPrinted")))
            .withSection(SectionFactory.customT2("cartonLines", new QIcon("list")).withWidgetName(lineChildJoinName))
            .withSection(SectionFactory.defaultT3("createDate", "modifyDate"));

         return (table);
      }
   }



   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = WmsOrder.TABLE_NAME)
   private Integer orderId;

   @QField(maxLength = 50)
   private String cartonNumber;

   @QField(possibleValueSourceName = WmsCartonType.TABLE_NAME, label = "Carton Type")
   private Integer cartonTypeId;

   @QField()
   private BigDecimal weightLbs;

   @QField()
   private BigDecimal lengthIn;

   @QField()
   private BigDecimal widthIn;

   @QField()
   private BigDecimal heightIn;

   @QField(maxLength = 100)
   private String trackingNumber;

   @QField()
   private Boolean labelPrinted;

   @QField(possibleValueSourceName = CartonStatus.NAME, label = "Status")
   private Integer statusId;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsCarton()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsCarton(QRecord record)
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
   public WmsCarton withId(Integer id)
   {
      this.id = id;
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
   public WmsCarton withOrderId(Integer orderId)
   {
      this.orderId = orderId;
      return (this);
   }

   /*******************************************************************************
    ** Return the carton number.
    ******************************************************************************/
   public String getCartonNumber()
   {
      return (this.cartonNumber);
   }

   /*******************************************************************************
    ** Set the carton number.
    ******************************************************************************/
   public void setCartonNumber(String cartonNumber)
   {
      this.cartonNumber = cartonNumber;
   }

   /*******************************************************************************
    ** Set the carton number and return this record.
    ******************************************************************************/
   public WmsCarton withCartonNumber(String cartonNumber)
   {
      this.cartonNumber = cartonNumber;
      return (this);
   }

   /*******************************************************************************
    ** Return the carton type ID.
    ******************************************************************************/
   public Integer getCartonTypeId()
   {
      return (this.cartonTypeId);
   }

   /*******************************************************************************
    ** Set the carton type ID.
    ******************************************************************************/
   public void setCartonTypeId(Integer cartonTypeId)
   {
      this.cartonTypeId = cartonTypeId;
   }

   /*******************************************************************************
    ** Set the carton type ID and return this record.
    ******************************************************************************/
   public WmsCarton withCartonTypeId(Integer cartonTypeId)
   {
      this.cartonTypeId = cartonTypeId;
      return (this);
   }

   /*******************************************************************************
    ** Return the weight lbs.
    ******************************************************************************/
   public BigDecimal getWeightLbs()
   {
      return (this.weightLbs);
   }

   /*******************************************************************************
    ** Set the weight lbs.
    ******************************************************************************/
   public void setWeightLbs(BigDecimal weightLbs)
   {
      this.weightLbs = weightLbs;
   }

   /*******************************************************************************
    ** Set the weight lbs and return this record.
    ******************************************************************************/
   public WmsCarton withWeightLbs(BigDecimal weightLbs)
   {
      this.weightLbs = weightLbs;
      return (this);
   }

   /*******************************************************************************
    ** Return the length in.
    ******************************************************************************/
   public BigDecimal getLengthIn()
   {
      return (this.lengthIn);
   }

   /*******************************************************************************
    ** Set the length in.
    ******************************************************************************/
   public void setLengthIn(BigDecimal lengthIn)
   {
      this.lengthIn = lengthIn;
   }

   /*******************************************************************************
    ** Set the length in and return this record.
    ******************************************************************************/
   public WmsCarton withLengthIn(BigDecimal lengthIn)
   {
      this.lengthIn = lengthIn;
      return (this);
   }

   /*******************************************************************************
    ** Return the width in.
    ******************************************************************************/
   public BigDecimal getWidthIn()
   {
      return (this.widthIn);
   }

   /*******************************************************************************
    ** Set the width in.
    ******************************************************************************/
   public void setWidthIn(BigDecimal widthIn)
   {
      this.widthIn = widthIn;
   }

   /*******************************************************************************
    ** Set the width in and return this record.
    ******************************************************************************/
   public WmsCarton withWidthIn(BigDecimal widthIn)
   {
      this.widthIn = widthIn;
      return (this);
   }

   /*******************************************************************************
    ** Return the height in.
    ******************************************************************************/
   public BigDecimal getHeightIn()
   {
      return (this.heightIn);
   }

   /*******************************************************************************
    ** Set the height in.
    ******************************************************************************/
   public void setHeightIn(BigDecimal heightIn)
   {
      this.heightIn = heightIn;
   }

   /*******************************************************************************
    ** Set the height in and return this record.
    ******************************************************************************/
   public WmsCarton withHeightIn(BigDecimal heightIn)
   {
      this.heightIn = heightIn;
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
   public WmsCarton withTrackingNumber(String trackingNumber)
   {
      this.trackingNumber = trackingNumber;
      return (this);
   }

   /*******************************************************************************
    ** Return the label printed.
    ******************************************************************************/
   public Boolean getLabelPrinted()
   {
      return (this.labelPrinted);
   }

   /*******************************************************************************
    ** Set the label printed.
    ******************************************************************************/
   public void setLabelPrinted(Boolean labelPrinted)
   {
      this.labelPrinted = labelPrinted;
   }

   /*******************************************************************************
    ** Set the label printed and return this record.
    ******************************************************************************/
   public WmsCarton withLabelPrinted(Boolean labelPrinted)
   {
      this.labelPrinted = labelPrinted;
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
   public WmsCarton withStatusId(Integer statusId)
   {
      this.statusId = statusId;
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
   public WmsCarton withCreateDate(Instant createDate)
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
   public WmsCarton withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
