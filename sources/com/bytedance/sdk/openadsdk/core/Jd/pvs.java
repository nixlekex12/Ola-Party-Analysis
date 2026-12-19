package com.bytedance.sdk.openadsdk.core.Jd;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.settings.sUS;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    private static volatile boolean icD;
    private static volatile pvs pvs;
    private static volatile long vG;
    private final Queue<C0232pvs> Jd;
    private Handler NB;
    private final sUS sUS;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.Jd.pvs$pvs, reason: collision with other inner class name */
    private static class C0232pvs {
        private final String icD;
        private final long pvs;

        private C0232pvs(long r1, String r3) {
            this.pvs = r1;
            this.icD = r3;
        }

        /* synthetic */ C0232pvs(long r1, String r3, AnonymousClass1 r4) {
            this(r1, r3);
        }

        static /* synthetic */ String icD(C0232pvs r0) {
            return r0.icD;
        }

        static /* synthetic */ long pvs(C0232pvs r2) {
            return r2.pvs;
        }
    }

    private pvs() {
        this.Jd = new LinkedList();
        this.sUS = mnm.Jd();
    }

    private synchronized void icD(long r1) {
        monitor-enter(this);
        vG = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    private synchronized boolean icD(String r10) {
        monitor-enter(this);
        long r0 = System.currentTimeMillis();     // Catch: Throwable -> L18
        int r2 = this.sUS.dyT();     // Catch: Throwable -> L18
        long r3 = this.sUS.ZhG();     // Catch: Throwable -> L18
        AnonymousClass1 r6 = null;
        if (this.Jd.size() > 0) goto L6;
    L15:
        Queue<C0232pvs> r4 = this.Jd;     // Catch: Throwable -> L18
        C0232pvs r5 = new C0232pvs(r0, r10, r6);     // Catch: Throwable -> L18
    L14:
        r4.offer(r5);     // Catch: Throwable -> L18
        boolean r11 = false;
    L11:
        monitor-exit(this);
        return r11;
    L6:
        if (this.Jd.size() < r2) goto L15;
        long r7 = Math.abs(r0 - C0232pvs.pvs(this.Jd.peek()));     // Catch: Throwable -> L18
        if (r7 > r3) goto L13;
        icD(r3 - r7);     // Catch: Throwable -> L18
        r11 = true;
        goto L11
    L13:
        this.Jd.poll();     // Catch: Throwable -> L18
        r4 = this.Jd;     // Catch: Throwable -> L18
        r5 = new C0232pvs(r0, r10, r6);     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }

    public static pvs pvs() {
        if (pvs != null) goto L15;
        monitor-enter(pvs.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L9;
        pvs = new pvs();     // Catch: Throwable -> L11
    L9:
        monitor-exit(pvs.class);     // Catch: Throwable -> L11
    L15:
        return pvs;
    }

    private synchronized void pvs(long r3) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.NB != null) goto L6;
        this.NB = new Handler(Looper.getMainLooper());     // Catch: Throwable -> L9
    L6:
        this.NB.postDelayed(new AnonymousClass1(this), r3);     // Catch: Throwable -> L9
        monitor-exit(this);
    }

    static /* synthetic */ void pvs(pvs r0, boolean r1) {
        r0.pvs(r1);
    }

    private synchronized void pvs(boolean r1) {
        monitor-enter(this);
        icD = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized boolean icD() {
        monitor-enter(this);
        boolean r0 = icD;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized boolean pvs(String r3) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (icD(r3) == false) goto L6;
        pvs(true);     // Catch: Throwable -> L10
        pvs(vG);     // Catch: Throwable -> L10
    L7:
        boolean r4 = icD;     // Catch: Throwable -> L10
        monitor-exit(this);
        return r4;
    L6:
        pvs(false);     // Catch: Throwable -> L10
        goto L7
    }

    public synchronized String vG() {
        monitor-enter(this);
        HashMap r0 = new HashMap();     // Catch: Throwable -> L18
        Iterator<C0232pvs> r1 = this.Jd.iterator();     // Catch: Throwable -> L18
    L5:
        if (r1.hasNext() == false) goto L10;
        C0232pvs r2 = r1.next();     // Catch: Throwable -> L18
        if (r0.containsKey(C0232pvs.icD(r2)) == true) goto L8;
        r0.put(C0232pvs.icD(r2), 1);     // Catch: Throwable -> L18
        goto L5
    L8:
        r0.put(C0232pvs.icD(r2), Integer.valueOf(((Integer) r0.get(C0232pvs.icD(r2))).intValue() + 1));     // Catch: Throwable -> L18
        goto L5
    L10:
        Iterator r3 = r0.keySet().iterator();     // Catch: Throwable -> L18
        int r4 = Integer.MIN_VALUE;
        String r5 = "";
    L11:
        if (r3.hasNext() == false) goto L16;
        String r6 = (String) r3.next();     // Catch: Throwable -> L18
        int r7 = ((Integer) r0.get(r6)).intValue();     // Catch: Throwable -> L18
        if (r4 >= r7) goto L11;
        r5 = r6;
        r4 = r7;
        goto L11
    L16:
        monitor-exit(this);
        return r5;
    L18:
        th = move-exception;
        throw th;
    }
}
