package com.ji.adshelper.biling

import com.ji.adshelper.biling.entities.DataWrappers
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.launch

object BillingCollector {
    @JvmStatic
    fun collect(scope: CoroutineScope, collector: FlowCollector<DataWrappers.PurchaseInfo>) {
        scope.launch {
            DefaultBillingProcessor.eventPurchaseSuccess.collect(collector)
        }
    }
}