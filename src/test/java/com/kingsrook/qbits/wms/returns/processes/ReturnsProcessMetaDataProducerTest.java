/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.returns.processes;


import com.kingsrook.qbits.wms.BaseTest;
import com.kingsrook.qqq.backend.core.context.QContext;
import com.kingsrook.qqq.backend.core.model.metadata.processes.QProcessMetaData;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;


/*******************************************************************************
 ** Tests for returns process MetaData producers.
 *******************************************************************************/
class ReturnsProcessMetaDataProducerTest extends BaseTest
{

   /*******************************************************************************
    ** Verify create rma process registered.
    ******************************************************************************/
   @Test
   void testCreateRMA_processRegistered() throws Exception
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(CreateRMAProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getName()).isEqualTo("wmsCreateRMA");
      assertThat(process.getStepList()).isNotEmpty();
   }



   /*******************************************************************************
    ** Verify receive return process registered.
    ******************************************************************************/
   @Test
   void testReceiveReturn_processRegistered() throws Exception
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(ReceiveReturnProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getName()).isEqualTo("wmsReceiveReturn");
      assertThat(process.getStepList()).isNotEmpty();
   }



   /*******************************************************************************
    ** Verify inspect return process registered.
    ******************************************************************************/
   @Test
   void testInspectReturn_processRegistered() throws Exception
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(InspectReturnProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getName()).isEqualTo("wmsInspectReturn");
      assertThat(process.getStepList()).isNotEmpty();
   }



   /*******************************************************************************
    ** Verify disposition return process registered.
    ******************************************************************************/
   @Test
   void testDispositionReturn_processRegistered() throws Exception
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(DispositionReturnProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getName()).isEqualTo("wmsDispositionReturn");
      assertThat(process.getStepList()).isNotEmpty();
   }
}
