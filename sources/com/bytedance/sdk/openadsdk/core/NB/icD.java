package com.bytedance.sdk.openadsdk.core.NB;

import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class icD {
    private static com.bytedance.sdk.openadsdk.core.NB.pvs pvs;
    private String icD;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.NB.icD$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class pvs {
        private static final icD pvs = null;

        static {
            pvs = new icD(null);
        }

        static /* synthetic */ icD pvs() {
            return pvs;
        }
    }

    private icD() {
        pvs = new com.bytedance.sdk.openadsdk.core.NB.pvs();
    }

    /* synthetic */ icD(AnonymousClass1 r1) {
        this();
    }

    public static icD icD() {
        return pvs.pvs();
    }

    public String Jd() {
        com.bytedance.sdk.openadsdk.core.NB.pvs r0 = pvs;
        if (r0 == null) goto L7;
        String r1 = r0.Jd();
        if (r1 == null) goto L9;
        return r1;
    L9:
        return "";
    L7:
        return "";
    }

    public String NB() {
        com.bytedance.sdk.openadsdk.core.NB.pvs r0 = pvs;
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0.NB();
    }

    public void icD(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        com.bytedance.sdk.openadsdk.core.NB.pvs r0 = pvs;
        if (r0 == null) goto L9;
        r0.icD(r2);
        return;
    }

    public Map<String, String> pvs(String r2, byte[] r3) {
        com.bytedance.sdk.openadsdk.core.NB.pvs r0 = pvs;
        if (r0 == null) goto L7;
        return r0.pvs(r2, r3);
    L7:
        return new HashMap();
    }

    public void pvs() {
        com.bytedance.sdk.openadsdk.core.NB.pvs r0 = pvs;
        if (r0 == null) goto L6;
        r0.vG();
        return;
    }

    public void pvs(MotionEvent r2) {
        com.bytedance.sdk.openadsdk.core.NB.pvs r0 = pvs;
        if (r0 == null) goto L6;
        r0.pvs(r2);
        return;
    }

    public void pvs(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        com.bytedance.sdk.openadsdk.core.NB.pvs r0 = pvs;
        if (r0 == null) goto L9;
        r0.pvs(r2);
        return;
    }

    public int sUS() {
        com.bytedance.sdk.openadsdk.core.NB.pvs r0 = pvs;
        if (r0 != null) goto L5;
        return 1;
    L5:
        return r0.sUS();
    }

    public void vG(@NonNull String r2) {
        com.bytedance.sdk.openadsdk.core.NB.pvs r0 = pvs;
        if (r0 == null) goto L6;
        r0.vG(r2);
        return;
    }

    public boolean vG() {
        com.bytedance.sdk.openadsdk.core.NB.pvs r0 = pvs;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.icD();
    }
}
