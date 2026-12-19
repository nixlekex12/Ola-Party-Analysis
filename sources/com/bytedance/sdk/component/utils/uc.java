package com.bytedance.sdk.component.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class uc {
    private static String Jd;
    private static boolean NB;
    private static String icD;

    @SuppressLint({"StaticFieldLeak"})
    private static Context pvs;
    private static boolean sUS;
    private static Resources vG;

    static {
    }

    public static int Jd(Context r1, String r2) {
        return pvs(r1, r2, "drawable");
    }

    private static String Jd(Context r1) {
        if (Jd != null) goto L6;
        Jd = r1.getPackageName();
    L6:
        return Jd;
    }

    public static int Mxy(Context r1, String r2) {
        return pvs(r1, r2, RemoteMessageConst.Notification.COLOR);
    }

    public static int NB(Context r1, String r2) {
        return pvs(r1, r2, "id");
    }

    public static int Wyp(Context r1, String r2) {
        return pvs(r1, r2, "anim");
    }

    public static int icD(Context r1, String r2) {
        return pvs(r1, r2, "string");
    }

    private static AssetManager icD(AssetManager r3, String r4) {
    L10:
        pvs(r3, r4);
    L16:
        dX.pvs(r3, "ensureStringBlocks", new Object[0]);     // Catch: Exception -> L13
    L12:
        return r3;
    L4:
        if (r3.getClass().getName().equals("android.content.res.BaiduAssetManager") == false) goto L7;
        Object r0 = Class.forName("android.content.res.BaiduAssetManager").getConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Exception -> L10
    L6:
        AssetManager r1 = (AssetManager) r0;     // Catch: Exception -> L10
        pvs(r1, r4);     // Catch: Exception -> L10
        r3 = r1;
        goto L16
    L7:
        r0 = AssetManager.class.newInstance();     // Catch: Exception -> L10
        goto L6
    }

    public static Resources icD(Context r2) {
        Resources r0 = vG;
        if (r0 != null) goto L6;
        r0 = null;
    L6:
        Context r1 = pvs;
        if (r1 == null) goto L9;
        r0 = r1.getResources();
    L9:
        if (r0 == null) goto L11;
        return r0;
    L11:
        return r2.getResources();
    }

    public static int kj(Context r0, String r1) {
        int r2 = qh(r0, r1);
        return icD(r0).getInteger(r2);
    }

    private static int pvs(Context r2, String r3, String r4) {
        int r0 = icD(r2).getIdentifier(r3, r4, Jd(r2));
        if (r0 == 0) goto L5;
        return r0;
    L5:
        if (NB == true) goto L7;
        vG(r2);
        Resources r1 = icD(r2);
    L9:
        return r1.getIdentifier(r3, r4, Jd(r2));
    L7:
        r1 = r2.getResources();
        goto L9
    }

    public static String pvs(Context r0, String r1) {
        int r2 = icD(r0, r1);
        return icD(r0).getString(r2);
    }

    public static void pvs(Context r0) {
        pvs = r0;
    }

    public static void pvs(String r0) {
        Jd = r0;
    }

    public static boolean pvs(AssetManager r6, String r7) {
        Method r1 = dX.pvs(AssetManager.class, "addAssetPath", new Class[]{String.class});
        if (r1 != null) goto L5;
        r1 = dX.pvs(AssetManager.class, "addAssetPath", new Class[]{String.class});
    L5:
        if (r1 == null) goto L14;
        int r0 = 3;
    L7:
        int r3 = r0 - 1;
        if (r0 < 0) goto L14;
        if (((Integer) r1.invoke(r6, new Object[]{r7})).intValue() == 0) goto L13;
        return true;
    L13:
        r0 = r3;
    L14:
        return false;
    }

    public static int qh(Context r1, String r2) {
        return pvs(r1, r2, "integer");
    }

    public static int sUS(Context r1, String r2) {
        return pvs(r1, r2, "style");
    }

    public static int so(Context r0, String r1) {
        int r2 = Mxy(r0, r1);
        return icD(r0).getColor(r2);
    }

    public static Drawable vG(Context r0, String r1) {
        int r2 = Jd(r0, r1);
        return icD(r0).getDrawable(r2);
    }

    public static synchronized void vG(Context r5) {
        monitor-enter(uc.class);
    L11:
        th = move-exception;
        Log.e("ResourceHelp", "makePluginResources failed", th);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    L5:
        if (TextUtils.isEmpty(icD) == false) goto L8;
        monitor-exit(uc.class);
        return;
    L8:
        Resources r1 = r5.getResources();     // Catch: Throwable -> L11
        vG = new Resources(icD(r1.getAssets(), icD + "/apk/base-1.apk"), r1.getDisplayMetrics(), r1.getConfiguration());     // Catch: Throwable -> L11
        Jd = r5.getPackageName();     // Catch: Throwable -> L11
        NB = true;     // Catch: Throwable -> L11
        monitor-exit(uc.class);
    }

    public static int yiw(Context r1, String r2) {
        return pvs(r1, r2, "dimen");
    }
}
