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
 ** Unit tests for WmsReturnReceiptLine entity.
 *******************************************************************************/
class WmsReturnReceiptLineTest extends BaseTest
{

   /*******************************************************************************
    ** Verify table name constant is correct.
    ******************************************************************************/
   @Test
   void testTableName_constant_isCorrect()
   {
      assertThat(WmsReturnReceiptLine.TABLE_NAME).isEqualTo("wmsReturnReceiptLine");
   }



   /*******************************************************************************
    ** Verify fluent setters chaining returns same instance.
    ******************************************************************************/
   @Test
   void testFluentSetters_chaining_returnsSameInstance()
   {
      WmsReturnReceiptLine entity = new WmsReturnReceiptLine()
         .withId(1)
         .withReturnReceiptId(10)
         .withItemId(20)
         .withQuantityReceived(5)
         .withLotNumber("LOT-A")
         .withSerialNumber("SN-001");

      assertThat(entity.getQuantityReceived()).isEqualTo(5);
      assertThat(entity.getLotNumber()).isEqualTo("LOT-A");
   }



   /*******************************************************************************
    ** Verify QRecord round trip all fields values preserved.
    ******************************************************************************/
   @Test
   void testQRecordRoundTrip_allFields_valuesPreserved()
   {
      WmsReturnReceiptLine original = new WmsReturnReceiptLine()
         .withId(42)
         .withReturnReceiptId(10)
         .withItemId(20)
         .withQuantityReceived(3)
         .withInspectionNotes("Minor scratches")
         .withInspectedBy("Bob");

      QRecord record = original.toQRecord();
      WmsReturnReceiptLine restored = new WmsReturnReceiptLine(record);

      assertThat(restored.getQuantityReceived()).isEqualTo(3);
      assertThat(restored.getInspectionNotes()).isEqualTo("Minor scratches");
   }



   /*******************************************************************************
    ** Verify table meta data customizer has sections.
    ******************************************************************************/
   @Test
   void testTableMetaDataCustomizer_hasSections() throws Exception
   {
      var table = QContext.getQInstance().getTable(WmsReturnReceiptLine.TABLE_NAME);
      assertThat(table).isNotNull();
      assertThat(table.getSections()).isNotEmpty();
   }
}
