package com.bytedance.sdk.openadsdk.multipro.Jd;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.sUS.pvs.sUS;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.so;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    public static HashSet<String> pvs;

    static {
        pvs = new AnonymousClass1();
    }

    private static String Jd() {
        return com.bytedance.sdk.openadsdk.multipro.Jd.icD + "/t_sp/";
    }

    private static sUS icD() {
        if (pvs() == false) goto L6;
        return com.bytedance.sdk.openadsdk.multipro.pvs.pvs.pvs(mnm.pvs());
    L6:
        return null;
    L11:
        return null;
    }

    private static String icD(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L7;
        return "";
    L7:
        return "?sp_file_name=".concat(String.valueOf(r1));
    }

    public static String icD(String r3, String r4, String r5) {
        if (pvs() == true) goto L19;
        return r5;
    L19:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L8;
        sUS r0 = icD();     // Catch: Throwable -> L18
        if (r0 == null) goto L17;
        String r6 = r0.pvs(Uri.parse(Jd() + "string/" + r4 + icD(r3)));     // Catch: Throwable -> L18
        if (r6 == null) goto L17;
        if (r6.equals("null") == true) goto L17;
        return r6;
    L8:
        return pvs(vG(), r3, r4, r5);
    L17:
        return r5;
    }

    public static void icD(String r3, String r4) {
        if (pvs() == true) goto L14;
        return;
    L14:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == true) goto L9;
        icD.icD(vG(), r3, r4);     // Catch: Throwable -> L13
        return;
    L9:
        sUS r0 = icD();     // Catch: Throwable -> L13
        if (r0 == null) goto L15;
        r0.pvs(Uri.parse(Jd() + "long/" + r4 + icD(r3)), null, null);     // Catch: Throwable -> L13
        return;
    L15:
        return;
    }

    protected static float pvs(Context r1, String r2, String r3, float r4) {
        String r5 = pvs(r2, r3);
        if (so.NB(r5) == true) goto L5;
        SharedPreferences r6 = icD.pvs(r1, r5);
        if (r6 != null) goto L10;
        return r4;
    L10:
        return r6.getFloat(r3, r4);
    L5:
        return com.bytedance.sdk.component.icD.pvs(r1, r5).pvs(r3, r4);
    }

    protected static int pvs(Context r1, String r2, String r3, int r4) {
        String r5 = pvs(r2, r3);
        if (so.NB(r5) == true) goto L5;
        SharedPreferences r6 = icD.pvs(r1, r5);
        if (r6 != null) goto L10;
        return r4;
    L10:
        return r6.getInt(r3, r4);
    L5:
        return com.bytedance.sdk.component.icD.pvs(r1, r5).pvs(r3, r4);
    }

    public static int pvs(String r3, String r4, int r5) {
        if (pvs() == true) goto L20;
        return r5;
    L20:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L8;
        sUS r0 = icD();     // Catch: Throwable -> L19
        if (r0 == null) goto L18;
        String r6 = r0.pvs(Uri.parse(Jd() + "int/" + r4 + icD(r3)));     // Catch: Throwable -> L19
        if (r6 == null) goto L18;
        if (r6.equals("null") == true) goto L18;
        return Integer.parseInt(r6);
    L8:
        return pvs(vG(), r3, r4, r5);
    L18:
        return r5;
    }

    protected static long pvs(Context r1, String r2, String r3, long r4) {
        String r5 = pvs(r2, r3);
        if (so.NB(r5) == true) goto L5;
        SharedPreferences r6 = icD.pvs(r1, r5);
        if (r6 != null) goto L10;
        return r4;
    L10:
        return r6.getLong(r3, r4);
    L5:
        return com.bytedance.sdk.component.icD.pvs(r1, r5).pvs(r3, r4);
    }

    public static long pvs(String r3, String r4, long r5) {
        if (pvs() == true) goto L20;
        return r5;
    L20:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L8;
        sUS r0 = icD();     // Catch: Throwable -> L19
        if (r0 == null) goto L18;
        String r6 = r0.pvs(Uri.parse(Jd() + "long/" + r4 + icD(r3)));     // Catch: Throwable -> L19
        if (r6 == null) goto L18;
        if (r6.equals("null") == true) goto L18;
        return Long.parseLong(r6);
    L8:
        return pvs(vG(), r3, r4, r5);
    L18:
        return r5;
    }

    protected static String pvs(Context r1, String r2, String r3, String r4) {
        String r5 = pvs(r2, r3);
        if (so.NB(r5) == true) goto L5;
        SharedPreferences r6 = icD.pvs(r1, r5);
        if (r6 != null) goto L10;
        return r4;
    L10:
        return r6.getString(r3, r4);
    L5:
        return com.bytedance.sdk.component.icD.pvs(r1, r5).pvs(r3, r4);
    }

    public static String pvs(String r1, String r2) {
        if (pvs.contains(r2) == false) goto L6;
        return "pag_sp_bad_par";
    L6:
        return r1;
    }

    public static void pvs(String r3) {
        if (pvs() == true) goto L14;
        return;
    L14:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == true) goto L9;
        icD.icD(vG(), r3);     // Catch: Throwable -> L13
        return;
    L9:
        sUS r0 = icD();     // Catch: Throwable -> L13
        if (r0 == null) goto L15;
        r0.pvs(Uri.parse(Jd() + "clean" + icD(r3)), null, null);     // Catch: Throwable -> L13
        return;
    L15:
        return;
    }

    public static synchronized void pvs(String r4, String r5, Boolean r6) {
        monitor-enter(pvs.class);
        if (pvs() == true) goto L23;
        monitor-exit(pvs.class);
        return;
    L23:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == true) goto L13;
        icD.pvs(vG(), r4, r5, r6);     // Catch: Throwable -> L18
        monitor-exit(pvs.class);
        return;
    L13:
        sUS r1 = icD();     // Catch: Throwable -> L18
        if (r1 == null) goto L16;
        Uri r7 = Uri.parse(Jd() + "boolean/" + r5 + icD(r4));     // Catch: Throwable -> L18
        ContentValues r8 = new ContentValues();     // Catch: Throwable -> L18
        r8.put("value", r6);     // Catch: Throwable -> L18
        r1.pvs(r7, r8, null, null);     // Catch: Throwable -> L18
    L16:
        monitor-exit(pvs.class);
        return;
    L19:
        return;
    L20:
        th = move-exception;
        throw th;
    }

    public static synchronized void pvs(String r4, String r5, Float r6) {
        monitor-enter(pvs.class);
        if (pvs() == true) goto L23;
        monitor-exit(pvs.class);
        return;
    L23:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == true) goto L13;
        icD.pvs(vG(), r4, r5, r6);     // Catch: Throwable -> L18
        monitor-exit(pvs.class);
        return;
    L13:
        sUS r1 = icD();     // Catch: Throwable -> L18
        if (r1 == null) goto L16;
        Uri r7 = Uri.parse(Jd() + "float/" + r5 + icD(r4));     // Catch: Throwable -> L18
        ContentValues r8 = new ContentValues();     // Catch: Throwable -> L18
        r8.put("value", r6);     // Catch: Throwable -> L18
        r1.pvs(r7, r8, null, null);     // Catch: Throwable -> L18
    L16:
        monitor-exit(pvs.class);
        return;
    L19:
        return;
    L20:
        th = move-exception;
        throw th;
    }

    public static synchronized void pvs(String r4, String r5, Integer r6) {
        monitor-enter(pvs.class);
        if (pvs() == true) goto L23;
        monitor-exit(pvs.class);
        return;
    L23:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == true) goto L13;
        icD.pvs(vG(), r4, r5, r6);     // Catch: Throwable -> L18
        monitor-exit(pvs.class);
        return;
    L13:
        sUS r1 = icD();     // Catch: Throwable -> L18
        if (r1 == null) goto L16;
        Uri r7 = Uri.parse(Jd() + "int/" + r5 + icD(r4));     // Catch: Throwable -> L18
        ContentValues r8 = new ContentValues();     // Catch: Throwable -> L18
        r8.put("value", r6);     // Catch: Throwable -> L18
        r1.pvs(r7, r8, null, null);     // Catch: Throwable -> L18
    L16:
        monitor-exit(pvs.class);
        return;
    L19:
        return;
    L20:
        th = move-exception;
        throw th;
    }

    public static synchronized void pvs(String r4, String r5, Long r6) {
        monitor-enter(pvs.class);
        if (pvs() == true) goto L23;
        monitor-exit(pvs.class);
        return;
    L23:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == true) goto L13;
        icD.pvs(vG(), r4, r5, r6);     // Catch: Throwable -> L18
        monitor-exit(pvs.class);
        return;
    L13:
        sUS r1 = icD();     // Catch: Throwable -> L18
        if (r1 == null) goto L16;
        Uri r7 = Uri.parse(Jd() + "long/" + r5 + icD(r4));     // Catch: Throwable -> L18
        ContentValues r8 = new ContentValues();     // Catch: Throwable -> L18
        r8.put("value", r6);     // Catch: Throwable -> L18
        r1.pvs(r7, r8, null, null);     // Catch: Throwable -> L18
    L16:
        monitor-exit(pvs.class);
        return;
    L19:
        return;
    L20:
        th = move-exception;
        throw th;
    }

    public static synchronized void pvs(String r4, String r5, String r6) {
        monitor-enter(pvs.class);
        if (pvs() == true) goto L23;
        monitor-exit(pvs.class);
        return;
    L23:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == true) goto L13;
        icD.pvs(vG(), r4, r5, r6);     // Catch: Throwable -> L18
        monitor-exit(pvs.class);
        return;
    L13:
        sUS r1 = icD();     // Catch: Throwable -> L18
        if (r1 == null) goto L16;
        Uri r7 = Uri.parse(Jd() + "string/" + r5 + icD(r4));     // Catch: Throwable -> L18
        ContentValues r8 = new ContentValues();     // Catch: Throwable -> L18
        r8.put("value", r6);     // Catch: Throwable -> L18
        r1.pvs(r7, r8, null, null);     // Catch: Throwable -> L18
    L16:
        monitor-exit(pvs.class);
        return;
    L19:
        return;
    L20:
        th = move-exception;
        throw th;
    }

    public static boolean pvs() {
        if (mnm.pvs() != null) goto L6;
        Ju.icD("The context of SPHelper is null, please initialize sdk in main process");
        return false;
    L6:
        return true;
    }

    protected static boolean pvs(Context r1, String r2, String r3, boolean r4) {
        String r5 = pvs(r2, r3);
        if (so.NB(r5) == true) goto L5;
        SharedPreferences r6 = icD.pvs(r1, r5);
        if (r6 != null) goto L10;
        return r4;
    L10:
        return r6.getBoolean(r3, r4);
    L5:
        return com.bytedance.sdk.component.icD.pvs(r1, r5).pvs(r3, r4);
    }

    public static boolean pvs(String r3, String r4, boolean r5) {
        if (pvs() == true) goto L20;
        return r5;
    L20:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L8;
        sUS r0 = icD();     // Catch: Throwable -> L19
        if (r0 == null) goto L18;
        String r6 = r0.pvs(Uri.parse(Jd() + "boolean/" + r4 + icD(r3)));     // Catch: Throwable -> L19
        if (r6 == null) goto L18;
        if (r6.equals("null") == true) goto L18;
        return Boolean.parseBoolean(r6);
    L8:
        return pvs(vG(), r3, r4, r5);
    L18:
        return r5;
    }

    private static Context vG() {
        return mnm.pvs();
    }
}
