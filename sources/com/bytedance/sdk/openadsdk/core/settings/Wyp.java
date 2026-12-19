package com.bytedance.sdk.openadsdk.core.settings;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Wyp extends bNS {
    public Wyp() {
        super("tt_set_mediation.prop", null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.NB
    public void pvs(JSONObject r3) {
        if (r3.has("mediation_init_conf") == false) goto L6;
        NB.pvs r1 = pvs();
        r1.pvs("mediation_init_conf", r3.optString("mediation_init_conf"));
        r1.pvs();
        Jd();
        return;
    }
}
