/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.billing.processes;


import com.kingsrook.qbits.wms.BaseTest;
import com.kingsrook.qqq.backend.core.context.QContext;
import com.kingsrook.qqq.backend.core.model.metadata.processes.QProcessMetaData;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;


/*******************************************************************************
 ** Tests that all Phase 6 billing process MetaData producers register processes
 ** correctly in the QInstance.
 *******************************************************************************/
class BillingProcessMetaDataProducerTest extends BaseTest
{

   /*******************************************************************************
    ** Verify generate invoice process registered.
    ******************************************************************************/
   @Test
   void testGenerateInvoice_processRegistered()
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(GenerateInvoiceProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getLabel()).isEqualTo("Generate Invoice");
      assertThat(process.getStepList()).isNotEmpty();
   }



   /*******************************************************************************
    ** Verify storage snapshot process registered.
    ******************************************************************************/
   @Test
   void testStorageSnapshot_processRegistered()
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(StorageSnapshotProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getLabel()).isEqualTo("Storage Snapshot");
      assertThat(process.getStepList()).isNotEmpty();
   }



   /*******************************************************************************
    ** Verify sync invoice to accounting process registered.
    ******************************************************************************/
   @Test
   void testSyncInvoiceToAccounting_processRegistered()
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(SyncInvoiceToAccountingProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getLabel()).isEqualTo("Sync Invoice to Accounting");
      assertThat(process.getStepList()).isNotEmpty();
   }
}
