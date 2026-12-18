/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.fulfillment.processes;


import com.kingsrook.qbits.wms.BaseTest;
import com.kingsrook.qqq.backend.core.context.QContext;
import com.kingsrook.qqq.backend.core.model.metadata.processes.QProcessMetaData;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;


/*******************************************************************************
 ** Tests that all Phase 3 process MetaData producers register processes
 ** correctly in the QInstance.
 *******************************************************************************/
class FulfillmentProcessMetaDataProducerTest extends BaseTest
{

   /*******************************************************************************
    ** Verify allocate orders process registered.
    ******************************************************************************/
   @Test
   void testAllocateOrders_processRegistered()
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(AllocateOrdersProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getLabel()).isEqualTo("Allocate Orders");
      assertThat(process.getStepList()).isNotEmpty();
   }



   /*******************************************************************************
    ** Verify create wave process registered.
    ******************************************************************************/
   @Test
   void testCreateWave_processRegistered()
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(CreateWaveProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getLabel()).isEqualTo("Create Wave");
   }



   /*******************************************************************************
    ** Verify release wave process registered.
    ******************************************************************************/
   @Test
   void testReleaseWave_processRegistered()
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(ReleaseWaveProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getLabel()).isEqualTo("Release Wave");
   }



   /*******************************************************************************
    ** Verify pack order process registered.
    ******************************************************************************/
   @Test
   void testPackOrder_processRegistered()
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(PackOrderProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getLabel()).isEqualTo("Pack Order");
   }



   /*******************************************************************************
    ** Verify short pick resolution process registered.
    ******************************************************************************/
   @Test
   void testShortPickResolution_processRegistered()
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(ShortPickResolutionProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getLabel()).isEqualTo("Short Pick Resolution");
   }



   /*******************************************************************************
    ** Verify cancel wave process registered.
    ******************************************************************************/
   @Test
   void testCancelWave_processRegistered()
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(CancelWaveProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getLabel()).isEqualTo("Cancel Wave");
   }



   /*******************************************************************************
    ** Verify hold order process registered.
    ******************************************************************************/
   @Test
   void testHoldOrder_processRegistered()
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(HoldOrderProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getLabel()).isEqualTo("Hold Order");
   }



   /*******************************************************************************
    ** Verify release order process registered.
    ******************************************************************************/
   @Test
   void testReleaseOrder_processRegistered()
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(ReleaseOrderProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getLabel()).isEqualTo("Release Order");
   }



   /*******************************************************************************
    ** Verify void carton process registered.
    ******************************************************************************/
   @Test
   void testVoidCarton_processRegistered()
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(VoidCartonProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getLabel()).isEqualTo("Void Carton");
   }
}
