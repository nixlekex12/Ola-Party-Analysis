package com.tradplus.ads.base.bean;

import android.text.TextUtils;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPRewardCallbackInfo extends BaseTPCallbackInfo {
    public TPRewardCallbackInfo(String r2, TPBaseAdapter r3, TPAdInfo r4) {
        super(r2, r3, r4);
        Map<String, Object> r5 = GlobalTradPlus.getInstance().getUserLoadParam(r2);
        if (r5 == null) goto L13;
        String r6 = (String) r5.get("user_id");
        String r0 = "";
        if (TextUtils.isEmpty(r6) == false) goto L7;
        r6 = "";
    L7:
        String r7 = (String) r5.get("custom_data");
        if (TextUtils.isEmpty(r7) == true) goto L11;
        r0 = r7;
    L11:
        setUser_id(r6);
        setExtra(r0);
        return;
    }
}
