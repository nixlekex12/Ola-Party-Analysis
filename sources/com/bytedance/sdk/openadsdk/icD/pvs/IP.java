package com.bytedance.sdk.openadsdk.icD.pvs;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class IP {
    public static IP pvs;
    private volatile boolean Jd;
    private pvs icD;
    private final Map<String, pvs> vG;

    public static class pvs {
        private final int icD;
        private final int pvs;

        public pvs(int r2, int r3) {
            if (r2 >= 0) goto L5;
        L7:
            r2 = 3;
        L8:
            this.pvs = r2;
            if (r3 >= 10) goto L12;
            r3 = 30;
        L12:
            this.icD = r3;
            return;
        L5:
            if (r2 > 5) goto L7;
            goto L7
        }

        public int icD() {
            return this.icD;
        }

        public int pvs() {
            return this.pvs;
        }
    }

    static {
        pvs = new IP();
    }

    public IP() {
        this.vG = new HashMap();
    }

    private int icD() {
        pvs r0 = this.icD;
        if (r0 != null) goto L5;
        return 3;
    L5:
        return r0.pvs();
    }

    private int vG() {
        pvs r0 = this.icD;
        if (r0 != null) goto L5;
        return 30;
    L5:
        return r0.icD();
    }

    public int icD(String r2) {
        pvs r3 = this.vG.get(r2);
        if (r3 != null) goto L7;
        return vG();
    L7:
        return r3.icD();
    }

    public int pvs(String r2) {
        if (pvs() == true) goto L6;
        return 4;
    L6:
        pvs r3 = this.vG.get(r2);
        if (r3 != null) goto L11;
        return icD();
    L11:
        return r3.pvs();
    }

    public void pvs(pvs r1) {
        this.icD = r1;
    }

    public void pvs(String r2, pvs r3) {
        if (TextUtils.isEmpty(r2) == true) goto L7;
        if (r3 == null) goto L8;
        this.vG.put(r2, r3);
        return;
    L8:
        return;
    }

    public void pvs(boolean r1) {
        this.Jd = r1;
    }

    public boolean pvs() {
        return this.Jd;
    }
}
