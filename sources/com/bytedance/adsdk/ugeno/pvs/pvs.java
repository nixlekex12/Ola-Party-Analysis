package com.bytedance.adsdk.ugeno.pvs;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pvs implements icD {
    public pvs() {
    }

    @Override // com.bytedance.adsdk.ugeno.pvs.icD
    public /* synthetic */ Object icD(Object[] r1) {
        return pvs(r1);
    }

    public String pvs(Object[] r5) {
        if (r5 != null) goto L5;
    L15:
        return null;
    L5:
        if (r5.length != 3) goto L15;
        String r1 = String.valueOf(r5[0]);
        if (TextUtils.isEmpty(r1) == false) goto L17;
        return null;
    L17:
        JSONObject r2 = new JSONObject(r1);     // Catch: JSONException -> L16
        String r3 = String.valueOf(r5[1]);     // Catch: JSONException -> L16
        if (TextUtils.isEmpty(r3) == false) goto L13;
        return null;
    L13:
        return r2.optString(r3, String.valueOf(r5[2]));
    }
}
