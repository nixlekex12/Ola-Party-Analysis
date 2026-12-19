package com.tradplus.crosspro.network.base;

import android.content.Context;
import android.text.TextUtils;
import com.tradplus.ads.base.network.response.CPAdResponse;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.crosspro.manager.CPAdManager;

/* JADX INFO: loaded from: classes4.dex */
public abstract class CPBaseAd implements ICPAd {
    protected String adSourceId;
    protected String adUnitId;
    protected String campaignId;
    protected Context mContext;

    public CPBaseAd(Context r1, String r2, String r3, String r4) {
        this.mContext = r1.getApplicationContext();
        this.campaignId = r2;
        this.adUnitId = r3;
        this.adSourceId = r4;
    }

    protected boolean checkIsReadyParams() {
        CPAdResponse r0 = CPAdManager.getInstance(getContext()).getCpAdConfig(this.campaignId);
        if (this.mContext != null) goto L7;
        String r1 = "isReady() context = null!";
    L5:
        LogUtil.ownShow(r1);
        return false;
    L7:
        if (r0 != null) goto L10;
        r1 = "isReady() cp no exist!";
        goto L5
    L10:
        if (TextUtils.isEmpty(r0.getCampaign_id()) == false) goto L13;
        r1 = "isReady() mPlacementId = null!";
        goto L5
    L13:
        if (TextUtils.isEmpty(r0.getAd_id()) == false) goto L15;
        r1 = "isReady() mOfferId = null!";
        goto L5
    L15:
        return true;
    }

    public Context getContext() {
        return this.mContext;
    }

    public void setContext(Context r1) {
        this.mContext = r1;
    }
}
