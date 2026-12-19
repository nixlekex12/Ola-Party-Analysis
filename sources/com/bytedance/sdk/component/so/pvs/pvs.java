package com.bytedance.sdk.component.so.pvs;

import android.os.Build;
import android.os.Handler;
import com.apm.insight.b.l;
import com.bytedance.sdk.component.utils.dyT;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    private Handler icD;
    private final Jd<icD> pvs;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.so.pvs.pvs$pvs, reason: collision with other inner class name */
    private static class C0220pvs {
        private static final pvs pvs = null;

        static {
            pvs = new pvs(null);
        }

        static /* synthetic */ pvs pvs() {
            return pvs;
        }
    }

    private pvs() {
        this.pvs = Jd.pvs(2);
    }

    /* synthetic */ pvs(AnonymousClass1 r1) {
        this();
    }

    private icD icD(dyT.pvs r4, String r5) {
        b r0 = new b(r5, "\u200bcom.bytedance.sdk.component.so.pvs.pvs", "com.bytedance.sdk.component.so.pvs.pvs#icD");
        f.h(r0, "\u200bcom.bytedance.sdk.component.so.pvs.pvs").start();
        return new icD(r0, r4);
    }

    public static pvs pvs() {
        return C0220pvs.pvs();
    }

    private void pvs(final Handler r4, final Handler r5) {
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        return;
    L5:
        if (a.a(l.a(r4.getLooper())) == false) goto L8;
        r4.removeCallbacksAndMessages(null);
        r4.getLooper().quit();
        return;
    L8:
        r5.postDelayed(new AnonymousClass1(this, r4, r5), 1000);
    }

    static /* synthetic */ void pvs(pvs r0, Handler r1, Handler r2) {
        r0.pvs(r1, r2);
    }

    public Handler icD() {
        if (this.icD != null) goto L15;
        monitor-enter(pvs.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.icD != null) goto L9;
        this.icD = pvs("csj_io_handler");     // Catch: Throwable -> L11
    L9:
        monitor-exit(pvs.class);     // Catch: Throwable -> L11
    L15:
        return this.icD;
    }

    public dyT pvs(dyT.pvs r2, final String r3) {
        icD r0 = (icD) this.pvs.pvs();
        if (r0 == null) goto L6;
        r0.pvs(r2);
        r0.post(new AnonymousClass2(this, r3));
        return r0;
    L6:
        return icD(r2, r3);
    }

    public dyT pvs(String r2) {
        return pvs(null, r2);
    }

    public boolean pvs(dyT r2) {
        if ((r2 instanceof icD) == false) goto L9;
        icD r3 = (icD) r2;
        if (this.pvs.pvs(r3) == true) goto L11;
        r3.icD();
        return true;
    L11:
        return true;
    L9:
        return false;
    }
}
