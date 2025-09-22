package com.ji.adshelper.ads

interface OnAdListener {
    fun onAdLoadFailed(code: Int) {}
    fun onAdLoaded() {}
    fun onAdLoading() {}
}