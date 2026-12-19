package com.bytedance.sdk.openadsdk.apiImpl;

import android.text.TextUtils;
import com.bytedance.sdk.component.so.so;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGLoadListener;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.core.Ju;
import com.bytedance.sdk.openadsdk.core.settings.kj;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    public static void pvs(final so r0, final PAGLoadListener r1, AdSlot r2) {
        Runnable r3 = new AnonymousClass1(r1, r0);
        if (Ju.NB() == false) goto L6;
        r3.run();
        return;
    L6:
        Ju.icD().post(r3);
    }

    public static void pvs(AdSlot.Builder r2, PAGRequest r3) {
        if (Ju.NB() == true) goto L5;
        return;
    L5:
        if (r3 == null) goto L30;
        if (r2 == null) goto L31;
        Map<String, Object> r4 = r3.getExtraInfo();
        if (r4 != null) goto L10;
        return;
    L10:
        if (r4.containsKey("ad_id") == false) goto L15;
        if (r4.get("ad_id") == null) goto L15;
        r2.setAdId(r4.get("ad_id").toString());
    L15:
        if (r4.containsKey("creative_id") == false) goto L20;
        if (r4.get("creative_id") == null) goto L20;
        r2.setCreativeId(r4.get("creative_id").toString());
    L20:
        if (r4.containsKey("ext") == false) goto L25;
        if (r4.get("ext") == null) goto L25;
        r2.setExt(r4.get("ext").toString());
    L25:
        if (r4.containsKey("media_extra") == true) goto L27;
        return;
    L27:
        if (r4.get("media_extra") == null) goto L34;
        r2.setMediaExtra(r4.get("media_extra").toString());
        return;
    L34:
        return;
    L31:
        return;
    }

    public static boolean pvs(PAGLoadListener r2) {
        if (kj.pvs() == true) goto L8;
        if (r2 == null) goto L10;
        r2.onError(1000, "Ad request is temporarily paused, Please contact your Pangle AM");
        return true;
    L10:
        return true;
    L8:
        return false;
    }

    public static boolean pvs(String r1, PAGRequest r2, PAGLoadListener r3) {
        if (TextUtils.isEmpty(r1) == false) goto L7;
        if (r3 == null) goto L7;
        r3.onError(1, "slot id param should not be null");
        return true;
    L7:
        if (r2 != null) goto L11;
        if (r3 == null) goto L13;
        r3.onError(2, "request param should not be null");
        return true;
    L13:
        return false;
    L11:
        return false;
    }
}
