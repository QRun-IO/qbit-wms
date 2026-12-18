/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.shipping.processes;


import com.kingsrook.qbits.wms.BaseTest;
import com.kingsrook.qqq.backend.core.context.QContext;
import com.kingsrook.qqq.backend.core.model.metadata.processes.QProcessMetaData;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;


/*******************************************************************************
 ** Tests for shipping process MetaData producers.
 *******************************************************************************/
class ShippingProcessMetaDataProducerTest extends BaseTest
{

   /*******************************************************************************
    ** Test GenerateShippingLabel process metadata is registered.
    *******************************************************************************/
   @Test
   void testGenerateShippingLabel_processRegistered() throws Exception
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(GenerateShippingLabelProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getName()).isEqualTo("wmsGenerateShippingLabel");
      assertThat(process.getStepList()).isNotEmpty();
   }



   /*******************************************************************************
    ** Test ManifestShipments process metadata is registered.
    *******************************************************************************/
   @Test
   void testManifestShipments_processRegistered() throws Exception
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(ManifestShipmentsProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getName()).isEqualTo("wmsManifestShipments");
      assertThat(process.getStepList()).isNotEmpty();
   }



   /*******************************************************************************
    ** Test ShipConfirm process metadata is registered.
    *******************************************************************************/
   @Test
   void testShipConfirm_processRegistered() throws Exception
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(ShipConfirmProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getName()).isEqualTo("wmsShipConfirm");
      assertThat(process.getStepList()).isNotEmpty();
   }
}
