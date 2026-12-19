package com.bytedance.sdk.openadsdk.kj;

import com.yy.base.taskexecutor.hook.a;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class icD {
    private int Jd;
    private pvs NB;
    private so icD;
    private ScheduledExecutorService pvs;
    private long vG;

    public interface pvs {
    }

    public icD(so r1, int r2) {
        this.icD = r1;
        this.Jd = r2;
    }

    static /* synthetic */ so Jd(icD r0) {
        return r0.icD;
    }

    static /* synthetic */ pvs NB(icD r0) {
        return r0.NB;
    }

    static /* synthetic */ int icD(icD r0) {
        return r0.Jd;
    }

    static /* synthetic */ long pvs(icD r2) {
        return r2.vG;
    }

    static /* synthetic */ ScheduledExecutorService vG(icD r0) {
        return r0.pvs;
    }

    public boolean icD() {
        ScheduledExecutorService r0 = this.pvs;
        if (r0 != null) goto L5;
        return true;
    L5:
        return r0.isShutdown();
    }

    public void pvs() {
        ScheduledExecutorService r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.shutdown();
        return;
    }

    public void pvs(int r11) {
        ScheduledExecutorService r3 = a.f(1, "\u200bcom.bytedance.sdk.openadsdk.kj.icD", "com.bytedance.sdk.openadsdk.kj.icD#pvs");
        this.pvs = r3;
        r3.scheduleAtFixedRate(new AnonymousClass1(this), 0, r11, TimeUnit.MILLISECONDS);
    }

    public void pvs(long r1) {
        this.vG = r1;
    }
}
