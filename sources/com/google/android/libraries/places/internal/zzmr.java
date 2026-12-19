package com.google.android.libraries.places.internal;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes3.dex */
public final class zzmr {
    private static final String[] zza = null;
    private static final zzmv zzb = null;

    static {
        String[] r0 = {"com.google.common.flogger.util.StackWalkerStackGetter", "com.google.common.flogger.util.JavaLangAccessStackGetter"};
        zza = r0;
        int r2 = 0;
    L4:
        if (r2 >= 2) goto L12;
        zzmv r3 = (zzmv) Class.forName(r0[r2]).asSubclass(zzmv.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Throwable -> L8
    L9:
        if (r3 != null) goto L13;
        r2 = r2 + 1;
    L13:
        zzb = r3;
        return;
    L8:
        r3 = null;
        goto L9
    L12:
        r3 = new zzmw();
        goto L13
    }

    @NullableDecl
    public static StackTraceElement zza(Class r1, int r2) {
        zzms.zza(r1, "target");
        return zzb.zza(r1, 2);
    }
}
