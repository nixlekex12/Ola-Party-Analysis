package com.tradplus.ads.base.adapter.banner;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.inmobi.commons.core.configs.CrashConfig;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.common.AdapterCheckTimeOut;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.common.util.DeviceUtils;
import com.tradplus.ads.common.util.LogUtil;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class TPBannerAdapter extends TPBaseAdapter {
    public ViewGroup mAdContainerView;
    protected int mAdHeight;
    protected int mAdViewHeight;
    protected int mAdViewWidth;
    protected int mAdWidth;
    private AdapterCheckTimeOut mCheckTimeOut;

    public TPBannerAdapter() {
    }

    public ViewGroup.LayoutParams getBannerParams() {
        Context r0 = GlobalTradPlus.getInstance().getContext();
        if (this.mAdViewWidth <= 0) goto L9;
        if (this.mAdViewHeight <= 0) goto L9;
        return new ViewGroup.LayoutParams(DeviceUtils.dip2px(r0, this.mAdViewWidth), DeviceUtils.dip2px(r0, this.mAdViewHeight));
    L9:
        if (this.mAdWidth <= 0) goto L15;
        if (this.mAdHeight <= 0) goto L15;
        return new ViewGroup.LayoutParams(DeviceUtils.dip2px(r0, this.mAdWidth), DeviceUtils.dip2px(r0, this.mAdHeight));
    L15:
        return new ViewGroup.LayoutParams(-2, -2);
    }

    public int getmAdViewHeight() {
        return this.mAdViewHeight;
    }

    public int getmAdViewWidth() {
        return this.mAdViewWidth;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public void init() {
        ConfigResponse.WaterfallBean r0 = getWaterfallBean();
        if (r0 != null) goto L5;
        return;
    L5:
        long r1 = r0.getAdValidTime();
        if (r1 > 0) goto L8;
        return;
    L8:
        AdapterCheckTimeOut r2 = new AdapterCheckTimeOut(CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        this.mCheckTimeOut = r2;
        r2.setValidTime(r1 * 1000);
    }

    public boolean isAdsTimeOut() {
        AdapterCheckTimeOut r0 = this.mCheckTimeOut;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.checkIsTimeOut();
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseAdapter
    public boolean isReady() {
        return false;
    }

    public void printSize() {
        LogUtil.ownShow("TradPlusLog mAdViewWidth = " + this.mAdViewWidth + " mAdViewHeight = " + this.mAdViewHeight + " mAdWidth = " + this.mAdWidth + " mAdHeight = " + this.mAdHeight);
    }

    public void setAdContainerView(ViewGroup r1) {
        this.mAdContainerView = r1;
    }

    public void setAdHeightAndWidthByService(String r3, Map<String, String> r4) {
        this.mAdHeight = Integer.parseInt(r4.get("ad_size_info_y" + r3));     // Catch: Throwable -> L4
        this.mAdWidth = Integer.parseInt(r4.get("ad_size_info_x" + r3));     // Catch: Throwable -> L4
        Log.i("BannerSize", "setAdHeightAndWidthByService -- AdHeight : " + this.mAdHeight + " -- AdWidth : " + this.mAdWidth);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        th.printStackTrace();
    }

    public void setAdHeightAndWidthByUser(Map<String, Object> r4) {
        if (r4 == null) goto L18;
    L13:
        th = move-exception;
        th.printStackTrace();
        return;
    L5:
        if (r4.size() > 0) goto L7;
        return;
    L7:
        if (r4.containsKey("width") == false) goto L10;
        this.mAdViewWidth = ((Integer) r4.get("width")).intValue();     // Catch: Throwable -> L13
    L10:
        if (r4.containsKey("height") == false) goto L20;
        this.mAdViewHeight = ((Integer) r4.get("height")).intValue();     // Catch: Throwable -> L13
        return;
    L20:
        return;
    }

    public void setBannerLayoutParams(View r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        Context r0 = GlobalTradPlus.getInstance().getContext();
        if (this.mAdViewWidth <= 0) goto L11;
        if (this.mAdViewHeight <= 0) goto L11;
        ViewGroup.LayoutParams r1 = new ViewGroup.LayoutParams(DeviceUtils.dip2px(r0, this.mAdViewWidth), DeviceUtils.dip2px(r0, this.mAdViewHeight));
    L9:
        r5.setLayoutParams(r1);
        return;
    L11:
        if (this.mAdWidth > 0) goto L13;
        return;
    L13:
        if (this.mAdHeight <= 0) goto L17;
        r1 = new ViewGroup.LayoutParams(DeviceUtils.dip2px(r0, this.mAdWidth), DeviceUtils.dip2px(r0, this.mAdHeight));
        goto L9
    }

    public void setDefaultAdSize(int r2, int r3) {
        if (this.mAdWidth != 0) goto L5;
    L6:
        this.mAdWidth = r2;
        this.mAdHeight = r3;
        return;
    L5:
        if (this.mAdHeight == 0) goto L6;
    }

    public void setDefaultAdViewSize(int r2, int r3) {
        if (this.mAdViewWidth != 0) goto L5;
    L6:
        this.mAdViewWidth = r2;
        this.mAdViewHeight = r3;
        return;
    L5:
        if (this.mAdViewHeight == 0) goto L6;
    }

    public void setFirstLoadedTime() {
        AdapterCheckTimeOut r0 = this.mCheckTimeOut;
        if (r0 == null) goto L6;
        r0.setFirstLoadTime();
        return;
    }

    public void setmAdViewHeight(int r1) {
        this.mAdViewHeight = r1;
    }

    public void setmAdViewWidth(int r1) {
        this.mAdViewWidth = r1;
    }
}
