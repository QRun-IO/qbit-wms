/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.fulfillment.model;


import java.math.BigDecimal;
import com.kingsrook.qbits.wms.BaseTest;
import com.kingsrook.qqq.backend.core.context.QContext;
import com.kingsrook.qqq.backend.core.model.data.QRecord;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;


/*******************************************************************************
 ** Unit tests for WmsCartonType entity.
 *******************************************************************************/
class WmsCartonTypeTest extends BaseTest
{

   /*******************************************************************************
    ** Verify table name constant is correct.
    ******************************************************************************/
   @Test
   void testTableName_constant_isCorrect()
   {
      assertThat(WmsCartonType.TABLE_NAME).isEqualTo("wmsCartonType");
   }



   /*******************************************************************************
    ** Verify fluent setters chaining returns same instance.
    ******************************************************************************/
   @Test
   void testFluentSetters_chaining_returnsSameInstance()
   {
      WmsCartonType entity = new WmsCartonType();
      WmsCartonType result = entity
         .withId(1)
         .withName("Large Box")
         .withLengthIn(new BigDecimal("24"))
         .withWidthIn(new BigDecimal("18"))
         .withHeightIn(new BigDecimal("12"))
         .withMaxWeightLbs(new BigDecimal("50"))
         .withIsActive(true);

      assertThat(result).isSameAs(entity);
   }



   /*******************************************************************************
    ** Verify QRecord round trip all fields values preserved.
    ******************************************************************************/
   @Test
   void testQRecordRoundTrip_allFields_valuesPreserved()
   {
      WmsCartonType original = new WmsCartonType()
         .withId(42)
         .withName("Medium Box")
         .withIsActive(true);

      QRecord record = original.toQRecord();
      WmsCartonType restored = new WmsCartonType(record);

      assertThat(restored.getId()).isEqualTo(42);
      assertThat(restored.getName()).isEqualTo("Medium Box");
      assertThat(restored.getIsActive()).isTrue();
   }



   /*******************************************************************************
    ** Verify insert via helper default carton type returns non null ID.
    ******************************************************************************/
   @Test
   void testInsertViaHelper_defaultCartonType_returnsNonNullId() throws Exception
   {
      Integer cartonTypeId = insertCartonType();
      assertThat(cartonTypeId).isNotNull().isPositive();
   }



   /*******************************************************************************
    ** Verify table meta data customizer customize meta data has sections.
    ******************************************************************************/
   @Test
   void testTableMetaDataCustomizer_customizeMetaData_hasSections() throws Exception
   {
      var table = QContext.getQInstance().getTable(WmsCartonType.TABLE_NAME);
      assertThat(table).isNotNull();
      assertThat(table.getSections()).isNotEmpty();
   }
}
