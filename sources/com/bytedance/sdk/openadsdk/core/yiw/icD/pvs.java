package com.bytedance.sdk.openadsdk.core.yiw.icD;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pvs extends vG implements Comparable<pvs> {
    public long pvs;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.yiw.icD.pvs$pvs, reason: collision with other inner class name */
    public static class C0251pvs {
        private boolean Jd;
        private final long icD;
        private final String pvs;
        private vG.EnumC0252vG vG;

        public C0251pvs(String r2, long r3) {
            this.vG = vG.EnumC0252vG.pvs;
            this.pvs = r2;
            this.icD = r3;
        }

        public pvs pvs() {
            return new pvs(this.icD, this.pvs, this.vG, Boolean.valueOf(this.Jd));
        }
    }

    protected pvs(long r1, String r3, vG.EnumC0252vG r4, Boolean r5) {
        super(r3, r4, r5);
        this.pvs = r1;
    }

    public static int pvs(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return Integer.MIN_VALUE;
    L5:
        String[] r4 = r3.split(":");
        if (r4.length == 3) goto L13;
    L11:
        return Integer.MIN_VALUE;
    L13:
        return (int) (((((Integer.parseInt(r4[0]) * 60) * 60) * 1000) + ((Integer.parseInt(r4[1]) * 60) * 1000)) + (Float.parseFloat(r4[2]) * 1000.0f));
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(pvs r1) {
        return pvs(r1);
    }

    public int pvs(pvs r5) {
        if (r5 == null) goto L12;
        long r0 = this.pvs;
        long r2 = r5.pvs;
        if (r0 <= r2) goto L7;
        return 1;
    L7:
        if (r0 >= r2) goto L10;
        return -1;
    L10:
        return 0;
    L12:
        return 1;
    }

    public JSONObject pvs() throws JSONException {
        JSONObject r0 = new JSONObject();
        r0.put(RemoteMessageConst.Notification.CONTENT, vG());
        r0.put("trackingMilliseconds", this.pvs);
        return r0;
    }

    public boolean pvs(long r4) {
        if (this.pvs <= r4) goto L5;
        return false;
    L5:
        if (NB() == true) goto L10;
        return true;
    L10:
        return false;
    }
}
