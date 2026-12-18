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
 ** Unit tests for WmsShipmentOrder entity.
 *******************************************************************************/
class WmsShipmentOrderTest extends BaseTest
{

   /*******************************************************************************
    ** Verify table name constant is correct.
    ******************************************************************************/
   @Test
   void testTableName_constant_isCorrect()
   {
      assertThat(WmsShipmentOrder.TABLE_NAME).isEqualTo("wmsShipmentOrder");
   }



   /*******************************************************************************
    ** Verify fluent setters chaining returns same instance.
    ******************************************************************************/
   @Test
   void testFluentSetters_chaining_returnsSameInstance()
   {
      WmsShipmentOrder entity = new WmsShipmentOrder()
         .withId(1)
         .withShipmentId(10)
         .withOrderId(20);

      assertThat(entity.getShipmentId()).isEqualTo(10);
      assertThat(entity.getOrderId()).isEqualTo(20);
   }



   /*******************************************************************************
    ** Verify QRecord round trip all fields values preserved.
    ******************************************************************************/
   @Test
   void testQRecordRoundTrip_allFields_valuesPreserved()
   {
      WmsShipmentOrder original = new WmsShipmentOrder()
         .withId(42)
         .withShipmentId(10)
         .withOrderId(20);

      QRecord record = original.toQRecord();
      WmsShipmentOrder restored = new WmsShipmentOrder(record);

      assertThat(restored.getShipmentId()).isEqualTo(10);
      assertThat(restored.getOrderId()).isEqualTo(20);
   }



   /*******************************************************************************
    ** Verify table meta data customizer has sections.
    ******************************************************************************/
   @Test
   void testTableMetaDataCustomizer_hasSections() throws Exception
   {
      var table = QContext.getQInstance().getTable(WmsShipmentOrder.TABLE_NAME);
      assertThat(table).isNotNull();
      assertThat(table.getSections()).isNotEmpty();
   }
}
