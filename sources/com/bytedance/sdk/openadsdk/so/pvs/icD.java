package com.bytedance.sdk.openadsdk.so.pvs;

import androidx.annotation.NonNull;
import com.bytedance.sdk.component.pvs.vA;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.core.CvL;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class icD extends com.bytedance.sdk.component.pvs.Jd<JSONObject, JSONObject> {
    private final WeakReference<CvL> pvs;

    public icD(CvL r2) {
        this.pvs = new WeakReference(r2);
    }

    public static void pvs(vA r1, final CvL r2) {
        r1.pvs("interstitial_webview_close", new AnonymousClass1(r2));
    }

    @Override // com.bytedance.sdk.component.pvs.Jd
    protected /* bridge */ /* synthetic */ void pvs(@NonNull JSONObject r1, @NonNull com.bytedance.sdk.component.pvs.sUS r2) throws Exception {
        pvs2(r1, r2);
    }

    /* JADX INFO: renamed from: pvs, reason: avoid collision after fix types in other method */
    protected void pvs2(@NonNull JSONObject r1, @NonNull com.bytedance.sdk.component.pvs.sUS r2) throws Exception {
        com.bytedance.sdk.openadsdk.core.so.icD().vA();
        CvL r3 = this.pvs.get();
        if (r3 != null) goto L6;
        Ju.pvs("DoInterstitialWebViewCloseMethod", "invoke error");
        vG();
        return;
    L6:
        r3.yiw();
    }
}
