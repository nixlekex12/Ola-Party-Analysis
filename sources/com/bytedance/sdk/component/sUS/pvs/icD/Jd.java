package com.bytedance.sdk.component.sUS.pvs.icD;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.component.sUS.pvs.NB;
import com.bytedance.sdk.component.sUS.pvs.so;
import com.yy.base.taskexecutor.hook.f;
import java.util.Comparator;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class Jd {
    public static final com.bytedance.sdk.component.sUS.pvs.icD.pvs.pvs Jd = null;
    public static final AtomicLong NB = null;
    public static final Jd pvs = null;
    public static final AtomicLong sUS = null;
    public static long so;
    public static final long yiw = 0;
    private volatile com.bytedance.sdk.component.sUS.pvs.icD.vG.vG Mxy;
    private volatile Handler Wyp;
    public volatile boolean icD;
    private final PriorityBlockingQueue<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> kj;
    private final Comparator<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> qh;
    public volatile boolean vG;

    static {
        pvs = new Jd();
        Jd = new com.bytedance.sdk.component.sUS.pvs.icD.pvs.pvs();
        NB = new AtomicLong(0);
        sUS = new AtomicLong(0);
        yiw = System.currentTimeMillis();
        so = 0;
    }

    private Jd() {
        Comparator<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r0 = new AnonymousClass1(this);
        this.qh = r0;
        this.kj = new PriorityBlockingQueue(8, r0);
    }

    private int pvs(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r13, com.bytedance.sdk.component.sUS.pvs.Jd.pvs r14) {
        if (r13 != null) goto L8;
        if (r14 != null) goto L6;
        return 0;
    L6:
        return -1;
    L8:
        if (r14 != null) goto L12;
        return 1;
    L12:
        if (r13.NB() != r14.NB()) goto L41;
        if (r13.pvs() == null) goto L16;
        long r4 = r13.pvs().pvs();
        long r6 = r13.pvs().icD();
    L18:
        if (r14.pvs() == null) goto L20;
        long r8 = r14.pvs().pvs();
        long r15 = r14.pvs().icD();
    L22:
        if (r4 != 0) goto L24;
    L39:
        return 0;
    L24:
        if (r8 == 0) goto L39;
        long r5 = r4 - r8;
        if (Math.abs(r5) <= 2147483647L) goto L29;
        return 0;
    L29:
        if (r5 != 0) goto L38;
        if (r6 != 0) goto L33;
    L36:
        return 0;
    L33:
        if (r15 == 0) goto L36;
        return (int) (r6 - r15);
    L38:
        return (int) r5;
    L20:
        r15 = 0;
        r8 = 0;
        goto L22
    L16:
        r4 = 0;
        r6 = 0;
        goto L18
    L41:
        return r13.NB() - r14.NB();
    }

    static /* synthetic */ int pvs(Jd r0, com.bytedance.sdk.component.sUS.pvs.Jd.pvs r1, com.bytedance.sdk.component.sUS.pvs.Jd.pvs r2) {
        return r0.pvs(r1, r2);
    }

    private void pvs(NB r3, long r4) {
        com.bytedance.sdk.component.sUS.pvs.icD.vG.vG r0 = this.Mxy;
        if (r3 == null) goto L8;
        if (r0 == null) goto L9;
        com.bytedance.sdk.component.sUS.pvs.icD.pvs.pvs r1 = Jd;
        r0.pvs(r3.pvs(r1.icD(r4)), true);
        r1.yWX();
        return;
    L9:
        return;
    }

    private void pvs(final NB r9, com.bytedance.sdk.component.sUS.pvs.Jd.pvs r10) {
        if (r9 == null) goto L28;
        if (r9.yiw() == false) goto L29;
        long r0 = 0;
        if (r10 != null) goto L8;
    L10:
        final long r6 = r0;
        if (r6 != 1) goto L13;
        so = System.currentTimeMillis();     // Catch: Exception -> L25
    L13:
        AtomicLong r11 = Jd.rW();     // Catch: Exception -> L25
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(r11, 1);     // Catch: Exception -> L25
        if (r11.get() == 200) goto L16;
        return;
    L16:
        if (Looper.getMainLooper() != Looper.myLooper()) goto L23;
        Executor r12 = r9.Jd();     // Catch: Exception -> L25
        if (r12 != null) goto L20;
        r12 = r9.NB();     // Catch: Exception -> L25
    L20:
        if (r12 == null) goto L27;
        final String r4 = "report";
        r12.execute(new AnonymousClass2(this, r4, r9, r6));     // Catch: Exception -> L25
        return;
    L27:
        return;
    L23:
        pvs(r9, r6);     // Catch: Exception -> L25
        return;
    L8:
        if (r10.pvs() == null) goto L10;
        r0 = r10.pvs().icD();     // Catch: Exception -> L25
        goto L10
    L29:
        return;
    L31:
        return;
    }

    static /* synthetic */ void pvs(Jd r0, NB r1, long r2) {
        r0.pvs(r1, r2);
    }

    public boolean Jd() {
    L17:
        th = move-exception;
        th.getMessage();
        return false;
    L3:
        if (this.Mxy == null) goto L5;
        return false;
    L5:
        if (com.bytedance.sdk.component.sUS.pvs.icD.icD() == true) goto L25;
        monitor-enter(this);     // Catch: Throwable -> L17
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L8:
        if (this.Mxy != null) goto L12;
        this.Mxy = new com.bytedance.sdk.component.sUS.pvs.icD.vG.vG(this.kj);     // Catch: Throwable -> L14
        f.h(this.Mxy, "\u200bcom.bytedance.sdk.component.sUS.pvs.icD.Jd").start();     // Catch: Throwable -> L14
        monitor-exit(this);     // Catch: Throwable -> L14
        return true;
    L12:
        monitor-exit(this);     // Catch: Throwable -> L17
        return false;
    L25:
        return false;
    }

    public void NB() {
        com.bytedance.sdk.component.sUS.pvs.vG.icD.pvs(Jd.cRf(), 1);
        final com.bytedance.sdk.component.sUS.pvs.icD.vG.vG r0 = this.Mxy;
        if (Looper.myLooper() != Looper.getMainLooper()) goto L12;
        NB r1 = so.yiw().mnm();
        if (r1 == null) goto L15;
        Executor r2 = r1.Jd();
        if (r2 != null) goto L9;
        r2 = r1.NB();
    L9:
        if (r2 == null) goto L16;
        final String r3 = "flush";
        r2.execute(new AnonymousClass3(this, r3, r0));
        return;
    L16:
        return;
    L15:
        return;
    L12:
        if (r0 == null) goto L17;
        r0.vG(2);
        return;
    }

    public void icD() {
        Jd();
        NB();
    }

    public PriorityBlockingQueue<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> pvs() {
        return this.kj;
    }

    public void pvs(Handler r1) {
        this.Wyp = r1;
    }

    public void pvs(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r3, int r4) {
        Jd();
        NB r5 = so.yiw().mnm();
        com.bytedance.sdk.component.sUS.pvs.icD.vG.vG r0 = this.Mxy;
        if (r0 == null) goto L10;
        pvs(r5, r3);
        if (r3.NB() != 4) goto L7;
        boolean r6 = true;
    L8:
        r0.pvs(r3, r6);
        return;
    L7:
        r6 = false;
        goto L8
    }

    public void vG() {
        if (this.Mxy != null) goto L5;
        return;
    L5:
        if (this.Mxy.isAlive() == false) goto L23;
        monitor-enter(this);
    L17:
        th = move-exception;
        throw th;
    L8:
        if (this.Mxy != null) goto L10;
    L15:
        monitor-exit(this);     // Catch: Throwable -> L17
        return;
    L10:
        if (this.Mxy.isAlive() == false) goto L15;
        if (this.Wyp == null) goto L14;
        this.Wyp.removeCallbacksAndMessages(null);     // Catch: Throwable -> L17
    L14:
        this.Mxy.pvs(false);     // Catch: Throwable -> L17
        this.Mxy.quitSafely();     // Catch: Throwable -> L17
        this.Mxy = null;     // Catch: Throwable -> L17
        goto L15
    }
}
