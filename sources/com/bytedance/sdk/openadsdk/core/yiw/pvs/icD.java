package com.bytedance.sdk.openadsdk.core.yiw.pvs;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.yiw.icD.vG;
import com.bytedance.sdk.openadsdk.utils.Pj;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class icD {
    protected double Jd;
    public int NB;
    protected final Context icD;
    public int pvs;
    public pvs sUS;
    protected int vG;

    public static class pvs {
        public int icD;
        public int pvs;
        public boolean vG;

        public pvs() {
        }
    }

    public icD(Context r5, int r6, int r7) {
        if (r7 <= 0) goto L6;
        if (r6 <= 0) goto L6;
        this.Jd = ((double) r6) / ((double) r7);
    L6:
        float r8 = Pj.NB(r5);
        if (r8 == 0.0f) goto L10;
        if (r6 <= 0) goto L10;
        this.vG = (int) (r6 / r8);
    L10:
        this.icD = r5.getApplicationContext();
    }

    protected String icD(String r5, List<vG> r6) {
        int r0 = this.pvs;
        if (r0 < 5) goto L5;
        return null;
    L5:
        this.pvs = r0 + 1;
        if (r5 != null) goto L19;
        return null;
    L19:
        com.bytedance.sdk.component.yiw.icD.icD r1 = com.bytedance.sdk.openadsdk.qh.vG.pvs().icD().vG();     // Catch: Exception -> L13
        r1.icD(r5);     // Catch: Exception -> L13
        com.bytedance.sdk.component.yiw.icD r7 = r1.pvs();     // Catch: Exception -> L13
        String r2 = r7.Jd();     // Catch: Exception -> L13
        r7.pvs();     // Catch: Exception -> L11
    L18:
        return r2;
    L11:
        e = e;
    L15:
        pvs(e, 0);
        if (r6.isEmpty() == true) goto L18;
        vG.icD(r6, com.bytedance.sdk.openadsdk.core.yiw.pvs.pvs.vG, -1, null);
    L13:
        e = e;
        r2 = null;
        goto L15
    }

    public abstract com.bytedance.sdk.openadsdk.core.yiw.pvs pvs(String r1, List<vG> r2);

    protected void pvs(Exception r3, int r4) {
        JSONObject r0 = new JSONObject();     // Catch: Exception -> L4
        r0.put("exception", r3.getMessage());     // Catch: Exception -> L4
        r0.put("error_code", r4);     // Catch: Exception -> L4
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs().pvs("load_vast", r0);     // Catch: Exception -> L4
        return;
    }

    protected boolean pvs(@Nullable String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L12;
        return true;
    L12:
        if (Integer.parseInt(r3) >= 2) goto L9;
        return true;
    L9:
        return false;
    L11:
        return true;
    }
}
