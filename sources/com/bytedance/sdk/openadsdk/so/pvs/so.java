package com.bytedance.sdk.openadsdk.so.pvs;

import com.bytedance.sdk.component.pvs.vA;
import com.bytedance.sdk.component.widget.SSWebView;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class so extends com.bytedance.sdk.component.pvs.NB<JSONObject, JSONObject> {
    private WeakReference<SSWebView> pvs;

    public so(SSWebView r2) {
        this.pvs = new WeakReference(r2);
    }

    public static void pvs(vA r1, SSWebView r2) {
        r1.pvs("preventTouchEvent", new so(r2));
    }

    @Override // com.bytedance.sdk.component.pvs.NB
    public /* bridge */ /* synthetic */ JSONObject pvs(JSONObject r1, com.bytedance.sdk.component.pvs.sUS r2) throws Exception {
        return pvs2(r1, r2);
    }

    /* JADX INFO: renamed from: pvs, reason: avoid collision after fix types in other method */
    public JSONObject pvs2(JSONObject r4, com.bytedance.sdk.component.pvs.sUS r5) throws Exception {
        JSONObject r0 = new JSONObject();
        boolean r6 = r4.optBoolean("isPrevent", false);     // Catch: Throwable -> L8
        SSWebView r2 = this.pvs.get();     // Catch: Throwable -> L8
        if (r2 == null) goto L6;
        r2.setIsPreventTouchEvent(r6);     // Catch: Throwable -> L8
        r0.put("success", true);     // Catch: Throwable -> L8
    L10:
    L9:
        return r0;
    L6:
        r0.put("success", false);     // Catch: Throwable -> L8
    L8:
        r0.put("success", false);
        goto L9
    }
}
