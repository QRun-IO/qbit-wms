/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.core.model;


import java.math.BigDecimal;
import java.time.Instant;
import com.kingsrook.qbits.wms.core.enums.StorageRequirements;
import com.kingsrook.qbits.wms.core.enums.VelocityClass;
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
 ** QRecord Entity for WmsItem table.
 *******************************************************************************/
@QMetaDataProducingEntity(
   producePossibleValueSource = true,
   produceTableMetaData = true,
   tableMetaDataCustomizer = WmsItem.TableMetaDataCustomizer.class
)
public class WmsItem extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsItem";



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
            .withIcon(new QIcon().withName("inventory_2"))
            .withRecordLabelFormat("%s - %s")
            .withRecordLabelFields("sku", "name")
            .withSection(SectionFactory.defaultT1("id", "clientId", "sku", "name", "description", "barcodeUpc", "barcodeSecondary", "itemCategoryId", "isActive"))
            .withSection(new QFieldSection("dimensions", "Dimensions", new QIcon("straighten"), Tier.T2,
               java.util.List.of("weightLbs", "lengthIn", "widthIn", "heightIn")))
            .withSection(new QFieldSection("packaging", "Packaging", new QIcon("all_inbox"), Tier.T2,
               java.util.List.of("baseUom", "unitsPerCase", "casesPerPallet")))
            .withSection(new QFieldSection("tracking", "Tracking", new QIcon("track_changes"), Tier.T2,
               java.util.List.of("isLotTracked", "isSerialTracked", "isExpirationTracked", "shelfLifeDays", "minRemainingShelfLifeDays")))
            .withSection(new QFieldSection("slotting", "Slotting", new QIcon("speed"), Tier.T2,
               java.util.List.of("velocityClassId", "storageRequirementsId", "reorderPoint", "reorderQuantity")))
            .withSection(new QFieldSection("media", "Media", new QIcon("image"), Tier.T2,
               java.util.List.of("imageUrl")))
            .withSection(SectionFactory.defaultT3("createDate", "modifyDate"));

         return (table);
      }
   }



   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(possibleValueSourceName = WmsClient.TABLE_NAME)
   private Integer clientId;

   @QField(isRequired = true, maxLength = 50)
   private String sku;

   @QField(isRequired = true, maxLength = 200)
   private String name;

   @QField(maxLength = 1000)
   private String description;

   @QField(maxLength = 50)
   private String barcodeUpc;

   @QField(maxLength = 50)
   private String barcodeSecondary;

   @QField(possibleValueSourceName = WmsItemCategory.TABLE_NAME)
   private Integer itemCategoryId;

   @QField()
   private BigDecimal weightLbs;

   @QField()
   private BigDecimal lengthIn;

   @QField()
   private BigDecimal widthIn;

   @QField()
   private BigDecimal heightIn;

   @QField(maxLength = 20)
   private String baseUom;

   @QField()
   private Integer unitsPerCase;

   @QField()
   private Integer casesPerPallet;

   @QField()
   private Boolean isLotTracked;

   @QField()
   private Boolean isSerialTracked;

   @QField()
   private Boolean isExpirationTracked;

   @QField()
   private Integer shelfLifeDays;

   @QField()
   private Integer minRemainingShelfLifeDays;

   @QField(possibleValueSourceName = VelocityClass.NAME, label = "Velocity Class")
   private Integer velocityClassId;

   @QField(possibleValueSourceName = StorageRequirements.NAME, label = "Storage Requirements")
   private Integer storageRequirementsId;

   @QField()
   private Integer reorderPoint;

   @QField()
   private Integer reorderQuantity;

   @QField()
   private Boolean isActive;

   @QField(maxLength = 500)
   private String imageUrl;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsItem()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsItem(QRecord record)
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
   public WmsItem withId(Integer id)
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
   public WmsItem withClientId(Integer clientId)
   {
      this.clientId = clientId;
      return (this);
   }

   /*******************************************************************************
    ** Return the sku.
    ******************************************************************************/
   public String getSku()
   {
      return (this.sku);
   }

   /*******************************************************************************
    ** Set the sku.
    ******************************************************************************/
   public void setSku(String sku)
   {
      this.sku = sku;
   }

   /*******************************************************************************
    ** Set the sku and return this record.
    ******************************************************************************/
   public WmsItem withSku(String sku)
   {
      this.sku = sku;
      return (this);
   }

   /*******************************************************************************
    ** Return the name.
    ******************************************************************************/
   public String getName()
   {
      return (this.name);
   }

   /*******************************************************************************
    ** Set the name.
    ******************************************************************************/
   public void setName(String name)
   {
      this.name = name;
   }

   /*******************************************************************************
    ** Set the name and return this record.
    ******************************************************************************/
   public WmsItem withName(String name)
   {
      this.name = name;
      return (this);
   }

   /*******************************************************************************
    ** Return the description.
    ******************************************************************************/
   public String getDescription()
   {
      return (this.description);
   }

   /*******************************************************************************
    ** Set the description.
    ******************************************************************************/
   public void setDescription(String description)
   {
      this.description = description;
   }

   /*******************************************************************************
    ** Set the description and return this record.
    ******************************************************************************/
   public WmsItem withDescription(String description)
   {
      this.description = description;
      return (this);
   }

   /*******************************************************************************
    ** Return the barcode upc.
    ******************************************************************************/
   public String getBarcodeUpc()
   {
      return (this.barcodeUpc);
   }

   /*******************************************************************************
    ** Set the barcode upc.
    ******************************************************************************/
   public void setBarcodeUpc(String barcodeUpc)
   {
      this.barcodeUpc = barcodeUpc;
   }

   /*******************************************************************************
    ** Set the barcode upc and return this record.
    ******************************************************************************/
   public WmsItem withBarcodeUpc(String barcodeUpc)
   {
      this.barcodeUpc = barcodeUpc;
      return (this);
   }

   /*******************************************************************************
    ** Return the barcode secondary.
    ******************************************************************************/
   public String getBarcodeSecondary()
   {
      return (this.barcodeSecondary);
   }

   /*******************************************************************************
    ** Set the barcode secondary.
    ******************************************************************************/
   public void setBarcodeSecondary(String barcodeSecondary)
   {
      this.barcodeSecondary = barcodeSecondary;
   }

   /*******************************************************************************
    ** Set the barcode secondary and return this record.
    ******************************************************************************/
   public WmsItem withBarcodeSecondary(String barcodeSecondary)
   {
      this.barcodeSecondary = barcodeSecondary;
      return (this);
   }

   /*******************************************************************************
    ** Return the item category ID.
    ******************************************************************************/
   public Integer getItemCategoryId()
   {
      return (this.itemCategoryId);
   }

   /*******************************************************************************
    ** Set the item category ID.
    ******************************************************************************/
   public void setItemCategoryId(Integer itemCategoryId)
   {
      this.itemCategoryId = itemCategoryId;
   }

   /*******************************************************************************
    ** Set the item category ID and return this record.
    ******************************************************************************/
   public WmsItem withItemCategoryId(Integer itemCategoryId)
   {
      this.itemCategoryId = itemCategoryId;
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
   public WmsItem withWeightLbs(BigDecimal weightLbs)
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
   public WmsItem withLengthIn(BigDecimal lengthIn)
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
   public WmsItem withWidthIn(BigDecimal widthIn)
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
   public WmsItem withHeightIn(BigDecimal heightIn)
   {
      this.heightIn = heightIn;
      return (this);
   }

   /*******************************************************************************
    ** Return the base uom.
    ******************************************************************************/
   public String getBaseUom()
   {
      return (this.baseUom);
   }

   /*******************************************************************************
    ** Set the base uom.
    ******************************************************************************/
   public void setBaseUom(String baseUom)
   {
      this.baseUom = baseUom;
   }

   /*******************************************************************************
    ** Set the base uom and return this record.
    ******************************************************************************/
   public WmsItem withBaseUom(String baseUom)
   {
      this.baseUom = baseUom;
      return (this);
   }

   /*******************************************************************************
    ** Return the units per case.
    ******************************************************************************/
   public Integer getUnitsPerCase()
   {
      return (this.unitsPerCase);
   }

   /*******************************************************************************
    ** Set the units per case.
    ******************************************************************************/
   public void setUnitsPerCase(Integer unitsPerCase)
   {
      this.unitsPerCase = unitsPerCase;
   }

   /*******************************************************************************
    ** Set the units per case and return this record.
    ******************************************************************************/
   public WmsItem withUnitsPerCase(Integer unitsPerCase)
   {
      this.unitsPerCase = unitsPerCase;
      return (this);
   }

   /*******************************************************************************
    ** Return the cases per pallet.
    ******************************************************************************/
   public Integer getCasesPerPallet()
   {
      return (this.casesPerPallet);
   }

   /*******************************************************************************
    ** Set the cases per pallet.
    ******************************************************************************/
   public void setCasesPerPallet(Integer casesPerPallet)
   {
      this.casesPerPallet = casesPerPallet;
   }

   /*******************************************************************************
    ** Set the cases per pallet and return this record.
    ******************************************************************************/
   public WmsItem withCasesPerPallet(Integer casesPerPallet)
   {
      this.casesPerPallet = casesPerPallet;
      return (this);
   }

   /*******************************************************************************
    ** Return the is lot tracked.
    ******************************************************************************/
   public Boolean getIsLotTracked()
   {
      return (this.isLotTracked);
   }

   /*******************************************************************************
    ** Set the is lot tracked.
    ******************************************************************************/
   public void setIsLotTracked(Boolean isLotTracked)
   {
      this.isLotTracked = isLotTracked;
   }

   /*******************************************************************************
    ** Set the is lot tracked and return this record.
    ******************************************************************************/
   public WmsItem withIsLotTracked(Boolean isLotTracked)
   {
      this.isLotTracked = isLotTracked;
      return (this);
   }

   /*******************************************************************************
    ** Return the is serial tracked.
    ******************************************************************************/
   public Boolean getIsSerialTracked()
   {
      return (this.isSerialTracked);
   }

   /*******************************************************************************
    ** Set the is serial tracked.
    ******************************************************************************/
   public void setIsSerialTracked(Boolean isSerialTracked)
   {
      this.isSerialTracked = isSerialTracked;
   }

   /*******************************************************************************
    ** Set the is serial tracked and return this record.
    ******************************************************************************/
   public WmsItem withIsSerialTracked(Boolean isSerialTracked)
   {
      this.isSerialTracked = isSerialTracked;
      return (this);
   }

   /*******************************************************************************
    ** Return the is expiration tracked.
    ******************************************************************************/
   public Boolean getIsExpirationTracked()
   {
      return (this.isExpirationTracked);
   }

   /*******************************************************************************
    ** Set the is expiration tracked.
    ******************************************************************************/
   public void setIsExpirationTracked(Boolean isExpirationTracked)
   {
      this.isExpirationTracked = isExpirationTracked;
   }

   /*******************************************************************************
    ** Set the is expiration tracked and return this record.
    ******************************************************************************/
   public WmsItem withIsExpirationTracked(Boolean isExpirationTracked)
   {
      this.isExpirationTracked = isExpirationTracked;
      return (this);
   }

   /*******************************************************************************
    ** Return the shelf life days.
    ******************************************************************************/
   public Integer getShelfLifeDays()
   {
      return (this.shelfLifeDays);
   }

   /*******************************************************************************
    ** Set the shelf life days.
    ******************************************************************************/
   public void setShelfLifeDays(Integer shelfLifeDays)
   {
      this.shelfLifeDays = shelfLifeDays;
   }

   /*******************************************************************************
    ** Set the shelf life days and return this record.
    ******************************************************************************/
   public WmsItem withShelfLifeDays(Integer shelfLifeDays)
   {
      this.shelfLifeDays = shelfLifeDays;
      return (this);
   }

   /*******************************************************************************
    ** Return the min remaining shelf life days.
    ******************************************************************************/
   public Integer getMinRemainingShelfLifeDays()
   {
      return (this.minRemainingShelfLifeDays);
   }

   /*******************************************************************************
    ** Set the min remaining shelf life days.
    ******************************************************************************/
   public void setMinRemainingShelfLifeDays(Integer minRemainingShelfLifeDays)
   {
      this.minRemainingShelfLifeDays = minRemainingShelfLifeDays;
   }

   /*******************************************************************************
    ** Set the min remaining shelf life days and return this record.
    ******************************************************************************/
   public WmsItem withMinRemainingShelfLifeDays(Integer minRemainingShelfLifeDays)
   {
      this.minRemainingShelfLifeDays = minRemainingShelfLifeDays;
      return (this);
   }

   /*******************************************************************************
    ** Return the velocity class ID.
    ******************************************************************************/
   public Integer getVelocityClassId()
   {
      return (this.velocityClassId);
   }

   /*******************************************************************************
    ** Set the velocity class ID.
    ******************************************************************************/
   public void setVelocityClassId(Integer velocityClassId)
   {
      this.velocityClassId = velocityClassId;
   }

   /*******************************************************************************
    ** Set the velocity class ID and return this record.
    ******************************************************************************/
   public WmsItem withVelocityClassId(Integer velocityClassId)
   {
      this.velocityClassId = velocityClassId;
      return (this);
   }

   /*******************************************************************************
    ** Return the storage requirements ID.
    ******************************************************************************/
   public Integer getStorageRequirementsId()
   {
      return (this.storageRequirementsId);
   }

   /*******************************************************************************
    ** Set the storage requirements ID.
    ******************************************************************************/
   public void setStorageRequirementsId(Integer storageRequirementsId)
   {
      this.storageRequirementsId = storageRequirementsId;
   }

   /*******************************************************************************
    ** Set the storage requirements ID and return this record.
    ******************************************************************************/
   public WmsItem withStorageRequirementsId(Integer storageRequirementsId)
   {
      this.storageRequirementsId = storageRequirementsId;
      return (this);
   }

   /*******************************************************************************
    ** Return the reorder point.
    ******************************************************************************/
   public Integer getReorderPoint()
   {
      return (this.reorderPoint);
   }

   /*******************************************************************************
    ** Set the reorder point.
    ******************************************************************************/
   public void setReorderPoint(Integer reorderPoint)
   {
      this.reorderPoint = reorderPoint;
   }

   /*******************************************************************************
    ** Set the reorder point and return this record.
    ******************************************************************************/
   public WmsItem withReorderPoint(Integer reorderPoint)
   {
      this.reorderPoint = reorderPoint;
      return (this);
   }

   /*******************************************************************************
    ** Return the reorder quantity.
    ******************************************************************************/
   public Integer getReorderQuantity()
   {
      return (this.reorderQuantity);
   }

   /*******************************************************************************
    ** Set the reorder quantity.
    ******************************************************************************/
   public void setReorderQuantity(Integer reorderQuantity)
   {
      this.reorderQuantity = reorderQuantity;
   }

   /*******************************************************************************
    ** Set the reorder quantity and return this record.
    ******************************************************************************/
   public WmsItem withReorderQuantity(Integer reorderQuantity)
   {
      this.reorderQuantity = reorderQuantity;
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
   public WmsItem withIsActive(Boolean isActive)
   {
      this.isActive = isActive;
      return (this);
   }

   /*******************************************************************************
    ** Return the image url.
    ******************************************************************************/
   public String getImageUrl()
   {
      return (this.imageUrl);
   }

   /*******************************************************************************
    ** Set the image url.
    ******************************************************************************/
   public void setImageUrl(String imageUrl)
   {
      this.imageUrl = imageUrl;
   }

   /*******************************************************************************
    ** Set the image url and return this record.
    ******************************************************************************/
   public WmsItem withImageUrl(String imageUrl)
   {
      this.imageUrl = imageUrl;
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
   public WmsItem withCreateDate(Instant createDate)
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
   public WmsItem withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
