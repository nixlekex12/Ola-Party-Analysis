package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.content.Intent;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Wyp {
    private static final AtomicBoolean icD = null;
    private static final AtomicInteger pvs = null;

    private static class pvs implements com.bytedance.sdk.component.utils.ny.pvs {
        private static volatile long icD;
        private static final AtomicBoolean pvs = null;

        static {
            pvs = new AtomicBoolean(false);
            icD = -1;
        }

        private pvs() {
        }

        public static void pvs() {
            if (pvs.compareAndSet(false, true) == false) goto L6;
            icD = System.currentTimeMillis();
            com.bytedance.sdk.component.utils.ny.pvs(new pvs(), mnm.pvs());
            return;
        }

        public void icD() {
            com.bytedance.sdk.component.utils.ny.pvs(this);
        }

        @Override // com.bytedance.sdk.component.utils.ny.pvs
        public void pvs(Context r3, Intent r4, boolean r5, int r6) {
            if ((System.currentTimeMillis() - icD) >= 2000) goto L5;
            return;
        L5:
            if (r6 == 0) goto L8;
            Wyp.icD();
            Wyp.icD(qh.pvs(mnm.pvs()));
            icD();
            return;
        }
    }

    static {
        pvs = new AtomicInteger(0);
        icD = new AtomicBoolean(false);
    }

    private static void Jd() {
        if (pvs.getAndIncrement() > 0) goto L6;
        com.bytedance.sdk.openadsdk.utils.ae.pvs().schedule(new AnonymousClass2(), 10000, TimeUnit.MILLISECONDS);
        return;
    }

    static /* synthetic */ void icD() {
        vG();
    }

    static /* synthetic */ void icD(String r0) {
        vG(r0);
    }

    private static boolean icD(JSONObject r0) {
        if (r0 != null) goto L4;
        return false;
    L4:
        if (r0.length() <= 0) goto L9;
        return true;
    L9:
        return false;
    }

    static /* synthetic */ void pvs() {
        Jd();
    }

    public static void pvs(String r3) {
        AtomicBoolean r0 = icD;
        if (r0.compareAndSet(false, true) == true) goto L5;
        return;
    L5:
        if (com.bytedance.sdk.component.utils.mnm.so(mnm.pvs()) == true) goto L8;
        r0.set(false);
        return;
    L8:
        pvs.pvs();
        vG(r3);
    }

    static /* synthetic */ boolean pvs(JSONObject r0) {
        return icD(r0);
    }

    private static void vG() {
        pvs.set(0);
    }

    private static void vG(final String r2) {
        final String r1 = "ipv6";
        com.bytedance.sdk.openadsdk.utils.ae.vG(new AnonymousClass1(r1, r2));
    }
}
