package com.bytedance.sdk.openadsdk.multipro;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class NB implements pvs {
    private static WeakReference<Context> icD;
    private static volatile NB pvs;
    private static final List<pvs> vG = null;

    static {
        List<pvs> r0 = Collections.synchronizedList(new ArrayList());
        vG = r0;
        r0.add(new com.bytedance.sdk.openadsdk.multipro.Jd.vG());
        r0.add(new com.bytedance.sdk.openadsdk.multipro.pvs.icD());
        r0.add(new com.bytedance.sdk.openadsdk.multipro.vG.pvs());
        r0.add(new com.bytedance.sdk.openadsdk.icD.pvs.NB(new com.bytedance.sdk.component.sUS.pvs.icD.icD.icD()));
        Iterator<pvs> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r1.next();
        goto L4
    }

    private NB() {
    }

    private pvs icD(Uri r5) {
        if (r5 != null) goto L6;
        return null;
    L6:
        if (vG(r5) == true) goto L8;
        return null;
    L8:
        String[] r6 = r5.getPath().split("/");
        if (r6.length >= 2) goto L11;
        return null;
    L11:
        String r7 = r6[1];
        if (TextUtils.isEmpty(r7) == false) goto L14;
        return null;
    L14:
        Iterator<pvs> r1 = vG.iterator();
    L16:
        if (r1.hasNext() == false) goto L20;
        pvs r2 = r1.next();
        if (r7.equals(r2.pvs()) == false) goto L16;
        return r2;
    L20:
        return null;
    }

    public static NB pvs(Context r1) {
        if (r1 == null) goto L5;
        icD = new WeakReference(r1.getApplicationContext());
    L5:
        if (pvs != null) goto L17;
        monitor-enter(NB.class);
    L13:
        th = move-exception;
        throw th;
    L9:
        if (pvs != null) goto L11;
        pvs = new NB();     // Catch: Throwable -> L13
    L11:
        monitor-exit(NB.class);     // Catch: Throwable -> L13
    L17:
        return pvs;
    }

    private boolean vG(Uri r1) {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public int pvs(@NonNull Uri r3, @Nullable ContentValues r4, @Nullable String r5, @Nullable String[] r6) {
        pvs r1 = icD(r3);     // Catch: Throwable -> L8
        if (r1 == null) goto L11;
        return r1.pvs(r3, r4, r5, r6);
    L11:
        return 0;
    L12:
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public int pvs(@NonNull Uri r3, @Nullable String r4, @Nullable String[] r5) {
        pvs r1 = icD(r3);     // Catch: Throwable -> L8
        if (r1 == null) goto L11;
        return r1.pvs(r3, r4, r5);
    L11:
        return 0;
    L12:
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public Cursor pvs(@NonNull Uri r8, @Nullable String[] r9, @Nullable String r10, @Nullable String[] r11, @Nullable String r12) {
        pvs r1 = icD(r8);     // Catch: Throwable -> L8
        if (r1 == null) goto L11;
        return r1.pvs(r8, r9, r10, r11, r12);
    L11:
        return null;
    L12:
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public Uri pvs(@NonNull Uri r3, @Nullable ContentValues r4) {
        pvs r1 = icD(r3);     // Catch: Throwable -> L8
        if (r1 == null) goto L11;
        return r1.pvs(r3, r4);
    L11:
        return null;
    L12:
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    @NonNull
    public String pvs() {
        return "";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.pvs
    public String pvs(@NonNull Uri r3) {
        pvs r1 = icD(r3);     // Catch: Throwable -> L8
        if (r1 == null) goto L11;
        return r1.pvs(r3);
    L11:
        return null;
    L12:
        return null;
    }
}
