package com.bytedance.sdk.component.sUS.pvs.icD;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.sUS.pvs.pvs.NB;
import com.bytedance.sdk.component.sUS.pvs.so;

/* JADX INFO: loaded from: classes.dex */
public class pvs {
    public static boolean Jd() {
        NB r0 = so.yiw().Jd();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r0.NB()) == true) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean NB() {
        NB r0 = so.yiw().Jd();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r0.vG()) == true) goto L10;
        return true;
    L10:
        return false;
    }

    private static long icD(int r13, Context r14) {
        if (r14 == null) goto L4;
        Runtime r15 = Runtime.getRuntime();
        long r0 = r15.freeMemory() / 1048576;
        long r6 = (r15.maxMemory() / 1048576) - (r15.totalMemory() / 1048576);
        if (r6 <= 0) goto L8;
        long r1 = ((r0 + r6) - 10) / 2;
        if (r1 > 2) goto L20;
        return 1;
    L20:
        if (r1 > 10) goto L24;
        return Math.min(r13, 10);
    L24:
        return Math.min(r1 * 10, r13);
    L8:
        if (r0 > 2) goto L11;
        return 1;
    L11:
        if (r0 > 10) goto L15;
        return Math.min(r13, 10);
    L15:
        return Math.min((r0 / 2) * 10, r13);
    L4:
        return r13;
    }

    public static boolean icD() {
        NB r0 = so.yiw().Jd();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r0.icD()) == true) goto L10;
        return true;
    L10:
        return false;
    }

    public static long pvs(int r0, Context r1) {
        return icD(r0, r1);
    }

    public static boolean pvs() {
        NB r0 = so.yiw().Jd();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r0.pvs()) == true) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean sUS() {
        NB r0 = so.yiw().Jd();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r0.sUS()) == true) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean vG() {
        NB r0 = so.yiw().Jd();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r0.Jd()) == true) goto L10;
        return true;
    L10:
        return false;
    }
}
