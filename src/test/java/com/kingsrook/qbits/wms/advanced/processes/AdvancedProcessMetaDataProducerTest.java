/*
 * Copyright (c) 2021-2025 QRun-IO, LLC
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */

package com.kingsrook.qbits.wms.advanced.processes;


import com.kingsrook.qbits.wms.BaseTest;
import com.kingsrook.qqq.backend.core.context.QContext;
import com.kingsrook.qqq.backend.core.model.metadata.processes.QProcessMetaData;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;


/*******************************************************************************
 ** Tests that all Phase 7 advanced process MetaData producers register
 ** processes correctly in the QInstance.
 *******************************************************************************/
class AdvancedProcessMetaDataProducerTest extends BaseTest
{

   /*******************************************************************************
    ** Verify replenish check process registered.
    ******************************************************************************/
   @Test
   void testReplenishCheck_processRegistered()
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(ReplenishCheckProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getLabel()).isEqualTo("Replenishment Check");
      assertThat(process.getStepList()).isNotEmpty();
   }



   /*******************************************************************************
    ** Verify abc analysis process registered.
    ******************************************************************************/
   @Test
   void testAbcAnalysis_processRegistered()
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(AbcAnalysisProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getLabel()).isEqualTo("ABC Analysis");
      assertThat(process.getStepList()).isNotEmpty();
   }



   /*******************************************************************************
    ** Verify expiration alert check process registered.
    ******************************************************************************/
   @Test
   void testExpirationAlertCheck_processRegistered()
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(ExpirationAlertCheckProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getLabel()).isEqualTo("Expiration Alert Check");
      assertThat(process.getStepList()).isNotEmpty();
   }



   /*******************************************************************************
    ** Verify low stock alert check process registered.
    ******************************************************************************/
   @Test
   void testLowStockAlertCheck_processRegistered()
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(LowStockAlertCheckProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getLabel()).isEqualTo("Low Stock Alert Check");
      assertThat(process.getStepList()).isNotEmpty();
   }



   /*******************************************************************************
    ** Verify auto assign tasks process registered.
    ******************************************************************************/
   @Test
   void testAutoAssignTasks_processRegistered()
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(AutoAssignTasksProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getLabel()).isEqualTo("Auto-Assign Tasks");
      assertThat(process.getStepList()).isNotEmpty();
   }



   /*******************************************************************************
    ** Verify auto allocate and release process registered.
    ******************************************************************************/
   @Test
   void testAutoAllocateAndRelease_processRegistered()
   {
      QProcessMetaData process = QContext.getQInstance().getProcess(AutoAllocateAndReleaseProcessMetaDataProducer.NAME);
      assertThat(process).isNotNull();
      assertThat(process.getLabel()).isEqualTo("Auto Allocate and Release");
      assertThat(process.getStepList()).isNotEmpty();
   }
}
