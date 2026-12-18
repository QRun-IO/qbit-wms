/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.fulfillment.model;


import com.kingsrook.qbits.wms.BaseTest;
import com.kingsrook.qqq.backend.core.context.QContext;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;


/*******************************************************************************
 ** Unit tests for WmsKitBom entity.
 *******************************************************************************/
class WmsKitBomTest extends BaseTest
{

   /*******************************************************************************
    ** Verify table name constant is correct.
    ******************************************************************************/
   @Test
   void testTableName_constant_isCorrect()
   {
      assertThat(WmsKitBom.TABLE_NAME).isEqualTo("wmsKitBom");
   }



   /*******************************************************************************
    ** Verify fluent setters chaining returns same instance.
    ******************************************************************************/
   @Test
   void testFluentSetters_chaining_returnsSameInstance()
   {
      WmsKitBom entity = new WmsKitBom();
      WmsKitBom result = entity
         .withId(1)
         .withKitItemId(10)
         .withComponentItemId(20)
         .withComponentQuantity(3);

      assertThat(result).isSameAs(entity);
   }



   /*******************************************************************************
    ** Verify QRecord round trip all fields values preserved.
    ******************************************************************************/
   @Test
   void testQRecordRoundTrip_allFields_valuesPreserved()
   {
      WmsKitBom original = new WmsKitBom()
         .withId(42)
         .withKitItemId(10)
         .withComponentItemId(20)
         .withComponentQuantity(5);

      QRecord record = original.toQRecord();
      WmsKitBom restored = new WmsKitBom(record);

      assertThat(restored.getId()).isEqualTo(42);
      assertThat(restored.getKitItemId()).isEqualTo(10);
      assertThat(restored.getComponentItemId()).isEqualTo(20);
      assertThat(restored.getComponentQuantity()).isEqualTo(5);
   }



   /*******************************************************************************
    ** Verify insert via helper default kit bom returns non null ID.
    ******************************************************************************/
   @Test
   void testInsertViaHelper_defaultKitBom_returnsNonNullId() throws Exception
   {
      Integer kitItemId = insertItem("KIT-001", "Test Kit");
      Integer componentItemId = insertItem("COMP-001", "Component");
      Integer bomId = insertKitBom(kitItemId, componentItemId);
      assertThat(bomId).isNotNull().isPositive();
   }



   /*******************************************************************************
    ** Verify table meta data customizer customize meta data has sections.
    ******************************************************************************/
   @Test
   void testTableMetaDataCustomizer_customizeMetaData_hasSections() throws Exception
   {
      var table = QContext.getQInstance().getTable(WmsKitBom.TABLE_NAME);
      assertThat(table).isNotNull();
      assertThat(table.getSections()).isNotEmpty();
   }
}
