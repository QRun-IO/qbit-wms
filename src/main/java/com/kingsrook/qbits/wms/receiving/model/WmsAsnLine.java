/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.receiving.model;


import java.time.Instant;
import java.time.LocalDate;
import com.kingsrook.qbits.wms.core.model.WmsItem;
import com.kingsrook.qbits.wms.core.model.WmsUnitOfMeasure;
import com.kingsrook.qqq.backend.core.model.actions.tables.query.QCriteriaOperator;
import com.kingsrook.qqq.backend.core.model.actions.tables.query.QFilterCriteria;
import com.kingsrook.qqq.backend.core.model.actions.tables.query.QQueryFilter;
import com.kingsrook.qqq.backend.core.model.data.QField;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import com.kingsrook.qqq.backend.core.model.data.QRecordEntity;
import com.kingsrook.qqq.backend.core.model.metadata.QInstance;
import com.kingsrook.qqq.backend.core.model.metadata.producers.MetaDataCustomizerInterface;
import com.kingsrook.qqq.backend.core.model.metadata.producers.annotations.QMetaDataProducingEntity;
import com.kingsrook.qqq.backend.core.model.metadata.tables.QTableMetaData;


/*******************************************************************************
 ** QRecord Entity for WmsAsnLine table -- individual line items expected on an
 ** Advanced Shipping Notice, with item, quantity, and lot tracking details.
 *******************************************************************************/
@QMetaDataProducingEntity(tableMetaDataCustomizer = WmsAsnLine.TableMetaDataCustomizer.class, produceTableMetaData = true)
public class WmsAsnLine extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsAsnLine";



   /*******************************************************************************
    ** Customize dependent choices after entity fields have been produced.
    *******************************************************************************/
   public static class TableMetaDataCustomizer implements MetaDataCustomizerInterface<QTableMetaData>
   {
      /***************************************************************************
       ** Restrict possible values to the current form scope.
       ***************************************************************************/
      @Override
      public QTableMetaData customizeMetaData(QInstance qInstance, QTableMetaData table)
      {
         // Scope uomId choices to the selected itemId.
         table.getField("uomId").withPossibleValueSourceFilter(new QQueryFilter(
            new QFilterCriteria("itemId", QCriteriaOperator.EQUALS, "${input.itemId}")));

         return (table);
      }
   }



   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = WmsAsn.TABLE_NAME)
   private Integer asnId;

   @QField(isRequired = true, possibleValueSourceName = WmsItem.TABLE_NAME)
   private Integer itemId;

   @QField()
   private Integer expectedQuantity;

   @QField(possibleValueSourceName = WmsUnitOfMeasure.TABLE_NAME, label = "UOM")
   private Integer uomId;

   @QField(maxLength = 50)
   private String lotNumber;

   @QField()
   private LocalDate expirationDate;

   @QField(maxLength = 100)
   private String lpnBarcode;

   @QField()
   private Integer lineNumber;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsAsnLine()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsAsnLine(QRecord record)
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
   public WmsAsnLine withId(Integer id)
   {
      this.id = id;
      return (this);
   }

   /*******************************************************************************
    ** Return the asn ID.
    ******************************************************************************/
   public Integer getAsnId()
   {
      return (this.asnId);
   }

   /*******************************************************************************
    ** Set the asn ID.
    ******************************************************************************/
   public void setAsnId(Integer asnId)
   {
      this.asnId = asnId;
   }

   /*******************************************************************************
    ** Set the asn ID and return this record.
    ******************************************************************************/
   public WmsAsnLine withAsnId(Integer asnId)
   {
      this.asnId = asnId;
      return (this);
   }

   /*******************************************************************************
    ** Return the item ID.
    ******************************************************************************/
   public Integer getItemId()
   {
      return (this.itemId);
   }

   /*******************************************************************************
    ** Set the item ID.
    ******************************************************************************/
   public void setItemId(Integer itemId)
   {
      this.itemId = itemId;
   }

   /*******************************************************************************
    ** Set the item ID and return this record.
    ******************************************************************************/
   public WmsAsnLine withItemId(Integer itemId)
   {
      this.itemId = itemId;
      return (this);
   }

   /*******************************************************************************
    ** Return the expected quantity.
    ******************************************************************************/
   public Integer getExpectedQuantity()
   {
      return (this.expectedQuantity);
   }

   /*******************************************************************************
    ** Set the expected quantity.
    ******************************************************************************/
   public void setExpectedQuantity(Integer expectedQuantity)
   {
      this.expectedQuantity = expectedQuantity;
   }

   /*******************************************************************************
    ** Set the expected quantity and return this record.
    ******************************************************************************/
   public WmsAsnLine withExpectedQuantity(Integer expectedQuantity)
   {
      this.expectedQuantity = expectedQuantity;
      return (this);
   }

   /*******************************************************************************
    ** Return the uom ID.
    ******************************************************************************/
   public Integer getUomId()
   {
      return (this.uomId);
   }

   /*******************************************************************************
    ** Set the uom ID.
    ******************************************************************************/
   public void setUomId(Integer uomId)
   {
      this.uomId = uomId;
   }

   /*******************************************************************************
    ** Set the uom ID and return this record.
    ******************************************************************************/
   public WmsAsnLine withUomId(Integer uomId)
   {
      this.uomId = uomId;
      return (this);
   }

   /*******************************************************************************
    ** Return the lot number.
    ******************************************************************************/
   public String getLotNumber()
   {
      return (this.lotNumber);
   }

   /*******************************************************************************
    ** Set the lot number.
    ******************************************************************************/
   public void setLotNumber(String lotNumber)
   {
      this.lotNumber = lotNumber;
   }

   /*******************************************************************************
    ** Set the lot number and return this record.
    ******************************************************************************/
   public WmsAsnLine withLotNumber(String lotNumber)
   {
      this.lotNumber = lotNumber;
      return (this);
   }

   /*******************************************************************************
    ** Return the expiration date.
    ******************************************************************************/
   public LocalDate getExpirationDate()
   {
      return (this.expirationDate);
   }

   /*******************************************************************************
    ** Set the expiration date.
    ******************************************************************************/
   public void setExpirationDate(LocalDate expirationDate)
   {
      this.expirationDate = expirationDate;
   }

   /*******************************************************************************
    ** Set the expiration date and return this record.
    ******************************************************************************/
   public WmsAsnLine withExpirationDate(LocalDate expirationDate)
   {
      this.expirationDate = expirationDate;
      return (this);
   }

   /*******************************************************************************
    ** Return the lpn barcode.
    ******************************************************************************/
   public String getLpnBarcode()
   {
      return (this.lpnBarcode);
   }

   /*******************************************************************************
    ** Set the lpn barcode.
    ******************************************************************************/
   public void setLpnBarcode(String lpnBarcode)
   {
      this.lpnBarcode = lpnBarcode;
   }

   /*******************************************************************************
    ** Set the lpn barcode and return this record.
    ******************************************************************************/
   public WmsAsnLine withLpnBarcode(String lpnBarcode)
   {
      this.lpnBarcode = lpnBarcode;
      return (this);
   }

   /*******************************************************************************
    ** Return the line number.
    ******************************************************************************/
   public Integer getLineNumber()
   {
      return (this.lineNumber);
   }

   /*******************************************************************************
    ** Set the line number.
    ******************************************************************************/
   public void setLineNumber(Integer lineNumber)
   {
      this.lineNumber = lineNumber;
   }

   /*******************************************************************************
    ** Set the line number and return this record.
    ******************************************************************************/
   public WmsAsnLine withLineNumber(Integer lineNumber)
   {
      this.lineNumber = lineNumber;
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
   public WmsAsnLine withCreateDate(Instant createDate)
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
   public WmsAsnLine withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
