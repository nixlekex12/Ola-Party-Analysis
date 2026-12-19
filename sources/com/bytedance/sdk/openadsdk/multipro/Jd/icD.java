package com.bytedance.sdk.openadsdk.multipro.Jd;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.core.so;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
class icD {
    private static SoftReference<ConcurrentHashMap<String, Map<String, Object>>> pvs;

    private static Object icD(Context r3, String r4, String r5, String r6) {
        String r7 = pvs(r4);
        if (pvs(r3, r7, r5) == true) goto L6;
        return null;
    L6:
        if (r6.equalsIgnoreCase("string") == false) goto L10;
        return pvs.pvs(r3, r7, r5, null);
    L10:
        if (r6.equalsIgnoreCase("boolean") == false) goto L14;
        return Boolean.valueOf(pvs.pvs(r3, r7, r5, false));
    L14:
        if (r6.equalsIgnoreCase("int") == false) goto L18;
        return Integer.valueOf(pvs.pvs(r3, r7, r5, 0));
    L18:
        if (r6.equalsIgnoreCase("long") == false) goto L22;
        return Long.valueOf(pvs.pvs(r3, r7, r5, 0));
    L22:
        if (r6.equalsIgnoreCase("float") == false) goto L26;
        return Float.valueOf(pvs.pvs(r3, r7, r5, 0.0f));
    L26:
        if (r6.equalsIgnoreCase("string_set") == true) goto L28;
        return null;
    L28:
        return pvs.pvs(r3, r7, r5, null);
    }

    static void icD(Context r1, String r2) {
        if (so.NB(r2) == false) goto L7;
        com.bytedance.sdk.component.icD.pvs(r1, r2).icD().pvs().apply();
    L5:
        icD(r2);
        return;
    L7:
        SharedPreferences r3 = pvs(r1, r2);
        if (r3 != null) goto L10;
        return;
    L10:
        SharedPreferences.Editor r4 = r3.edit();
        r4.clear();
        r4.apply();
        goto L5
    }

    public static void icD(Context r1, String r2, String r3) {
        String r4 = pvs.pvs(r2, r3);     // Catch: Throwable -> L20
        if (so.NB(r4) == false) goto L6;
        com.bytedance.sdk.component.icD.pvs(r1, r4).icD().pvs(r3).apply();     // Catch: Throwable -> L20
        return;
    L6:
        SharedPreferences r5 = pvs(r1, r4);     // Catch: Throwable -> L20
        if (r5 != null) goto L9;
        return;
    L9:
        SharedPreferences.Editor r6 = r5.edit();     // Catch: Throwable -> L20
        r6.remove(r3);     // Catch: Throwable -> L20
        r6.apply();     // Catch: Throwable -> L20
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> r7 = pvs;     // Catch: Throwable -> L20
        if (r7 != null) goto L12;
        return;
    L12:
        if (r7.get() == null) goto L23;
        String r8 = pvs(r4);     // Catch: Throwable -> L20
        Map<String, Object> r9 = pvs.get().get(r8);     // Catch: Throwable -> L20
        if (r9 != null) goto L16;
        return;
    L16:
        if (r9.size() == 0) goto L25;
        r9.remove(r3);     // Catch: Throwable -> L20
        return;
    L25:
        return;
    L23:
        return;
    }

    private static void icD(String r1) {
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> r0 = pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.get() == null) goto L11;
        Map<String, Object> r2 = pvs.get().get(pvs(r1));
        if (r2 == null) goto L12;
        r2.clear();
        return;
    L12:
        return;
    }

    @Nullable
    public static SharedPreferences pvs(Context r3, String r4) {
        if (r3 != null) goto L11;
        return null;
    L11:
        return r3.getSharedPreferences(pvs(r4), 0);
    L8:
        th = move-exception;
        Ju.pvs("SPMultiHelperImpl", new Object[]{"getSharedPreferences error ", th.getMessage()});
        return null;
    }

    private static Object pvs(String r1, String r2) {
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> r0 = pvs;
        if (r0 == null) goto L10;
        ConcurrentHashMap<String, Map<String, Object>> r3 = r0.get();
        if (r3 == null) goto L12;
        Map<String, Object> r4 = r3.get(pvs(r1));
        if (r4 != null) goto L9;
        return null;
    L9:
        return r4.get(r2);
    L12:
        return null;
    L10:
        return null;
    }

    static String pvs(Context r1, String r2, String r3, String r4) {
        Object r0 = pvs(r2, r3);
        if (r0 != null) goto L5;
        Object r5 = icD(r1, r2, r3, r4);
        pvs(r2, r3, r5);
        return String.valueOf(r5);
    L5:
        return String.valueOf(r0);
    }

    private static String pvs(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L6;
        return "sphelper_ttopenadsdk";
    L6:
        return r1;
    }

    static synchronized <T> void pvs(Context r2, String r3, String r4, T r5) {
        monitor-enter(icD.class);
        String r6 = pvs.pvs(r3, r4);     // Catch: Throwable -> L24
        if (so.NB(r6) == false) goto L13;
        com.bytedance.sdk.component.icD r7 = com.bytedance.sdk.component.icD.pvs(r2, r6);     // Catch: Throwable -> L24
        if (r5.equals(pvs(r6, r4)) == false) goto L10;
        monitor-exit(icD.class);
        return;
    L10:
        com.bytedance.sdk.component.icD.vG r8 = r7.icD();     // Catch: Throwable -> L24
        pvs(r8, r4, r5);     // Catch: Throwable -> L24
        r8.apply();     // Catch: Throwable -> L24
        pvs(r6, r4, r5);     // Catch: Throwable -> L24
        monitor-exit(icD.class);
        return;
    L13:
        SharedPreferences r9 = pvs(r2, r6);     // Catch: Throwable -> L24
        if (r9 != null) goto L18;
        monitor-exit(icD.class);
        return;
    L18:
        if (r5.equals(pvs(r6, r4)) == false) goto L21;
        monitor-exit(icD.class);
        return;
    L21:
        SharedPreferences.Editor r10 = r9.edit();     // Catch: Throwable -> L24
        pvs(r10, r4, r5);     // Catch: Throwable -> L24
        r10.apply();     // Catch: Throwable -> L24
        pvs(r6, r4, r5);     // Catch: Throwable -> L24
        monitor-exit(icD.class);
        return;
    L24:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected static <T> void pvs(SharedPreferences.Editor r2, String r3, T r4) {
        if ((r4 instanceof Integer) == false) goto L6;
        r2.putInt(r3, ((Integer) r4).intValue());
    L6:
        if ((r4 instanceof Long) == false) goto L9;
        r2.putLong(r3, ((Long) r4).longValue());
    L9:
        if ((r4 instanceof Float) == false) goto L12;
        r2.putFloat(r3, ((Float) r4).floatValue());
    L12:
        if ((r4 instanceof Boolean) == false) goto L15;
        r2.putBoolean(r3, ((Boolean) r4).booleanValue());
    L15:
        if ((r4 instanceof String) == false) goto L18;
        r2.putString(r3, (String) r4);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected static <T> void pvs(com.bytedance.sdk.component.icD.vG r2, String r3, T r4) {
        if ((r4 instanceof Integer) == false) goto L6;
        r2.pvs(r3, ((Integer) r4).intValue());
    L6:
        if ((r4 instanceof Long) == false) goto L9;
        r2.pvs(r3, ((Long) r4).longValue());
    L9:
        if ((r4 instanceof Float) == false) goto L12;
        r2.pvs(r3, ((Float) r4).floatValue());
    L12:
        if ((r4 instanceof Boolean) == false) goto L15;
        r2.pvs(r3, ((Boolean) r4).booleanValue());
    L15:
        if ((r4 instanceof String) == false) goto L18;
        r2.pvs(r3, (String) r4);
        return;
    }

    private static void pvs(String r2, String r3, Object r4) {
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> r0 = pvs;
        if (r0 != null) goto L5;
    L6:
        pvs = new SoftReference(new ConcurrentHashMap());
    L7:
        String r5 = pvs(r2);
        ConcurrentHashMap<String, Map<String, Object>> r1 = pvs.get();
        if (r1.get(r5) != null) goto L10;
        r1.put(r5, new HashMap());
    L10:
        r1.get(r5).put(r3, r4);
        return;
    L5:
        if (r0.get() != null) goto L7;
        goto L6
    }

    static boolean pvs(Context r1, String r2, String r3) {
        String r4 = pvs.pvs(r2, r3);
        if (so.NB(r4) == true) goto L5;
        SharedPreferences r5 = pvs(r1, r4);
        if (r5 != null) goto L9;
        return false;
    L9:
        if (r5.contains(r3) == false) goto L14;
        return true;
    L14:
        return false;
    L5:
        return com.bytedance.sdk.component.icD.pvs(r1, r4).pvs(r3);
    }

    static Map<String, ?> vG(Context r0, String r1) {
        SharedPreferences r2 = pvs(r0, r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        return r2.getAll();
    }
}
