package com.tradplus.ads.base.common;

import android.text.TextUtils;
import com.tradplus.ads.base.network.response.ConfigResponse;

/* JADX INFO: loaded from: classes4.dex */
public class NetworkSourceManager {
    public NetworkSourceManager() {
    }

    public static String getNetworkPlacementId(ConfigResponse.WaterfallBean r3) {
        if (r3 != null) goto L4;
        return "";
    L4:
        if (r3.getConfigBean() == null) goto L13;
        String r0 = r3.getConfigBean().getPlacementId();
        if (TextUtils.equals("18", r3.getId()) == true) goto L9;
        return r0;
    L9:
        return r0 + "_" + r3.getConfigBean().getUnitId();
    L13:
        return "";
    }
}
