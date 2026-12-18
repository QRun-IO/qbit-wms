/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.returns.model;


import com.kingsrook.qbits.wms.BaseTest;
import com.kingsrook.qqq.backend.core.context.QContext;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;


/*******************************************************************************
 ** Unit tests for WmsReturnAuthorizationLine entity.
 *******************************************************************************/
class WmsReturnAuthorizationLineTest extends BaseTest
{

   /*******************************************************************************
    ** Verify table name constant is correct.
    ******************************************************************************/
   @Test
   void testTableName_constant_isCorrect()
   {
      assertThat(WmsReturnAuthorizationLine.TABLE_NAME).isEqualTo("wmsReturnAuthorizationLine");
   }



   /*******************************************************************************
    ** Verify fluent setters chaining returns same instance.
    ******************************************************************************/
   @Test
   void testFluentSetters_chaining_returnsSameInstance()
   {
      WmsReturnAuthorizationLine entity = new WmsReturnAuthorizationLine()
         .withId(1)
         .withReturnAuthorizationId(10)
         .withItemId(20)
         .withQuantityAuthorized(5)
         .withQuantityReceived(0);

      assertThat(entity.getQuantityAuthorized()).isEqualTo(5);
      assertThat(entity.getQuantityReceived()).isEqualTo(0);
   }



   /*******************************************************************************
    ** Verify QRecord round trip all fields values preserved.
    ******************************************************************************/
   @Test
   void testQRecordRoundTrip_allFields_valuesPreserved()
   {
      WmsReturnAuthorizationLine original = new WmsReturnAuthorizationLine()
         .withId(42)
         .withReturnAuthorizationId(10)
         .withItemId(20)
         .withQuantityAuthorized(10)
         .withQuantityReceived(3);

      QRecord record = original.toQRecord();
      WmsReturnAuthorizationLine restored = new WmsReturnAuthorizationLine(record);

      assertThat(restored.getQuantityAuthorized()).isEqualTo(10);
      assertThat(restored.getQuantityReceived()).isEqualTo(3);
   }



   /*******************************************************************************
    ** Verify insert via helper returns non null ID.
    ******************************************************************************/
   @Test
   void testInsertViaHelper_returnsNonNullId() throws Exception
   {
      Integer warehouseId = insertWarehouse();
      Integer raId = insertReturnAuthorization(warehouseId);
      Integer itemId = insertItem();
      Integer lineId = insertReturnAuthorizationLine(raId, itemId);
      assertThat(lineId).isNotNull().isPositive();
   }



   /*******************************************************************************
    ** Verify table meta data customizer has sections.
    ******************************************************************************/
   @Test
   void testTableMetaDataCustomizer_hasSections() throws Exception
   {
      var table = QContext.getQInstance().getTable(WmsReturnAuthorizationLine.TABLE_NAME);
      assertThat(table).isNotNull();
      assertThat(table.getSections()).isNotEmpty();
   }
}
