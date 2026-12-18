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
 ** Unit tests for WmsAllocationRule entity.
 *******************************************************************************/
class WmsAllocationRuleTest extends BaseTest
{

   /*******************************************************************************
    ** Verify table name constant is correct.
    ******************************************************************************/
   @Test
   void testTableName_constant_isCorrect()
   {
      assertThat(WmsAllocationRule.TABLE_NAME).isEqualTo("wmsAllocationRule");
   }



   /*******************************************************************************
    ** Verify fluent setters chaining returns same instance.
    ******************************************************************************/
   @Test
   void testFluentSetters_chaining_returnsSameInstance()
   {
      WmsAllocationRule entity = new WmsAllocationRule();
      WmsAllocationRule result = entity
         .withId(1)
         .withWarehouseId(10)
         .withStrategyId(1)
         .withPriority(5)
         .withIsActive(true);

      assertThat(result).isSameAs(entity);
   }



   /*******************************************************************************
    ** Verify QRecord round trip all fields values preserved.
    ******************************************************************************/
   @Test
   void testQRecordRoundTrip_allFields_valuesPreserved()
   {
      WmsAllocationRule original = new WmsAllocationRule()
         .withId(42)
         .withWarehouseId(10)
         .withStrategyId(1)
         .withPriority(3)
         .withIsActive(true);

      QRecord record = original.toQRecord();
      WmsAllocationRule restored = new WmsAllocationRule(record);

      assertThat(restored.getId()).isEqualTo(42);
      assertThat(restored.getWarehouseId()).isEqualTo(10);
      assertThat(restored.getStrategyId()).isEqualTo(1);
      assertThat(restored.getPriority()).isEqualTo(3);
      assertThat(restored.getIsActive()).isTrue();
   }



   /*******************************************************************************
    ** Verify insert via helper default allocation rule returns non null ID.
    ******************************************************************************/
   @Test
   void testInsertViaHelper_defaultAllocationRule_returnsNonNullId() throws Exception
   {
      Integer warehouseId = insertWarehouse();
      Integer ruleId = insertAllocationRule(warehouseId);
      assertThat(ruleId).isNotNull().isPositive();
   }



   /*******************************************************************************
    ** Verify table meta data customizer customize meta data has sections.
    ******************************************************************************/
   @Test
   void testTableMetaDataCustomizer_customizeMetaData_hasSections() throws Exception
   {
      var table = QContext.getQInstance().getTable(WmsAllocationRule.TABLE_NAME);
      assertThat(table).isNotNull();
      assertThat(table.getSections()).isNotEmpty();
   }
}
