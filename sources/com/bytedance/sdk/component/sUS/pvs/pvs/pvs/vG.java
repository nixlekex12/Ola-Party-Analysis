package com.bytedance.sdk.component.sUS.pvs.pvs.pvs;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class vG {
    public static int pvs(Context r2, String r3, ContentValues r4, String r5, String[] r6) {
        if (r4 != null) goto L5;
    L9:
        return 0;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L9;
        return pvs.pvs(r2).pvs().pvs(r3, r4, r5, r6);
    }

    public static int pvs(Context r2, String r3, String r4, String[] r5) {
        if (TextUtils.isEmpty(r3) == false) goto L8;
        return 0;
    L8:
        return pvs.pvs(r2).pvs().pvs(r3, r4, r5);
    L7:
        return 0;
    }

    public static Cursor pvs(Context r8, String r9, String[] r10, String r11, String[] r12, String r13, String r14, String r15) {
        if (TextUtils.isEmpty(r9) == false) goto L8;
        return null;
    L8:
        return pvs.pvs(r8).pvs().pvs(r9, r10, r11, r12, null, null, r15);
    L7:
        return null;
    }

    public static void pvs(Context r1, String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L8;
        return;
    L8:
        pvs.pvs(r1).pvs().pvs(Uri.decode(r2));     // Catch: Throwable -> L7
        return;
    }

    public static void pvs(Context r1, String r2, ContentValues r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r2) == true) goto L12;
        pvs.pvs(r1).pvs().pvs(r2, null, r3);     // Catch: Throwable -> L8
        return;
    L13:
        return;
    }

    public static void pvs(Context r1, String r2, List<com.bytedance.sdk.component.sUS.pvs.Jd.pvs> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r2) == true) goto L12;
        pvs.pvs(r1).pvs().pvs(r2, null, r3);     // Catch: Throwable -> L8
        return;
    L13:
        return;
    }
}
