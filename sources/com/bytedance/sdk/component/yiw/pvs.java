package com.bytedance.sdk.component.yiw;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.sdk.component.icD.pvs.qh;
import com.bytedance.sdk.component.icD.pvs.so;
import com.bytedance.sdk.component.utils.cR;
import com.bytedance.sdk.component.yiw.Jd.vG;
import com.bytedance.sdk.component.yiw.icD.Jd;
import com.bytedance.sdk.component.yiw.vG.yiw;
import com.huawei.hms.android.HwBuildEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    private yiw icD;
    private qh pvs;
    private int vG;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.yiw.pvs$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.yiw.pvs$pvs, reason: collision with other inner class name */
    public static final class C0224pvs {
        boolean Jd;
        final List<so> NB;
        int icD;
        int pvs;
        private Set<String> sUS;
        int vG;
        private Bundle yiw;

        public C0224pvs() {
            this.Jd = true;
            this.NB = new ArrayList();
            this.pvs = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
            this.icD = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
            this.vG = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
        }

        static /* synthetic */ Set icD(C0224pvs r0) {
            return r0.sUS;
        }

        private static int pvs(String r5, long r6, TimeUnit r8) {
            if (r6 < 0) goto L20;
            if (r8 == null) goto L18;
            long r7 = r8.toMillis(r6);
            if (r7 > 2147483647L) goto L16;
            if (r7 != 0) goto L14;
            if (r6 <= 0) goto L14;
            throw new IllegalArgumentException(r5 + " too small.");
        L14:
            return (int) r7;
        L16:
            throw new IllegalArgumentException(r5 + " too large.");
        L18:
            throw new NullPointerException("unit == null");
        L20:
            throw new IllegalArgumentException(r5 + " < 0");
        }

        static /* synthetic */ Bundle pvs(C0224pvs r0) {
            return r0.yiw;
        }

        public C0224pvs icD(long r2, TimeUnit r4) {
            this.icD = pvs("timeout", r2, r4);
            return this;
        }

        public C0224pvs pvs(long r2, TimeUnit r4) {
            this.pvs = pvs("timeout", r2, r4);
            return this;
        }

        public C0224pvs pvs(boolean r1) {
            this.Jd = r1;
            return this;
        }

        public pvs pvs() {
            return new pvs(this, null);
        }

        public C0224pvs vG(long r2, TimeUnit r4) {
            this.vG = pvs("timeout", r2, r4);
            return this;
        }
    }

    private pvs(C0224pvs r5) {
        qh.pvs r0 = new qh.pvs();
        long r1 = r5.pvs;
        TimeUnit r3 = TimeUnit.MILLISECONDS;
        qh.pvs r2 = r0.pvs(r1, r3).vG(r5.vG, r3).icD(r5.icD, r3);
        if (r5.Jd == false) goto L5;
        yiw r4 = new yiw();
        this.icD = r4;
        r2.pvs(r4);
    L5:
        List<so> r6 = r5.NB;
        if (r6 == null) goto L14;
        if (r6.size() <= 0) goto L14;
        Iterator<so> r7 = r5.NB.iterator();
    L11:
        if (r7.hasNext() == false) goto L14;
        r2.pvs(r7.next());
    L14:
        if (C0224pvs.pvs(r5) == null) goto L16;
        C0224pvs.pvs(r5);
    L16:
        C0224pvs.icD(r5);
        this.pvs = r2.pvs();
    }

    /* synthetic */ pvs(C0224pvs r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static void pvs() {
        vG.pvs(vG.pvs.pvs);
    }

    private static boolean pvs(Context r1) {
        String r2 = cR.icD(r1);
        if (r2 != null) goto L5;
        return false;
    L5:
        if (r2.endsWith(":push") == false) goto L7;
        return true;
    L7:
        if (r2.endsWith(":pushservice") == false) goto L13;
        return true;
    L13:
        return false;
    }

    public com.bytedance.sdk.component.yiw.icD.pvs Jd() {
        return new com.bytedance.sdk.component.yiw.icD.pvs(this.pvs);
    }

    public qh NB() {
        return this.pvs;
    }

    public Jd icD() {
        return new Jd(this.pvs);
    }

    public void pvs(Context r2, boolean r3) {
        com.bytedance.sdk.component.yiw.vG.pvs.icD(true);
        if (pvs(r2) == false) goto L5;
    L7:
        com.bytedance.sdk.component.yiw.vG.so.pvs().pvs(this.vG, r2).Jd();
        com.bytedance.sdk.component.yiw.vG.so.pvs().pvs(this.vG, r2).pvs();
    L9:
        if (cR.pvs(r2) == true) goto L11;
        return;
    L11:
        com.bytedance.sdk.component.yiw.vG.so.pvs().pvs(this.vG, r2).Jd();
        com.bytedance.sdk.component.yiw.vG.so.pvs().pvs(this.vG, r2).pvs();
        return;
    L5:
        if (cR.pvs(r2) == true) goto L9;
        if (r3 == false) goto L9;
        goto L7
    }

    public void pvs(Context r3, boolean r4, com.bytedance.sdk.component.yiw.vG.icD r5) {
        if (r3 == null) goto L12;
        if (r5 == null) goto L10;
        int r0 = r5.pvs();
        this.vG = r0;
        yiw r1 = this.icD;
        if (r1 == null) goto L7;
        r1.pvs(r0);
    L7:
        com.bytedance.sdk.component.yiw.vG.so.pvs().pvs(this.vG).pvs(r4);
        com.bytedance.sdk.component.yiw.vG.so.pvs().pvs(this.vG).pvs(r5);
        com.bytedance.sdk.component.yiw.vG.so.pvs().pvs(this.vG).pvs(r3, cR.pvs(r3));
        return;
    L10:
        throw new IllegalArgumentException("tryInitAdTTNet ITTAdNetDepend is null");
    L12:
        throw new IllegalArgumentException("tryInitAdTTNet context is null");
    }

    public com.bytedance.sdk.component.yiw.icD.icD vG() {
        return new com.bytedance.sdk.component.yiw.icD.icD(this.pvs);
    }
}
