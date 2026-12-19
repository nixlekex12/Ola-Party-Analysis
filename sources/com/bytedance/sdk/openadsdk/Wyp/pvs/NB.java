package com.bytedance.sdk.openadsdk.Wyp.pvs;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import com.bytedance.sdk.component.icD.pvs.IP;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.utils.ae;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class NB {
    public static int pvs = -10;
    private long Jd;
    private boolean Mxy;
    private long NB;
    private String Wyp;
    private final int icD;
    private int qh;
    private long sUS;
    private int so;
    private String vG;
    private int yiw;

    private static class pvs {
        private long Jd;
        private long NB;
        private int icD;
        private int pvs;
        private int sUS;
        private final SparseIntArray so;
        private int vG;
        private int yiw;

        public pvs() {
            this.so = new SparseIntArray();
        }

        public pvs(int r2, boolean r3, long r4, int r6, int r7, int r8) {
            SparseIntArray r0 = new SparseIntArray();
            this.so = r0;
            this.pvs = r2;
            if (r3 == false) goto L5;
            this.icD++;
            this.Jd = r4;
        L6:
            this.sUS = r6;
            this.yiw = r7;
            return;
        L5:
            this.vG++;
            this.NB = r4;
            r0.put(r8, 1);
            goto L6
        }

        public static pvs pvs(JSONObject r7) {
            pvs r0 = new pvs();
            r0.pvs = r7.optInt("type", 0);
            r0.icD = r7.optInt("suc_times", 0);
            r0.vG = r7.optInt("fail_times", 0);
            r0.Jd = r7.optLong("suc_duration", 0);
            r0.NB = r7.optLong("fail_duration", 0);
            r0.sUS = r7.optInt("req_size", 0);
            r0.yiw = r7.optInt("res_size", 0);
            JSONObject r8 = r7.optJSONObject("codes");
            if (r8 == null) goto L8;
            Iterator<String> r1 = r8.keys();
        L6:
            if (r1.hasNext() == false) goto L8;
            String r2 = r1.next();
            r0.so.put(Integer.parseInt(r2), r8.optInt(r2));
        L8:
            return r0;
        }

        public JSONObject pvs() {
            JSONObject r0 = new JSONObject();
            r0.put("type", this.pvs);     // Catch: Exception -> L9
            r0.put("suc_times", this.icD);     // Catch: Exception -> L9
            r0.put("fail_times", this.vG);     // Catch: Exception -> L9
            r0.put("suc_duration", this.Jd);     // Catch: Exception -> L9
            r0.put("fail_duration", this.NB);     // Catch: Exception -> L9
            r0.put("req_size", this.sUS);     // Catch: Exception -> L9
            r0.put("res_size", this.yiw);     // Catch: Exception -> L9
            JSONObject r1 = new JSONObject();     // Catch: Exception -> L9
            int r2 = 0;
        L5:
            if (r2 >= this.so.size()) goto L7;
            r1.put(String.valueOf(this.so.keyAt(r2)), this.so.valueAt(r2));     // Catch: Exception -> L9
            r2 = r2 + 1;     // Catch: Exception -> L9
            goto L5
        L7:
            r0.put("codes", r1);     // Catch: Exception -> L9
        L11:
            return r0;
        L9:
            e = move-exception;
            Ju.icD(e.getMessage());
            goto L11
        }

        public void pvs(boolean r4, long r5, int r7, int r8, int r9) {
            if (r4 == true) goto L4;
            int r0 = this.so.get(r9) + 1;
            this.so.put(r9, r0);
        L4:
            int r10 = this.icD;
            int r1 = this.vG;
            int r2 = r10 + r1;
            int r3 = (this.sUS * r2) + r7;
            int r11 = r2 + 1;
            this.sUS = r3 / r11;
            this.yiw = ((this.yiw * r2) + r8) / r11;
            if (r4 == false) goto L8;
            long r12 = (this.Jd * ((long) r10)) + r5;
            int r13 = r10 + 1;
            this.icD = r13;
            this.Jd = r12 / ((long) r13);
            return;
        L8:
            long r14 = (this.NB * ((long) r1)) + r5;
            int r6 = r1 + 1;
            this.vG = r6;
            this.NB = r14 / ((long) r6);
        }
    }

    static {
    }

    public NB(int r1) {
        this.icD = r1;
    }

    static /* synthetic */ int Jd(NB r0) {
        return r0.yiw;
    }

    public static void Jd() {
        monitor-enter(NB.class);
        long r1 = com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("tt_sdk_req_monitor", "req_monitor_las_req", 0);     // Catch: Throwable -> L16
        if (r1 > 0) goto L10;
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("tt_sdk_req_monitor", "req_monitor_las_req", Long.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L16
        monitor-exit(NB.class);     // Catch: Throwable -> L16
        return;
    L10:
        if ((System.currentTimeMillis() - r1) < 86400000) goto L14;
        String r2 = com.bytedance.sdk.openadsdk.multipro.Jd.Jd.icD("tt_sdk_req_monitor", "req_monitor_data", null);     // Catch: Throwable -> L16
        if (TextUtils.isEmpty(r2) == true) goto L14;
        com.bytedance.sdk.openadsdk.Wyp.vG.vG(r2);     // Catch: Throwable -> L16
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("tt_sdk_req_monitor");     // Catch: Throwable -> L16
        com.bytedance.sdk.openadsdk.multipro.Jd.Jd.pvs("tt_sdk_req_monitor", "req_monitor_las_req", Long.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L16
    L14:
        monitor-exit(NB.class);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ int NB(NB r0) {
        return r0.so;
    }

    static /* synthetic */ boolean icD(NB r0) {
        return r0.Mxy;
    }

    static /* synthetic */ String pvs(NB r0) {
        return r0.vG;
    }

    static /* synthetic */ int sUS(NB r0) {
        return r0.qh;
    }

    static /* synthetic */ long vG(NB r2) {
        return r2.NB;
    }

    static /* synthetic */ int yiw(NB r0) {
        return r0.icD;
    }

    public NB Jd(String r1) {
        this.Wyp = r1;
        return this;
    }

    public NB icD(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L7;
        byte[] r3 = r2.getBytes();
        if (r3 == null) goto L7;
        this.yiw = r3.length;
    L7:
        return this;
    }

    public void icD() {
        this.sUS = SystemClock.elapsedRealtime() - this.Jd;
    }

    public NB pvs(int r1) {
        this.qh = r1;
        return this;
    }

    public NB pvs(IP r3) {
        if (r3 != null) goto L4;
    L13:
        return this;
    L4:
        if (r3.sUS != IP.pvs.pvs) goto L9;
        if (TextUtils.isEmpty(r3.pvs()) == true) goto L9;
        this.yiw = r3.pvs().getBytes().length;
    L9:
        if (r3.sUS != IP.pvs.icD) goto L13;
        byte[] r4 = r3.NB;
        if (r4 == null) goto L13;
        this.yiw = r4.length;
        goto L13
    }

    public NB pvs(String r1) {
        this.vG = r1;
        return this;
    }

    public NB pvs(boolean r1) {
        this.Mxy = r1;
        return this;
    }

    public void pvs() {
        this.Jd = SystemClock.elapsedRealtime();
    }

    public NB vG(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L7;
        byte[] r3 = r2.getBytes();
        if (r3 == null) goto L7;
        this.so = r3.length;
    L7:
        return this;
    }

    public void vG() {
        this.NB = SystemClock.elapsedRealtime() - this.Jd;
        ae.vG().execute(new AnonymousClass1(this));
    }
}
