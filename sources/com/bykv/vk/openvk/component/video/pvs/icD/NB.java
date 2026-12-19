package com.bykv.vk.openvk.component.video.pvs.icD;

import android.annotation.SuppressLint;
import android.content.Context;
import com.bytedance.sdk.component.utils.Ju;

/* JADX INFO: loaded from: classes.dex */
public class NB {
    public static volatile boolean Jd;
    public static volatile Integer Mxy;
    static volatile boolean NB;
    private static volatile com.bykv.vk.openvk.component.video.pvs.icD.icD.vG Wyp;
    static volatile com.bykv.vk.openvk.component.video.pvs.icD.pvs.vG icD;
    static volatile com.bykv.vk.openvk.component.video.pvs.icD.pvs.icD pvs;

    @SuppressLint({"StaticFieldLeak"})
    private static volatile Context qh;
    static volatile boolean sUS;
    public static volatile int so;
    public static final boolean vG = false;
    static volatile int yiw;

    static {
        vG = Ju.Jd();
        NB = true;
        yiw = 0;
        so = 3;
    }

    static /* synthetic */ com.bykv.vk.openvk.component.video.pvs.icD.icD.vG Jd() {
        return Wyp;
    }

    public static com.bykv.vk.openvk.component.video.pvs.icD.pvs.vG icD() {
        return icD;
    }

    public static void icD(boolean r0) {
        sUS = r0;
    }

    public static Context pvs() {
        return qh;
    }

    public static void pvs(int r0) {
        yiw = r0;
    }

    public static void pvs(com.bykv.vk.openvk.component.video.pvs.icD.pvs.vG r1, Context r2) {
        if (r1 == null) goto L14;
        if (r2 == null) goto L14;
        qh = r2.getApplicationContext();
        if (icD == null) goto L8;
        return;
    L8:
        if (pvs != null) goto L12;
        icD = r1;
        Wyp = com.bykv.vk.openvk.component.video.pvs.icD.icD.vG.pvs(r2);
        icD.pvs(new AnonymousClass1());
        sUS r3 = sUS.pvs();
        r3.pvs(r1);
        r3.pvs(Wyp);
        Jd r4 = Jd.vG();
        r4.pvs(r1);
        r4.pvs(Wyp);
        return;
    L12:
        throw null;
    L14:
        throw new IllegalArgumentException("DiskLruCache and Context can't be null !!!");
    }

    public static void pvs(boolean r0) {
        NB = r0;
    }

    public static com.bykv.vk.openvk.component.video.pvs.icD.pvs.icD vG() {
        return pvs;
    }
}
