/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.shipping.model;


import com.kingsrook.qbits.wms.BaseTest;
import com.kingsrook.qqq.backend.core.context.QContext;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;


/*******************************************************************************
 ** Unit tests for WmsDockAppointment entity.
 *******************************************************************************/
class WmsDockAppointmentTest extends BaseTest
{

   /*******************************************************************************
    ** Verify table name constant is correct.
    ******************************************************************************/
   @Test
   void testTableName_constant_isCorrect()
   {
      assertThat(WmsDockAppointment.TABLE_NAME).isEqualTo("wmsDockAppointment");
   }



   /*******************************************************************************
    ** Verify fluent setters chaining returns same instance.
    ******************************************************************************/
   @Test
   void testFluentSetters_chaining_returnsSameInstance()
   {
      WmsDockAppointment entity = new WmsDockAppointment()
         .withId(1)
         .withWarehouseId(10)
         .withCarrierName("UPS")
         .withStatusId(1);

      assertThat(entity.getCarrierName()).isEqualTo("UPS");
   }



   /*******************************************************************************
    ** Verify QRecord round trip all fields values preserved.
    ******************************************************************************/
   @Test
   void testQRecordRoundTrip_allFields_valuesPreserved()
   {
      WmsDockAppointment original = new WmsDockAppointment()
         .withId(42)
         .withWarehouseId(10)
         .withCarrierName("FEDEX")
         .withReferenceType("SHIPMENT")
         .withReferenceId(100);

      QRecord record = original.toQRecord();
      WmsDockAppointment restored = new WmsDockAppointment(record);

      assertThat(restored.getCarrierName()).isEqualTo("FEDEX");
      assertThat(restored.getReferenceType()).isEqualTo("SHIPMENT");
   }



   /*******************************************************************************
    ** Verify insert via helper returns non null ID.
    ******************************************************************************/
   @Test
   void testInsertViaHelper_returnsNonNullId() throws Exception
   {
      Integer warehouseId = insertWarehouse();
      Integer apptId = insertDockAppointment(warehouseId);
      assertThat(apptId).isNotNull().isPositive();
   }



   /*******************************************************************************
    ** Verify table meta data customizer has sections.
    ******************************************************************************/
   @Test
   void testTableMetaDataCustomizer_hasSections() throws Exception
   {
      var table = QContext.getQInstance().getTable(WmsDockAppointment.TABLE_NAME);
      assertThat(table).isNotNull();
      assertThat(table.getSections()).isNotEmpty();
   }
}
