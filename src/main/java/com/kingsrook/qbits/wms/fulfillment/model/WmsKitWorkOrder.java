/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.fulfillment.model;


import java.time.Instant;
import com.kingsrook.qbits.wms.core.enums.KitWorkOrderStatus;
import com.kingsrook.qbits.wms.core.enums.KitWorkOrderType;
import com.kingsrook.qbits.wms.core.model.WmsClient;
import com.kingsrook.qbits.wms.core.model.WmsItem;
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
 ** QRecord Entity for WmsKitWorkOrder table -- represents a work order for
 ** assembling or disassembling kits, tracking the kit item, quantity, and
 ** progress through the assembly process.
 *******************************************************************************/
@QMetaDataProducingEntity(
   produceTableMetaData = true,
   tableMetaDataCustomizer = WmsKitWorkOrder.TableMetaDataCustomizer.class
)
public class WmsKitWorkOrder extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsKitWorkOrder";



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
            .withIcon(new QIcon().withName("build"))
            .withRecordLabelFormat("KWO-%s")
            .withRecordLabelFields("id")
            .withSection(new QFieldSection("identity", "Identity", new QIcon("badge"), Tier.T1,
               java.util.List.of("id", "kitItemId", "quantity", "workOrderTypeId", "statusId")))
            .withSection(new QFieldSection("details", "Details", new QIcon("info"), Tier.T2,
               java.util.List.of("warehouseId", "clientId", "assignedTo", "completedDate")))
            .withSection(SectionFactory.defaultT3("createDate", "modifyDate"));

         // Scope kitItemId choices to the selected clientId.
         table.getField("kitItemId").withPossibleValueSourceFilter(new QQueryFilter(
            new QFilterCriteria("clientId", QCriteriaOperator.EQUALS, "${input.clientId}")));

         return (table);
      }
   }



   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = WmsWarehouse.TABLE_NAME)
   private Integer warehouseId;

   @QField(possibleValueSourceName = WmsClient.TABLE_NAME)
   private Integer clientId;

   @QField(isRequired = true, possibleValueSourceName = WmsItem.TABLE_NAME, label = "Kit Item")
   private Integer kitItemId;

   @QField(isRequired = true)
   private Integer quantity;

   @QField(possibleValueSourceName = KitWorkOrderType.NAME, label = "Type")
   private Integer workOrderTypeId;

   @QField(possibleValueSourceName = KitWorkOrderStatus.NAME, label = "Status")
   private Integer statusId;

   @QField(maxLength = 100)
   private String assignedTo;

   @QField()
   private Instant completedDate;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsKitWorkOrder()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsKitWorkOrder(QRecord record)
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
   public WmsKitWorkOrder withId(Integer id)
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
   public WmsKitWorkOrder withWarehouseId(Integer warehouseId)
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
   public WmsKitWorkOrder withClientId(Integer clientId)
   {
      this.clientId = clientId;
      return (this);
   }

   /*******************************************************************************
    ** Return the kit item ID.
    ******************************************************************************/
   public Integer getKitItemId()
   {
      return (this.kitItemId);
   }

   /*******************************************************************************
    ** Set the kit item ID.
    ******************************************************************************/
   public void setKitItemId(Integer kitItemId)
   {
      this.kitItemId = kitItemId;
   }

   /*******************************************************************************
    ** Set the kit item ID and return this record.
    ******************************************************************************/
   public WmsKitWorkOrder withKitItemId(Integer kitItemId)
   {
      this.kitItemId = kitItemId;
      return (this);
   }

   /*******************************************************************************
    ** Return the quantity.
    ******************************************************************************/
   public Integer getQuantity()
   {
      return (this.quantity);
   }

   /*******************************************************************************
    ** Set the quantity.
    ******************************************************************************/
   public void setQuantity(Integer quantity)
   {
      this.quantity = quantity;
   }

   /*******************************************************************************
    ** Set the quantity and return this record.
    ******************************************************************************/
   public WmsKitWorkOrder withQuantity(Integer quantity)
   {
      this.quantity = quantity;
      return (this);
   }

   /*******************************************************************************
    ** Return the work order type ID.
    ******************************************************************************/
   public Integer getWorkOrderTypeId()
   {
      return (this.workOrderTypeId);
   }

   /*******************************************************************************
    ** Set the work order type ID.
    ******************************************************************************/
   public void setWorkOrderTypeId(Integer workOrderTypeId)
   {
      this.workOrderTypeId = workOrderTypeId;
   }

   /*******************************************************************************
    ** Set the work order type ID and return this record.
    ******************************************************************************/
   public WmsKitWorkOrder withWorkOrderTypeId(Integer workOrderTypeId)
   {
      this.workOrderTypeId = workOrderTypeId;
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
   public WmsKitWorkOrder withStatusId(Integer statusId)
   {
      this.statusId = statusId;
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
   public WmsKitWorkOrder withAssignedTo(String assignedTo)
   {
      this.assignedTo = assignedTo;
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
   public WmsKitWorkOrder withCompletedDate(Instant completedDate)
   {
      this.completedDate = completedDate;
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
   public WmsKitWorkOrder withCreateDate(Instant createDate)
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
   public WmsKitWorkOrder withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
