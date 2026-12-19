package com.bytedance.sdk.openadsdk.multipro.pvs;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.sUS.pvs.sUS;
import com.bytedance.sdk.openadsdk.core.NB;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.multipro.Jd;
import com.bytedance.sdk.openadsdk.utils.jlb;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    private static final ConcurrentHashMap<String, Object> icD = null;
    public static sUS pvs;

    static {
        icD = new ConcurrentHashMap();
    }

    public pvs() {
    }

    public static int pvs(Context r4, String r5, ContentValues r6, String r7, String[] r8) {
        if (r6 != null) goto L5;
    L24:
        return 0;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L24;
        Object r1 = pvs(r5);
        monitor-enter(r1);
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == true) goto L16;
        int r9 = NB.pvs(r4).pvs().pvs(r5, r6, r7, r8);     // Catch: Throwable -> L25
        monitor-exit(r1);     // Catch: Throwable -> L14
        return r9;
    L16:
        sUS r10 = pvs(r4);     // Catch: Throwable -> L25
        if (r10 == null) goto L23;
        int r11 = r10.pvs(Uri.parse(pvs() + r5), r6, r7, r8);     // Catch: Throwable -> L25
        monitor-exit(r1);     // Catch: Throwable -> L14
        return r11;
    L14:
        th = move-exception;
        throw th;
    L23:
        monitor-exit(r1);
        goto L24
    }

    public static int pvs(Context r4, String r5, String r6, String[] r7) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return 0;
    L5:
        Object r0 = pvs(r5);
        monitor-enter(r0);
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == true) goto L14;
        int r8 = NB.pvs(r4).pvs().pvs(r5, r6, r7);     // Catch: Throwable -> L23
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r8;
    L14:
        sUS r9 = pvs(r4);     // Catch: Throwable -> L23
        if (r9 == null) goto L21;
        int r10 = r9.pvs(Uri.parse(pvs() + r5), r6, r7);     // Catch: Throwable -> L23
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r10;
    L12:
        th = move-exception;
        throw th;
    L21:
        monitor-exit(r0);
        return 0;
    }

    public static sUS pvs(Context r1) {
        if (r1 != null) goto L5;
        mnm.pvs();     // Catch: Throwable -> L12
    L12:
        jlb.so("binder error");
    L14:
        return pvs;
    L5:
        if (pvs != null) goto L14;
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L10;
        sUS r2 = sUS.pvs.pvs(com.bytedance.sdk.openadsdk.multipro.aidl.pvs.pvs().pvs(5));     // Catch: Throwable -> L12
    L9:
        pvs = r2;     // Catch: Throwable -> L12
        goto L14
    L10:
        r2 = com.bytedance.sdk.openadsdk.multipro.aidl.pvs.sUS.icD();     // Catch: Throwable -> L12
        goto L9
    }

    private static Object pvs(String r3) {
        ConcurrentHashMap<String, Object> r0 = icD;
        Object r1 = r0.get(r3);
        if (r1 == null) goto L5;
        return r1;
    L5:
        monitor-enter(pvs.class);
        Object r2 = r0.get(r3);     // Catch: Throwable -> L11
        if (r2 != null) goto L9;
        r2 = new Object();     // Catch: Throwable -> L11
        r0.put(r3, r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(pvs.class);     // Catch: Throwable -> L11
        return r2;
    L11:
        th = move-exception;
        throw th;
    }

    private static String pvs() {
        return Jd.icD + "/t_db/ttopensdk.db/";
    }

    public static Map<String, List<String>> pvs(Context r11, String r12, String[] r13, String r14, String[] r15, String r16, String r17, String r18) {
        if (TextUtils.isEmpty(r12) == false) goto L5;
        return null;
    L5:
        Object r2 = pvs(r12);
        monitor-enter(r2);
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == true) goto L14;
        Map<String, List<String>> r0 = pvs(NB.pvs(r11).pvs().pvs(r12, r13, r14, r15, r16, r17, r18));     // Catch: Throwable -> L23
        monitor-exit(r2);     // Catch: Throwable -> L12
        return r0;
    L14:
        sUS r3 = pvs(r11);     // Catch: Throwable -> L23
        if (r3 == null) goto L21;
        Map<String, List<String>> r1 = r3.pvs(Uri.parse(pvs() + r12), r13, r14, r15, r18);     // Catch: Throwable -> L23
        monitor-exit(r2);     // Catch: Throwable -> L12
        return r1;
    L12:
        th = move-exception;
        throw th;
    L21:
        monitor-exit(r2);
        return null;
    }

    public static Map<String, List<String>> pvs(Cursor r6) {
        HashMap r0 = new HashMap();
        if (r6 != null) goto L19;
    L17:
        return r0;
    L19:
        String[] r1 = r6.getColumnNames();     // Catch: Throwable -> L18
    L5:
        if (r6.getCount() <= 0) goto L16;
        if (r6.moveToNext() == false) goto L16;
        int r2 = r1.length;     // Catch: Throwable -> L18
        int r3 = 0;
    L10:
        if (r3 >= r2) goto L5;
        String r4 = r1[r3];     // Catch: Throwable -> L18
        if (r0.containsKey(r4) == true) goto L14;
        r0.put(r4, new LinkedList());     // Catch: Throwable -> L18
    L14:
        ((List) r0.get(r4)).add(r6.getString(r6.getColumnIndex(r4)));     // Catch: Throwable -> L18
        r3 = r3 + 1;
    L16:
        r6.close();
        goto L17
    }

    public static void pvs(Context r3, String r4, ContentValues r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r4) == true) goto L25;
        Object r0 = pvs(r4);
        monitor-enter(r0);
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == true) goto L13;
        NB.pvs(r3).pvs().pvs(r4, null, r5);     // Catch: Throwable -> L22
        monitor-exit(r0);     // Catch: Throwable -> L18
        return;
    L13:
        sUS r6 = pvs(r3);     // Catch: Throwable -> L22
        if (r6 == null) goto L16;
        r6.pvs(Uri.parse(pvs() + r4), r5);     // Catch: Throwable -> L22
    L16:
        monitor-exit(r0);     // Catch: Throwable -> L18
        return;
    L18:
        th = move-exception;
        throw th;
    }
}
