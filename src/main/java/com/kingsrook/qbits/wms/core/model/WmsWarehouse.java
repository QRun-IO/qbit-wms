/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.core.model;


import java.time.Instant;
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
 ** QRecord Entity for WmsWarehouse table.
 *******************************************************************************/
@QMetaDataProducingEntity(
   producePossibleValueSource = true,
   produceTableMetaData = true,
   tableMetaDataCustomizer = WmsWarehouse.TableMetaDataCustomizer.class,
   childTables = {
      @ChildTable(
         childTableEntityClass = WmsZone.class,
         joinFieldName = "warehouseId",
         childJoin = @ChildJoin(enabled = true),
         childRecordListWidget = @ChildRecordListWidget(label = "Zones", enabled = true, maxRows = 50))
   }
)
public class WmsWarehouse extends QRecordEntity
{
   public static final String TABLE_NAME = "wmsWarehouse";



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
         String zoneChildJoinName = com.kingsrook.qqq.backend.core.model.metadata.joins.QJoinMetaData.makeInferredJoinName(WmsWarehouse.TABLE_NAME, WmsZone.TABLE_NAME);

         table
            .withIcon(new QIcon().withName("warehouse"))
            .withRecordLabelFormat("%s")
            .withRecordLabelFields("name")
            .withSection(SectionFactory.defaultT1("id", "name", "code", "isActive"))
            .withSection(new QFieldSection("address", "Address", new QIcon("location_on"), Tier.T2,
               java.util.List.of("addressLine1", "addressLine2", "city", "stateProvince", "postalCode", "country", "timezone")))
            .withSection(SectionFactory.customT2("zones", new QIcon("grid_view")).withWidgetName(zoneChildJoinName))
            .withSection(SectionFactory.defaultT3("createDate", "modifyDate"));

         return (table);
      }
   }



   @QField(isEditable = false, isPrimaryKey = true)
   private Integer id;

   @QField(isRequired = true, maxLength = 100)
   private String name;

   @QField(isRequired = true, maxLength = 20)
   private String code;

   @QField(maxLength = 200)
   private String addressLine1;

   @QField(maxLength = 200)
   private String addressLine2;

   @QField(maxLength = 100)
   private String city;

   @QField(maxLength = 100)
   private String stateProvince;

   @QField(maxLength = 20)
   private String postalCode;

   @QField(maxLength = 100)
   private String country;

   @QField(maxLength = 50)
   private String timezone;

   @QField()
   private Boolean isActive;

   @QField(isEditable = false)
   private Instant createDate;

   @QField(isEditable = false)
   private Instant modifyDate;



   /*******************************************************************************
    ** Default constructor
    *******************************************************************************/
   public WmsWarehouse()
   {
   }



   /*******************************************************************************
    ** Constructor that takes a QRecord
    *******************************************************************************/
   public WmsWarehouse(QRecord record)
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
   public WmsWarehouse withId(Integer id)
   {
      this.id = id;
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
   public WmsWarehouse withName(String name)
   {
      this.name = name;
      return (this);
   }

   /*******************************************************************************
    ** Return the code.
    ******************************************************************************/
   public String getCode()
   {
      return (this.code);
   }

   /*******************************************************************************
    ** Set the code.
    ******************************************************************************/
   public void setCode(String code)
   {
      this.code = code;
   }

   /*******************************************************************************
    ** Set the code and return this record.
    ******************************************************************************/
   public WmsWarehouse withCode(String code)
   {
      this.code = code;
      return (this);
   }

   /*******************************************************************************
    ** Return the address line1.
    ******************************************************************************/
   public String getAddressLine1()
   {
      return (this.addressLine1);
   }

   /*******************************************************************************
    ** Set the address line1.
    ******************************************************************************/
   public void setAddressLine1(String addressLine1)
   {
      this.addressLine1 = addressLine1;
   }

   /*******************************************************************************
    ** Set the address line1 and return this record.
    ******************************************************************************/
   public WmsWarehouse withAddressLine1(String addressLine1)
   {
      this.addressLine1 = addressLine1;
      return (this);
   }

   /*******************************************************************************
    ** Return the address line2.
    ******************************************************************************/
   public String getAddressLine2()
   {
      return (this.addressLine2);
   }

   /*******************************************************************************
    ** Set the address line2.
    ******************************************************************************/
   public void setAddressLine2(String addressLine2)
   {
      this.addressLine2 = addressLine2;
   }

   /*******************************************************************************
    ** Set the address line2 and return this record.
    ******************************************************************************/
   public WmsWarehouse withAddressLine2(String addressLine2)
   {
      this.addressLine2 = addressLine2;
      return (this);
   }

   /*******************************************************************************
    ** Return the city.
    ******************************************************************************/
   public String getCity()
   {
      return (this.city);
   }

   /*******************************************************************************
    ** Set the city.
    ******************************************************************************/
   public void setCity(String city)
   {
      this.city = city;
   }

   /*******************************************************************************
    ** Set the city and return this record.
    ******************************************************************************/
   public WmsWarehouse withCity(String city)
   {
      this.city = city;
      return (this);
   }

   /*******************************************************************************
    ** Return the state province.
    ******************************************************************************/
   public String getStateProvince()
   {
      return (this.stateProvince);
   }

   /*******************************************************************************
    ** Set the state province.
    ******************************************************************************/
   public void setStateProvince(String stateProvince)
   {
      this.stateProvince = stateProvince;
   }

   /*******************************************************************************
    ** Set the state province and return this record.
    ******************************************************************************/
   public WmsWarehouse withStateProvince(String stateProvince)
   {
      this.stateProvince = stateProvince;
      return (this);
   }

   /*******************************************************************************
    ** Return the postal code.
    ******************************************************************************/
   public String getPostalCode()
   {
      return (this.postalCode);
   }

   /*******************************************************************************
    ** Set the postal code.
    ******************************************************************************/
   public void setPostalCode(String postalCode)
   {
      this.postalCode = postalCode;
   }

   /*******************************************************************************
    ** Set the postal code and return this record.
    ******************************************************************************/
   public WmsWarehouse withPostalCode(String postalCode)
   {
      this.postalCode = postalCode;
      return (this);
   }

   /*******************************************************************************
    ** Return the country.
    ******************************************************************************/
   public String getCountry()
   {
      return (this.country);
   }

   /*******************************************************************************
    ** Set the country.
    ******************************************************************************/
   public void setCountry(String country)
   {
      this.country = country;
   }

   /*******************************************************************************
    ** Set the country and return this record.
    ******************************************************************************/
   public WmsWarehouse withCountry(String country)
   {
      this.country = country;
      return (this);
   }

   /*******************************************************************************
    ** Return the timezone.
    ******************************************************************************/
   public String getTimezone()
   {
      return (this.timezone);
   }

   /*******************************************************************************
    ** Set the timezone.
    ******************************************************************************/
   public void setTimezone(String timezone)
   {
      this.timezone = timezone;
   }

   /*******************************************************************************
    ** Set the timezone and return this record.
    ******************************************************************************/
   public WmsWarehouse withTimezone(String timezone)
   {
      this.timezone = timezone;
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
   public WmsWarehouse withIsActive(Boolean isActive)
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
   public WmsWarehouse withCreateDate(Instant createDate)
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
   public WmsWarehouse withModifyDate(Instant modifyDate)
   {
      this.modifyDate = modifyDate;
      return (this);
   }
}
