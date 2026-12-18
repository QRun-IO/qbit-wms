/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.returns.model;


import java.time.Instant;
import com.kingsrook.qbits.wms.core.enums.ReturnAuthorizationStatus;
import com.kingsrook.qbits.wms.core.enums.ReturnReasonCode;
import com.kingsrook.qbits.wms.core.model.WmsClient;
import com.kingsrook.qbits.wms.core.model.WmsWarehouse;
import com.kingsrook.qbits.wms.fulfillment.model.WmsOrder;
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
 ** QRecord Entity for WmsReturnAuthorization table -- represents a return
 ** merchandise authorization (RMA) tracking the return of items from a
 ** customer order through receipt, inspection, and disposition.
 *******************************************************************************/
@QMetaDataProducingEntity(
   producePossibleValueSource = true,
   produceTableMetaData = true,
   tableMetaDataCustomizer = WmsReturnAuthorization.TableMetaDataCustomizer.class,
   childTables = {
      @ChildTable(
         childTableEntityClass = WmsReturnAuthorizationLine.class,
         joinFieldName = "returnAuthorizationId",
         childJoin = @ChildJoin(enabled = true),
         childRecordListWidget = @ChildRecordListWidget(label = "Return Lines", enabled = true, maxRows = 50))
   }
)
public class WmsReturnAuthorization extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsReturnAuthorization";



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
         String lineChildJoinName = com.kingsrook.qqq.backend.core.model.metadata.joins.QJoinMetaData.makeInferredJoinName(
            WmsReturnAuthorization.TABLE_NAME, WmsReturnAuthorizationLine.TABLE_NAME);

         table
            .withIcon(new QIcon().withName("assignment_return"))
            .withRecordLabelFormat("RMA-%s")
            .withRecordLabelFields("rmaNumber")
            .withSection(new QFieldSection("identity", "Identity", new QIcon("badge"), Tier.T1,
               java.util.List.of("id", "rmaNumber", "statusId", "reasonCodeId", "customerName")))
            .withSection(new QFieldSection("references", "References", new QIcon("link"), Tier.T2,
               java.util.List.of("warehouseId", "clientId", "originalOrderId")))
            .withSection(SectionFactory.customT2("returnLines", new QIcon("list")).withWidgetName(lineChildJoinName))
            .withSection(new QFieldSection("timeline", "Timeline", new QIcon("event"), Tier.T2,
               java.util.List.of("authorizedDate", "expectedReceiptDate", "receivedDate", "closedDate")))
            .withSection(new QFieldSection("details", "Details", new QIcon("info"), Tier.T2,
               java.util.List.of("notes")))
            .withSection(SectionFactory.defaultT3("createDate", "modifyDate"));

         // Scope originalOrderId choices to the selected warehouseId and clientId.
         table.getField("originalOrderId").withPossibleValueSourceFilter(new QQueryFilter(
            new QFilterCriteria("warehouseId", QCriteriaOperator.EQUALS, "${input.warehouseId}"),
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

   @QField(isRequired = true, maxLength = 50)
   private String rmaNumber;

   @QField(possibleValueSourceName = WmsOrder.TABLE_NAME, label = "Original Order")
   private Integer originalOrderId;

   @QField(maxLength = 100)
   private String customerName;

   @QField(possibleValueSourceName = ReturnReasonCode.NAME, label = "Reason Code")
   private Integer reasonCodeId;

   @QField(possibleValueSourceName = ReturnAuthorizationStatus.NAME, label = "Status")
   private Integer statusId;

   @QField()
   private Instant authorizedDate;

   @QField()
   private Instant expectedReceiptDate;

   @QField()
   private Instant receivedDate;

   @QField()
   private Instant closedDate;

   @QField(maxLength = 2000)
   private String notes;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsReturnAuthorization()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsReturnAuthorization(QRecord record)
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
   public WmsReturnAuthorization withId(Integer id)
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
   public WmsReturnAuthorization withWarehouseId(Integer warehouseId)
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
   public WmsReturnAuthorization withClientId(Integer clientId)
   {
      this.clientId = clientId;
      return (this);
   }

   /*******************************************************************************
    ** Return the rma number.
    ******************************************************************************/
   public String getRmaNumber()
   {
      return (this.rmaNumber);
   }

   /*******************************************************************************
    ** Set the rma number.
    ******************************************************************************/
   public void setRmaNumber(String rmaNumber)
   {
      this.rmaNumber = rmaNumber;
   }

   /*******************************************************************************
    ** Set the rma number and return this record.
    ******************************************************************************/
   public WmsReturnAuthorization withRmaNumber(String rmaNumber)
   {
      this.rmaNumber = rmaNumber;
      return (this);
   }

   /*******************************************************************************
    ** Return the original order ID.
    ******************************************************************************/
   public Integer getOriginalOrderId()
   {
      return (this.originalOrderId);
   }

   /*******************************************************************************
    ** Set the original order ID.
    ******************************************************************************/
   public void setOriginalOrderId(Integer originalOrderId)
   {
      this.originalOrderId = originalOrderId;
   }

   /*******************************************************************************
    ** Set the original order ID and return this record.
    ******************************************************************************/
   public WmsReturnAuthorization withOriginalOrderId(Integer originalOrderId)
   {
      this.originalOrderId = originalOrderId;
      return (this);
   }

   /*******************************************************************************
    ** Return the customer name.
    ******************************************************************************/
   public String getCustomerName()
   {
      return (this.customerName);
   }

   /*******************************************************************************
    ** Set the customer name.
    ******************************************************************************/
   public void setCustomerName(String customerName)
   {
      this.customerName = customerName;
   }

   /*******************************************************************************
    ** Set the customer name and return this record.
    ******************************************************************************/
   public WmsReturnAuthorization withCustomerName(String customerName)
   {
      this.customerName = customerName;
      return (this);
   }

   /*******************************************************************************
    ** Return the reason code ID.
    ******************************************************************************/
   public Integer getReasonCodeId()
   {
      return (this.reasonCodeId);
   }

   /*******************************************************************************
    ** Set the reason code ID.
    ******************************************************************************/
   public void setReasonCodeId(Integer reasonCodeId)
   {
      this.reasonCodeId = reasonCodeId;
   }

   /*******************************************************************************
    ** Set the reason code ID and return this record.
    ******************************************************************************/
   public WmsReturnAuthorization withReasonCodeId(Integer reasonCodeId)
   {
      this.reasonCodeId = reasonCodeId;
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
   public WmsReturnAuthorization withStatusId(Integer statusId)
   {
      this.statusId = statusId;
      return (this);
   }

   /*******************************************************************************
    ** Return the authorized date.
    ******************************************************************************/
   public Instant getAuthorizedDate()
   {
      return (this.authorizedDate);
   }

   /*******************************************************************************
    ** Set the authorized date.
    ******************************************************************************/
   public void setAuthorizedDate(Instant authorizedDate)
   {
      this.authorizedDate = authorizedDate;
   }

   /*******************************************************************************
    ** Set the authorized date and return this record.
    ******************************************************************************/
   public WmsReturnAuthorization withAuthorizedDate(Instant authorizedDate)
   {
      this.authorizedDate = authorizedDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the expected receipt date.
    ******************************************************************************/
   public Instant getExpectedReceiptDate()
   {
      return (this.expectedReceiptDate);
   }

   /*******************************************************************************
    ** Set the expected receipt date.
    ******************************************************************************/
   public void setExpectedReceiptDate(Instant expectedReceiptDate)
   {
      this.expectedReceiptDate = expectedReceiptDate;
   }

   /*******************************************************************************
    ** Set the expected receipt date and return this record.
    ******************************************************************************/
   public WmsReturnAuthorization withExpectedReceiptDate(Instant expectedReceiptDate)
   {
      this.expectedReceiptDate = expectedReceiptDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the received date.
    ******************************************************************************/
   public Instant getReceivedDate()
   {
      return (this.receivedDate);
   }

   /*******************************************************************************
    ** Set the received date.
    ******************************************************************************/
   public void setReceivedDate(Instant receivedDate)
   {
      this.receivedDate = receivedDate;
   }

   /*******************************************************************************
    ** Set the received date and return this record.
    ******************************************************************************/
   public WmsReturnAuthorization withReceivedDate(Instant receivedDate)
   {
      this.receivedDate = receivedDate;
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
   public WmsReturnAuthorization withClosedDate(Instant closedDate)
   {
      this.closedDate = closedDate;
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
   public WmsReturnAuthorization withNotes(String notes)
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
   public WmsReturnAuthorization withCreateDate(Instant createDate)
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
   public WmsReturnAuthorization withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
