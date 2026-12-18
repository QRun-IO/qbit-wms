/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.fulfillment.model;


import java.time.Instant;
import com.kingsrook.qbits.wms.core.model.WmsClient;
import com.kingsrook.qbits.wms.core.model.WmsItem;
import com.kingsrook.qbits.wms.core.model.WmsUnitOfMeasure;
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
 ** QRecord Entity for WmsKitBom table -- defines the bill of materials for a
 ** kit item, mapping a finished kit to its component items and quantities.
 *******************************************************************************/
@QMetaDataProducingEntity(
   produceTableMetaData = true,
   tableMetaDataCustomizer = WmsKitBom.TableMetaDataCustomizer.class
)
public class WmsKitBom extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsKitBom";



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
            .withIcon(new QIcon().withName("account_tree"))
            .withRecordLabelFormat("%s")
            .withRecordLabelFields("id")
            .withSection(new QFieldSection("identity", "Identity", new QIcon("badge"), Tier.T1,
               java.util.List.of("id", "kitItemId", "componentItemId", "componentQuantity")))
            .withSection(new QFieldSection("details", "Details", new QIcon("info"), Tier.T2,
               java.util.List.of("componentUomId", "clientId")))
            .withSection(SectionFactory.defaultT3("createDate", "modifyDate"));

         // Scope componentUomId choices to the selected componentItemId.
         table.getField("componentUomId").withPossibleValueSourceFilter(new QQueryFilter(
            new QFilterCriteria("itemId", QCriteriaOperator.EQUALS, "${input.componentItemId}")));

         // Scope kitItemId choices to the selected clientId.
         table.getField("kitItemId").withPossibleValueSourceFilter(new QQueryFilter(
            new QFilterCriteria("clientId", QCriteriaOperator.EQUALS, "${input.clientId}")));

         // Scope componentItemId choices to the selected clientId.
         table.getField("componentItemId").withPossibleValueSourceFilter(new QQueryFilter(
            new QFilterCriteria("clientId", QCriteriaOperator.EQUALS, "${input.clientId}")));

         return (table);
      }
   }



   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, possibleValueSourceName = WmsItem.TABLE_NAME, label = "Kit Item")
   private Integer kitItemId;

   @QField(isRequired = true, possibleValueSourceName = WmsItem.TABLE_NAME, label = "Component Item")
   private Integer componentItemId;

   @QField(isRequired = true)
   private Integer componentQuantity;

   @QField(possibleValueSourceName = WmsUnitOfMeasure.TABLE_NAME, label = "Component UOM")
   private Integer componentUomId;

   @QField(possibleValueSourceName = WmsClient.TABLE_NAME)
   private Integer clientId;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsKitBom()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsKitBom(QRecord record)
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
   public WmsKitBom withId(Integer id)
   {
      this.id = id;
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
   public WmsKitBom withKitItemId(Integer kitItemId)
   {
      this.kitItemId = kitItemId;
      return (this);
   }

   /*******************************************************************************
    ** Return the component item ID.
    ******************************************************************************/
   public Integer getComponentItemId()
   {
      return (this.componentItemId);
   }

   /*******************************************************************************
    ** Set the component item ID.
    ******************************************************************************/
   public void setComponentItemId(Integer componentItemId)
   {
      this.componentItemId = componentItemId;
   }

   /*******************************************************************************
    ** Set the component item ID and return this record.
    ******************************************************************************/
   public WmsKitBom withComponentItemId(Integer componentItemId)
   {
      this.componentItemId = componentItemId;
      return (this);
   }

   /*******************************************************************************
    ** Return the component quantity.
    ******************************************************************************/
   public Integer getComponentQuantity()
   {
      return (this.componentQuantity);
   }

   /*******************************************************************************
    ** Set the component quantity.
    ******************************************************************************/
   public void setComponentQuantity(Integer componentQuantity)
   {
      this.componentQuantity = componentQuantity;
   }

   /*******************************************************************************
    ** Set the component quantity and return this record.
    ******************************************************************************/
   public WmsKitBom withComponentQuantity(Integer componentQuantity)
   {
      this.componentQuantity = componentQuantity;
      return (this);
   }

   /*******************************************************************************
    ** Return the component uom ID.
    ******************************************************************************/
   public Integer getComponentUomId()
   {
      return (this.componentUomId);
   }

   /*******************************************************************************
    ** Set the component uom ID.
    ******************************************************************************/
   public void setComponentUomId(Integer componentUomId)
   {
      this.componentUomId = componentUomId;
   }

   /*******************************************************************************
    ** Set the component uom ID and return this record.
    ******************************************************************************/
   public WmsKitBom withComponentUomId(Integer componentUomId)
   {
      this.componentUomId = componentUomId;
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
   public WmsKitBom withClientId(Integer clientId)
   {
      this.clientId = clientId;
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
   public WmsKitBom withCreateDate(Instant createDate)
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
   public WmsKitBom withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
