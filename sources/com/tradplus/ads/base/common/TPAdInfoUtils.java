package com.tradplus.ads.base.common;

import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.bean.TPAdInfo;
import com.tradplus.ads.base.config.ConfigLoadManager;
import com.tradplus.ads.base.network.response.ConfigResponse;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPAdInfoUtils {
    public TPAdInfoUtils() {
    }

    public static TPAdInfo getTPAdInfo(String r1, TPBaseAdapter r2) {
        return getTPAdInfo(r1, r2, null);
    }

    public static TPAdInfo getTPAdInfo(String r1, TPBaseAdapter r2, String r3, int r4) {
        TPAdInfo r0 = new TPAdInfo(r1, r2);
        r0.setRewardInfo(r3, r4);
        return r0;
    }

    public static TPAdInfo getTPAdInfo(String r3, TPBaseAdapter r4, Map<String, Object> r5) {
        ConfigResponse r0 = ConfigLoadManager.getInstance().getLocalConfigResponse(r3);
        int r1 = 0;
        String r2 = "";
        if (r0 == null) goto L9;
        ConfigResponse.RewardedInfoBean r6 = r0.getRewardedInfo();
        if (r6 == null) goto L7;
        r2 = r6.getMonetaryName();
    L7:
        if (r6 == null) goto L9;
        r1 = r6.getMonetary();
    L9:
        TPAdInfo r7 = new TPAdInfo(r3, r4);
        r7.setRewardInfo(r2, r1);
        if (r5 == null) goto L12;
        r7.setRewardVerifyMap(r5);
    L12:
        return r7;
    }
}
