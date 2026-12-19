package com.bytedance.sdk.openadsdk.core.yiw.icD;

import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class icD extends vG implements Comparable<icD> {
    private final float pvs;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.yiw.icD.icD$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class pvs {
        private boolean Jd;
        private final float icD;
        private final String pvs;
        private vG.EnumC0252vG vG;

        public pvs(String r2, float r3) {
            this.vG = vG.EnumC0252vG.pvs;
            this.pvs = r2;
            this.icD = r3;
        }

        public icD pvs() {
            return new icD(this.icD, this.pvs, this.vG, Boolean.valueOf(this.Jd), null);
        }
    }

    private icD(float r1, String r2, vG.EnumC0252vG r3, Boolean r4) {
        super(r2, r3, r4);
        this.pvs = r1;
    }

    /* synthetic */ icD(float r1, String r2, vG.EnumC0252vG r3, Boolean r4, AnonymousClass1 r5) {
        this(r1, r2, r3, r4);
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(icD r1) {
        return pvs(r1);
    }

    public JSONObject icD() throws JSONException {
        JSONObject r0 = new JSONObject();
        r0.put(RemoteMessageConst.Notification.CONTENT, vG());
        r0.put("trackingFraction", this.pvs);
        return r0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.yiw.icD.vG
    public void k_() {
        super.k_();
    }

    public int pvs(icD r3) {
        if (r3 == null) goto L12;
        float r0 = this.pvs;
        float r4 = r3.pvs;
        if (r0 <= r4) goto L7;
        return 1;
    L7:
        if (r0 >= r4) goto L10;
        return -1;
    L10:
        return 0;
    L12:
        return 1;
    }

    public boolean pvs(float r2) {
        if (this.pvs <= r2) goto L5;
        return false;
    L5:
        if (NB() == true) goto L10;
        return true;
    L10:
        return false;
    }
}
