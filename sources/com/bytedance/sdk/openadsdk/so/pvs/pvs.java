package com.bytedance.sdk.openadsdk.so.pvs;

import androidx.annotation.NonNull;
import com.bytedance.sdk.component.pvs.vA;
import com.bytedance.sdk.openadsdk.core.CvL;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pvs extends com.bytedance.sdk.component.pvs.Jd<JSONObject, JSONObject> {
    private final WeakReference<CvL> pvs;

    public pvs(CvL r2) {
        this.pvs = new WeakReference(r2);
    }

    static /* synthetic */ void icD(pvs r0, Object r1) {
        r0.pvs(r1);
    }

    public static void pvs(vA r1, final CvL r2) {
        r1.pvs("getNetworkData", new AnonymousClass1(r2));
    }

    static /* synthetic */ void pvs(pvs r0, Object r1) {
        r0.pvs(r1);
    }

    @Override // com.bytedance.sdk.component.pvs.Jd
    protected /* bridge */ /* synthetic */ void pvs(@NonNull JSONObject r1, @NonNull com.bytedance.sdk.component.pvs.sUS r2) throws Exception {
        pvs2(r1, r2);
    }

    /* JADX INFO: renamed from: pvs, reason: avoid collision after fix types in other method */
    protected void pvs2(@NonNull JSONObject r2, @NonNull com.bytedance.sdk.component.pvs.sUS r3) throws Exception {
        CvL r4 = this.pvs.get();
        if (r4 != null) goto L6;
        vG();
        return;
    L6:
        r4.pvs(r2, new AnonymousClass2(this));
    }
}
