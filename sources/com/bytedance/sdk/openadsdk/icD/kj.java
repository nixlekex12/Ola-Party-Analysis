package com.bytedance.sdk.openadsdk.icD;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.yy.base.taskexecutor.hook.a;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class kj {
    private static volatile kj pvs;
    private final Executor Jd;
    private icD NB;
    private HandlerThread icD;
    private Map<String, Object> sUS;
    private final Handler vG;

    private static class icD {
        public int icD;
        public int pvs;

        private icD() {
            this.pvs = 300;
            this.icD = 6000;
        }

        public static icD pvs() {
            return new icD();
        }
    }

    private static class pvs implements Serializable, Runnable {
        public String Jd;
        public Map<String, Object> NB;
        public final AtomicBoolean icD;
        public final AtomicInteger pvs;
        public cR vG;

        public pvs(cR r3, String r4, Map<String, Object> r5) {
            this.pvs = new AtomicInteger(0);
            this.icD = new AtomicBoolean(false);
            this.vG = r3;
            this.Jd = r4;
            this.NB = r5;
        }

        public static pvs pvs(cR r1, String r2, Map<String, Object> r3) {
            return new pvs(r1, r2, r3);
        }

        public void icD() {
            this.pvs.incrementAndGet();
        }

        public int pvs() {
            return this.pvs.get();
        }

        public pvs pvs(boolean r2) {
            this.icD.set(r2);
            return this;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.vG != null) goto L5;
            return;
        L5:
            if (TextUtils.isEmpty(this.Jd) == false) goto L8;
            return;
        L8:
            if (this.icD.get() == false) goto L10;
            String r0 = "dpl_success";
        L12:
            if (this.NB != null) goto L14;
            this.NB = new HashMap();
        L14:
            cR r1 = this.vG;
            if (r1 != null) goto L17;
        L25:
            this.NB.put("lifeCycleInit", Boolean.valueOf(com.bytedance.sdk.openadsdk.core.IP.pvs().vG()));
            vG.pvs(this.vG, this.Jd, r0, this.NB);
            return;
        L17:
            if (r1.xyK() != 0) goto L25;
            Map<String, Object> r2 = this.NB;
            cR r3 = this.vG;
            if (r3 != null) goto L21;
        L23:
            boolean r4 = false;
        L24:
            r2.put("auto_click", Boolean.valueOf(r4));
            goto L25
        L21:
            if (r3.Jd() == true) goto L23;
            r4 = true;
            goto L24
        L10:
            r0 = "dpl_failed";
            goto L12
        }
    }

    private kj() {
        this.Jd = a.b("\u200bcom.bytedance.sdk.openadsdk.icD.kj", "com.bytedance.sdk.openadsdk.icD.kj#<init>");
        this.NB = icD.pvs();
        if (this.icD != null) goto L5;
        b r2 = new b("OpenAppSuccEvent_HandlerThread", 10, "\u200bcom.bytedance.sdk.openadsdk.icD.kj", "com.bytedance.sdk.openadsdk.icD.kj#<init>");
        this.icD = r2;
        f.h(r2, "\u200bcom.bytedance.sdk.openadsdk.icD.kj").start();
    L5:
        this.vG = new Handler(this.icD.getLooper(), new AnonymousClass1(this));
    }

    private void icD(pvs r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        boolean r0 = com.bytedance.sdk.openadsdk.core.IP.pvs().Jd();
        boolean r1 = com.bytedance.sdk.openadsdk.core.IP.pvs().pvs(true);
        if (r0 == true) goto L11;
        if (r1 == false) goto L11;
        pvs(r6);
        return;
    L11:
        if (r6.NB != null) goto L13;
        r6.NB = new HashMap();
    L13:
        r6.NB.put("is_background", Boolean.valueOf(r0));
        r6.NB.put("has_focus", Boolean.valueOf(r1));
        vG(r6.pvs(true));
    }

    public static kj pvs() {
        if (pvs != null) goto L15;
        monitor-enter(kj.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L9;
        pvs = new kj();     // Catch: Throwable -> L11
    L9:
        monitor-exit(kj.class);     // Catch: Throwable -> L11
    L15:
        return pvs;
    }

    private void pvs(pvs r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        r4.icD();
        int r0 = r4.pvs();
        icD r1 = this.NB;
        if ((r0 * r1.pvs) <= r1.icD) goto L8;
        vG(r4.pvs(false));
        return;
    L8:
        Message r2 = this.vG.obtainMessage();
        r2.what = 100;
        r2.obj = r4;
        this.vG.sendMessageDelayed(r2, this.NB.pvs);
    }

    static /* synthetic */ void pvs(kj r0, pvs r1) {
        r0.icD(r1);
    }

    private void vG(pvs r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.Jd.execute(r2);
    }

    public kj pvs(Map<String, Object> r1) {
        this.sUS = r1;
        return pvs();
    }

    public void pvs(cR r3, String r4) {
        Message r0 = this.vG.obtainMessage();
        r0.what = 100;
        r0.obj = pvs.pvs(r3, r4, this.sUS);
        r0.sendToTarget();
    }
}
