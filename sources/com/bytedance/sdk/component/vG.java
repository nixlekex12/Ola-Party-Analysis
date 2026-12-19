package com.bytedance.sdk.component;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.GuardedBy;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public class vG {
    private static Object Jd;

    @GuardedBy
    private static volatile Handler icD;
    private static final Object pvs = null;

    @GuardedBy
    private static final LinkedList<Runnable> vG = null;

    private static class pvs extends Handler {
        pvs(Looper r1) {
            super(r1);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r2) {
            if (r2.what != 1) goto L9;
            vG.pvs();     // Catch: OutOfMemoryError -> L6
            return;
        L10:
            return;
        }
    }

    static {
        pvs = new Object();
        vG = new LinkedList();
        Jd = new Object();
    }

    private static Handler icD() {
        if (icD != null) goto L16;
        Object r0 = pvs;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L7:
        if (icD != null) goto L9;
        b r1 = new b("queued-work-looper", -2, "\u200bcom.bytedance.sdk.component.vG", "com.bytedance.sdk.component.vG#icD");     // Catch: Throwable -> L12
        f.h(r1, "\u200bcom.bytedance.sdk.component.vG").start();     // Catch: Throwable -> L12
        icD = new pvs(r1.getLooper());     // Catch: Throwable -> L12
    L9:
        Handler r2 = icD;     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r2;
    L16:
        return icD;
    }

    static /* synthetic */ void pvs() {
        vG();
    }

    public static void pvs(Runnable r4, boolean r5) {
        Handler r0 = icD();     // Catch: OutOfMemoryError -> L13
        Object r1 = pvs;     // Catch: OutOfMemoryError -> L13
        monitor-enter(r1);     // Catch: OutOfMemoryError -> L13
        vG.add(r4);     // Catch: Throwable -> L10
        if (r5 == false) goto L7;
        r0.sendEmptyMessageDelayed(1, 100);     // Catch: Throwable -> L10
    L8:
        monitor-exit(r1);     // Catch: Throwable -> L10
        return;
    L7:
        r0.sendEmptyMessage(1);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;     // Catch: OutOfMemoryError -> L13
    }

    private static void vG() {
        Object r0 = Jd;
        monitor-enter(r0);
        Object r1 = pvs;     // Catch: Throwable -> L19
        monitor-enter(r1);     // Catch: Throwable -> L19
        LinkedList<Runnable> r2 = vG;     // Catch: Throwable -> L16
        LinkedList r3 = (LinkedList) r2.clone();     // Catch: Throwable -> L16
        r2.clear();     // Catch: Throwable -> L16
        icD().removeMessages(1);     // Catch: Throwable -> L16
        monitor-exit(r1);     // Catch: Throwable -> L16
    L9:
        if (r3.size() <= 0) goto L14;
        Iterator r4 = r3.iterator();     // Catch: Throwable -> L19
    L12:
        if (r4.hasNext() == false) goto L14;
        ((Runnable) r4.next()).run();     // Catch: Throwable -> L19
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L19
        return;
    L16:
        th = move-exception;
        throw th;     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }
}
