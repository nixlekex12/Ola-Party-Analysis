package com.bytedance.sdk.openadsdk.mnm.pvs;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.sdk.component.utils.Ju;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;

/* JADX INFO: loaded from: classes2.dex */
public class yiw {
    private static HandlerThread icD;
    private static pvs pvs;

    private static class pvs extends Handler {
        public pvs(Looper r1) {
            super(r1);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r3) {
            icD r4 = (icD) r3.obj;
            if (r4 != null) goto L5;
            return;
        L5:
            int r0 = r4.icD();
            if (r0 != 1) goto L9;
            r4.yiw();
        L12:
            if (r4.Mxy() == false) goto L16;
        L13:
            NB.icD(r4.qh());
            return;
        L16:
            if (r4.kj() == false) goto L19;
            pvs(r4);
            return;
        L19:
            return;
        L9:
            if (r0 != 2) goto L13;
            r4.so();
            goto L12
        }

        public void pvs(icD r5) {
            if (r5 != null) goto L4;
            return;
        L4:
            int r0 = r5.qh().intValue();
            if (hasMessages(r0) == true) goto L8;
            Message r1 = Message.obtain();
            r1.what = r0;
            r1.obj = r5;
            sendMessageDelayed(r1, r5.sUS());
            return;
        }
    }

    public yiw() {
    }

    public static void icD() {
        if (pvs == null) goto L28;
        return;
    L28:
        HandlerThread r0 = icD;     // Catch: Throwable -> L23
        if (r0 == null) goto L12;
        if (r0.isAlive() == false) goto L12;
        return;
    L12:
        monitor-enter(yiw.class);     // Catch: Throwable -> L23
        HandlerThread r1 = icD;     // Catch: Throwable -> L20
        if (r1 != null) goto L16;
    L17:
        b r2 = new b("csj_MRC", "\u200bcom.bytedance.sdk.openadsdk.mnm.pvs.yiw", "com.bytedance.sdk.openadsdk.mnm.pvs.yiw#icD");     // Catch: Throwable -> L20
        icD = r2;     // Catch: Throwable -> L20
        f.h(r2, "\u200bcom.bytedance.sdk.openadsdk.mnm.pvs.yiw").start();     // Catch: Throwable -> L20
        pvs = new pvs(icD.getLooper());     // Catch: Throwable -> L20
    L18:
        monitor-exit(yiw.class);     // Catch: Throwable -> L20
        return;
    L16:
        if (r1.isAlive() == true) goto L18;
    L20:
        th = move-exception;
        throw th;     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        Ju.pvs("MRC", th.getMessage());
    }

    public static void icD(icD r1) {
        if (r1 != null) goto L5;
        return;
    L5:
        if (pvs == null) goto L13;
        int r2 = r1.qh().intValue();     // Catch: Exception -> L10
        if (pvs.hasMessages(r2) == false) goto L14;
        pvs.removeMessages(r2);     // Catch: Exception -> L10
        return;
    L14:
        return;
    L15:
        return;
    }

    public static void pvs() {
    }

    public static void pvs(icD r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        icD();
        pvs r0 = pvs;
        if (r0 == null) goto L8;
        r0.pvs(r1);
        return;
    }
}
