/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.billing.model;


import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import com.kingsrook.qbits.wms.core.enums.InvoiceStatus;
import com.kingsrook.qbits.wms.core.model.WmsClient;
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
 ** QRecord Entity for WmsInvoice table -- represents a billing invoice sent
 ** to a 3PL client for warehouse services rendered during a billing period.
 *******************************************************************************/
@QMetaDataProducingEntity(
   producePossibleValueSource = true,
   produceTableMetaData = true,
   tableMetaDataCustomizer = WmsInvoice.TableMetaDataCustomizer.class,
   childTables = {
      @ChildTable(
         childTableEntityClass = WmsInvoiceLine.class,
         joinFieldName = "invoiceId",
         childJoin = @ChildJoin(enabled = true),
         childRecordListWidget = @ChildRecordListWidget(label = "Invoice Lines", enabled = true, maxRows = 50))
   }
)
public class WmsInvoice extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsInvoice";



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
         String lineChildJoinName = com.kingsrook.qqq.backend.core.model.metadata.joins.QJoinMetaData.makeInferredJoinName(WmsInvoice.TABLE_NAME, WmsInvoiceLine.TABLE_NAME);

         table
            .withIcon(new QIcon().withName("receipt_long"))
            .withRecordLabelFormat("INV-%s")
            .withRecordLabelFields("invoiceNumber")
            .withSection(new QFieldSection("identity", "Identity", new QIcon("badge"), Tier.T1,
               java.util.List.of("id", "clientId", "invoiceNumber", "statusId")))
            .withSection(new QFieldSection("billing", "Billing Period", new QIcon("date_range"), Tier.T2,
               java.util.List.of("billingPeriodStart", "billingPeriodEnd", "generatedDate", "sentDate", "dueDate", "paidDate")))
            .withSection(new QFieldSection("totals", "Totals", new QIcon("payments"), Tier.T2,
               java.util.List.of("subtotal", "tax", "total")))
            .withSection(SectionFactory.customT2("invoiceLines", new QIcon("list")).withWidgetName(lineChildJoinName))
            .withSection(new QFieldSection("details", "Details", new QIcon("info"), Tier.T2,
               java.util.List.of("externalInvoiceId", "notes")))
            .withSection(SectionFactory.defaultT3("createDate", "modifyDate"));

         return (table);
      }
   }



   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = WmsClient.TABLE_NAME)
   private Integer clientId;

   @QField(isRequired = true, maxLength = 50)
   private String invoiceNumber;

   @QField()
   private LocalDate billingPeriodStart;

   @QField()
   private LocalDate billingPeriodEnd;

   @QField()
   private BigDecimal subtotal;

   @QField()
   private BigDecimal tax;

   @QField()
   private BigDecimal total;

   @QField(possibleValueSourceName = InvoiceStatus.NAME, label = "Status")
   private Integer statusId;

   @QField()
   private Instant generatedDate;

   @QField()
   private Instant sentDate;

   @QField()
   private LocalDate dueDate;

   @QField()
   private Instant paidDate;

   @QField(maxLength = 2000)
   private String notes;

   @QField(maxLength = 100)
   private String externalInvoiceId;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsInvoice()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsInvoice(QRecord record)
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
   public WmsInvoice withId(Integer id)
   {
      this.id = id;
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
   public WmsInvoice withClientId(Integer clientId)
   {
      this.clientId = clientId;
      return (this);
   }

   /*******************************************************************************
    ** Return the invoice number.
    ******************************************************************************/
   public String getInvoiceNumber()
   {
      return (this.invoiceNumber);
   }

   /*******************************************************************************
    ** Set the invoice number.
    ******************************************************************************/
   public void setInvoiceNumber(String invoiceNumber)
   {
      this.invoiceNumber = invoiceNumber;
   }

   /*******************************************************************************
    ** Set the invoice number and return this record.
    ******************************************************************************/
   public WmsInvoice withInvoiceNumber(String invoiceNumber)
   {
      this.invoiceNumber = invoiceNumber;
      return (this);
   }

   /*******************************************************************************
    ** Return the billing period start.
    ******************************************************************************/
   public LocalDate getBillingPeriodStart()
   {
      return (this.billingPeriodStart);
   }

   /*******************************************************************************
    ** Set the billing period start.
    ******************************************************************************/
   public void setBillingPeriodStart(LocalDate billingPeriodStart)
   {
      this.billingPeriodStart = billingPeriodStart;
   }

   /*******************************************************************************
    ** Set the billing period start and return this record.
    ******************************************************************************/
   public WmsInvoice withBillingPeriodStart(LocalDate billingPeriodStart)
   {
      this.billingPeriodStart = billingPeriodStart;
      return (this);
   }

   /*******************************************************************************
    ** Return the billing period end.
    ******************************************************************************/
   public LocalDate getBillingPeriodEnd()
   {
      return (this.billingPeriodEnd);
   }

   /*******************************************************************************
    ** Set the billing period end.
    ******************************************************************************/
   public void setBillingPeriodEnd(LocalDate billingPeriodEnd)
   {
      this.billingPeriodEnd = billingPeriodEnd;
   }

   /*******************************************************************************
    ** Set the billing period end and return this record.
    ******************************************************************************/
   public WmsInvoice withBillingPeriodEnd(LocalDate billingPeriodEnd)
   {
      this.billingPeriodEnd = billingPeriodEnd;
      return (this);
   }

   /*******************************************************************************
    ** Return the subtotal.
    ******************************************************************************/
   public BigDecimal getSubtotal()
   {
      return (this.subtotal);
   }

   /*******************************************************************************
    ** Set the subtotal.
    ******************************************************************************/
   public void setSubtotal(BigDecimal subtotal)
   {
      this.subtotal = subtotal;
   }

   /*******************************************************************************
    ** Set the subtotal and return this record.
    ******************************************************************************/
   public WmsInvoice withSubtotal(BigDecimal subtotal)
   {
      this.subtotal = subtotal;
      return (this);
   }

   /*******************************************************************************
    ** Return the tax.
    ******************************************************************************/
   public BigDecimal getTax()
   {
      return (this.tax);
   }

   /*******************************************************************************
    ** Set the tax.
    ******************************************************************************/
   public void setTax(BigDecimal tax)
   {
      this.tax = tax;
   }

   /*******************************************************************************
    ** Set the tax and return this record.
    ******************************************************************************/
   public WmsInvoice withTax(BigDecimal tax)
   {
      this.tax = tax;
      return (this);
   }

   /*******************************************************************************
    ** Return the total.
    ******************************************************************************/
   public BigDecimal getTotal()
   {
      return (this.total);
   }

   /*******************************************************************************
    ** Set the total.
    ******************************************************************************/
   public void setTotal(BigDecimal total)
   {
      this.total = total;
   }

   /*******************************************************************************
    ** Set the total and return this record.
    ******************************************************************************/
   public WmsInvoice withTotal(BigDecimal total)
   {
      this.total = total;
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
   public WmsInvoice withStatusId(Integer statusId)
   {
      this.statusId = statusId;
      return (this);
   }

   /*******************************************************************************
    ** Return the generated date.
    ******************************************************************************/
   public Instant getGeneratedDate()
   {
      return (this.generatedDate);
   }

   /*******************************************************************************
    ** Set the generated date.
    ******************************************************************************/
   public void setGeneratedDate(Instant generatedDate)
   {
      this.generatedDate = generatedDate;
   }

   /*******************************************************************************
    ** Set the generated date and return this record.
    ******************************************************************************/
   public WmsInvoice withGeneratedDate(Instant generatedDate)
   {
      this.generatedDate = generatedDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the sent date.
    ******************************************************************************/
   public Instant getSentDate()
   {
      return (this.sentDate);
   }

   /*******************************************************************************
    ** Set the sent date.
    ******************************************************************************/
   public void setSentDate(Instant sentDate)
   {
      this.sentDate = sentDate;
   }

   /*******************************************************************************
    ** Set the sent date and return this record.
    ******************************************************************************/
   public WmsInvoice withSentDate(Instant sentDate)
   {
      this.sentDate = sentDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the due date.
    ******************************************************************************/
   public LocalDate getDueDate()
   {
      return (this.dueDate);
   }

   /*******************************************************************************
    ** Set the due date.
    ******************************************************************************/
   public void setDueDate(LocalDate dueDate)
   {
      this.dueDate = dueDate;
   }

   /*******************************************************************************
    ** Set the due date and return this record.
    ******************************************************************************/
   public WmsInvoice withDueDate(LocalDate dueDate)
   {
      this.dueDate = dueDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the paid date.
    ******************************************************************************/
   public Instant getPaidDate()
   {
      return (this.paidDate);
   }

   /*******************************************************************************
    ** Set the paid date.
    ******************************************************************************/
   public void setPaidDate(Instant paidDate)
   {
      this.paidDate = paidDate;
   }

   /*******************************************************************************
    ** Set the paid date and return this record.
    ******************************************************************************/
   public WmsInvoice withPaidDate(Instant paidDate)
   {
      this.paidDate = paidDate;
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
   public WmsInvoice withNotes(String notes)
   {
      this.notes = notes;
      return (this);
   }

   /*******************************************************************************
    ** Return the external invoice ID.
    ******************************************************************************/
   public String getExternalInvoiceId()
   {
      return (this.externalInvoiceId);
   }

   /*******************************************************************************
    ** Set the external invoice ID.
    ******************************************************************************/
   public void setExternalInvoiceId(String externalInvoiceId)
   {
      this.externalInvoiceId = externalInvoiceId;
   }

   /*******************************************************************************
    ** Set the external invoice ID and return this record.
    ******************************************************************************/
   public WmsInvoice withExternalInvoiceId(String externalInvoiceId)
   {
      this.externalInvoiceId = externalInvoiceId;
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
   public WmsInvoice withCreateDate(Instant createDate)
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
   public WmsInvoice withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
