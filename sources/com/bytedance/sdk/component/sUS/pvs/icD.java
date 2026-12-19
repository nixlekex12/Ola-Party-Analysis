package com.bytedance.sdk.component.sUS.pvs;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class icD {
    private static volatile List<Object> pvs;

    static {
        pvs = new ArrayList();
    }

    public static void Jd() {
        Jd.pvs.icD();
    }

    public static void NB() {
        Jd r0 = Jd.pvs;
    }

    public static boolean icD() {
        if (so.yiw().mnm() != null) goto L5;
        return true;
    L5:
        if (so.yiw().sUS() == null) goto L11;
        return false;
    L11:
        return true;
    }

    public static List<Object> pvs() {
        return pvs;
    }

    public static void pvs(com.bytedance.sdk.component.sUS.pvs.Jd.pvs r1) {
        Jd.pvs.pvs(r1);
    }

    public static void pvs(pvs r1, Context r2) {
        Jd.pvs.pvs(r1, r2);
    }

    public static void pvs(String r6, List<String> r7, boolean r8, int r9, String r10) {
        pvs(r6, r7, r8, null, r9, r10);
    }

    public static void pvs(String r7, List<String> r8, boolean r9, Map<String, String> r10, int r11, String r12) {
        Jd.pvs.pvs(r7, r8, r9, r10, r11, r12);
    }

    public static void pvs(String r1, boolean r2) {
        Jd.pvs.pvs(r1, r2);
    }

    public static void pvs(boolean r1) {
        Jd.pvs.pvs(r1);
    }

    public static void vG() {
        pvs(false);
        Jd.pvs.pvs();
    }
}
