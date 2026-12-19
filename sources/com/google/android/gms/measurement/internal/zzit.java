package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class zzit {
    public static Object zza(Object r4) {
        if (r4 == null) goto L20;
        ByteArrayOutputStream r1 = new ByteArrayOutputStream();     // Catch: Throwable -> L13
        ObjectOutputStream r2 = new ObjectOutputStream(r1);     // Catch: Throwable -> L13
        r2.writeObject(r4);     // Catch: Throwable -> L11
        r2.flush();     // Catch: Throwable -> L11
        ObjectInputStream r5 = new ObjectInputStream(new ByteArrayInputStream(r1.toByteArray()));     // Catch: Throwable -> L11
        Object r3 = r5.readObject();     // Catch: Throwable -> L9
        r2.close();     // Catch: Throwable -> L21
        r5.close();     // Catch: Throwable -> L21
        return r3;
    L9:
        Throwable th = th;
    L15:
        if (r2 == null) goto L17;
        r2.close();     // Catch: Throwable -> L21
    L17:
        if (r5 == null) goto L29;
        r5.close();     // Catch: Throwable -> L21
        throw th;     // Catch: Throwable -> L21
    L29:
        throw th;     // Catch: Throwable -> L21
    L11:
        th = move-exception;
        th = th;
        r5 = null;
    L13:
        th = move-exception;
        th = th;
        r5 = null;
        r2 = null;
    L20:
        return null;
    }

    public static String zzb(String r3, String[] r4, String[] r5) {
        Preconditions.checkNotNull(r4);
        Preconditions.checkNotNull(r5);
        int r0 = Math.min(r4.length, r5.length);
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L14;
        String r2 = r4[r1];
        if (r3 != null) goto L7;
        if (r2 != null) goto L7;
    L12:
        return r5[r1];
    L7:
        if (r3 == null) goto L13;
        if (r3.equals(r2) == true) goto L12;
    L13:
        r1 = r1 + 1;
        goto L3
    L14:
        return null;
    }

    public static String zzc(Context r1, String r2, String r3) {
        Preconditions.checkNotNull(r1);
        Resources r4 = r1.getResources();
        if (TextUtils.isEmpty(r3) == false) goto L7;
        r3 = zzga.zza(r1);
    L7:
        return zzga.zzb("google_app_id", r4, r3);
    }
}
