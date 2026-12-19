package com.bytedance.sdk.openadsdk.core.settings;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pvs extends bNS {
    public pvs() {
        super("tt_set_apm.prop", new AnonymousClass1());
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.NB
    public void pvs(JSONObject r5) {
        NB.pvs r1 = pvs();
        if (r5.has("apm_url") == false) goto L6;
        r1.pvs("apm_url", r5.optString("apm_url"));
    L6:
        if (r5.has("perf_con") == true) goto L15;
    L12:
        r1.pvs();
        Jd();
        return;
    L15:
        JSONObject r6 = r5.optJSONObject("perf_con");     // Catch: Exception -> L14
        if (r6 == null) goto L12;
        if (r6.has("perf_con_apm") == false) goto L12;
        r1.pvs("perf_con_apm", r6.optInt("perf_con_apm"));     // Catch: Exception -> L14
        goto L12
    }
}
