package com.tradplus.ads.base.common;

import android.text.TextUtils;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.network.response.ConfigResponse;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class EcpmUtils {
    public EcpmUtils() {
    }

    public static double getExactEcpm(TPBaseAdapter r4) {
        ConfigResponse.WaterfallBean r5 = r4.getWaterfallBean();
        if (r5 != null) goto L7;
        return 0.0d;
    L7:
        if ("51".equals(r5.getId()) == false) goto L10;
        return -1.0d;
    L10:
        double r0 = r5.getEcpm();
        String r2 = r5.getEcpmPrecision();
        if (TextUtils.isEmpty(r2) == false) goto L13;
        return r0;
    L13:
        if (r2.equals("exact") == true) goto L15;
        return r0;
    L15:
        if (r5.getPayLoadInfo() == null) goto L25;
        return r5.getPayLoadInfo().getPrice();
    L18:
        e = move-exception;
        e.printStackTrace();
        return r0;
    L25:
        return r0;
    }

    public static void putShowHighPrice(String r5, TPBaseAdapter r6) {
        HashMap r0 = new HashMap();
        double r1 = getExactEcpm(r6);
        if (r1 < 0.0d) goto L6;
        r0.put("key_hp", r1 + "");
        GlobalTradPlus.getInstance().setUserLoadParam(r5, r0);
        return;
    }
}
