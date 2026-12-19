package com.bytedance.sdk.openadsdk.icD;

import java.text.SimpleDateFormat;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class sUS extends pvs {
    public static final SimpleDateFormat vG = null;

    static {
        vG = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
    }

    public sUS(String r1, JSONObject r2) {
        super(r1, r2);
    }

    @Override // com.bytedance.sdk.openadsdk.icD.pvs
    public JSONObject vG() {
        return this.icD;
    }
}
