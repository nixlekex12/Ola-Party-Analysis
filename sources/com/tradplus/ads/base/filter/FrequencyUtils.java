package com.tradplus.ads.base.filter;

import android.content.Context;
import com.tradplus.ads.base.db.StoreManager;
import com.tradplus.ads.base.network.response.ConfigResponse;

/* JADX INFO: loaded from: classes4.dex */
public class FrequencyUtils {
    private static FrequencyUtils instance;

    public FrequencyUtils() {
    }

    public static FrequencyUtils getInstance() {
        if (instance != null) goto L6;
        instance = new FrequencyUtils();
    L6:
        return instance;
    }

    public void addFrequencyShowCount(String r2) {
        StoreManager.addFrequencyShowCount(r2);
        NetWorkFrequencyUtils.getInstance().addGroupFrequencyShowCount(r2);
    }

    public ConfigResponse.FrequencyBean getFrequency(String r2) {
        return StoreManager.getFrequency(r2, true);
    }

    @Deprecated
    public boolean needFrequencyShow(Context r1, String r2, int r3) {
        return needShowAd(r2);
    }

    public boolean needShowAd(String r2) {
        if (StoreManager.needShowAd(r2) == true) goto L5;
    L7:
        return false;
    L5:
        if (NetWorkFrequencyUtils.getInstance().checkGroupFrequency(r2) == false) goto L7;
        return true;
    }

    public void saveFrequency(ConfigResponse.FrequencyBean r1, String r2) {
        StoreManager.saveFrequency(r2, r1);
    }
}
