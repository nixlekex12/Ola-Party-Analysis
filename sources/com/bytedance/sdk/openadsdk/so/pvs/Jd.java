package com.bytedance.sdk.openadsdk.so.pvs;

import com.bytedance.sdk.component.pvs.vA;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.core.CvL;
import com.bytedance.sdk.openadsdk.core.model.cR;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Jd extends com.bytedance.sdk.component.pvs.NB<JSONObject, JSONObject> {
    private final WeakReference<CvL> pvs;

    public Jd(CvL r2) {
        this.pvs = new WeakReference(r2);
    }

    public static void pvs(vA r1, CvL r2) {
        r1.pvs("interactiveFinish", new Jd(r2));
    }

    @Override // com.bytedance.sdk.component.pvs.NB
    public /* bridge */ /* synthetic */ JSONObject pvs(JSONObject r1, com.bytedance.sdk.component.pvs.sUS r2) throws Exception {
        return pvs2(r1, r2);
    }

    /* JADX INFO: renamed from: pvs, reason: avoid collision after fix types in other method */
    public JSONObject pvs2(JSONObject r7, com.bytedance.sdk.component.pvs.sUS r8) throws Exception {
        JSONObject r0 = new JSONObject();
        WeakReference<CvL> r1 = this.pvs;
        if (r1 != null) goto L5;
    L31:
        return r0;
    L5:
        if (r1.get() == null) goto L31;
        CvL r2 = this.pvs.get();
        cR r3 = r2.vG();
        boolean r4 = true;
        int r5 = 0;
        if (r7.optInt("finish", 1) == 1) goto L12;
        r4 = false;
    L12:
        int r9 = r7.optInt("reduce_duration", -1);     // Catch: JSONException -> L29
        if (r3 == null) goto L15;
        int r6 = r3.ABo();     // Catch: JSONException -> L29
    L16:
        if (r9 < 0) goto L19;
        if (r6 < 0) goto L19;
        r9 = Math.min(r9, r6);     // Catch: JSONException -> L29
    L24:
        if (r4 == false) goto L26;
        r2.vG(r9);     // Catch: JSONException -> L29
    L27:
        r0.put("code", r5);     // Catch: JSONException -> L29
        r0.put("reduce_duration", r9);     // Catch: JSONException -> L29
        goto L31
    L26:
        r5 = -1;
    L19:
        if (r9 >= 0) goto L24;
        if (r6 < 0) goto L23;
        r9 = r6;
        goto L24
    L23:
        r9 = 0;
        goto L24
    L15:
        r6 = 0;
    L29:
        e = move-exception;
        Ju.pvs("InteractiveFinishMethod", e.getMessage());
        goto L31
    }
}
