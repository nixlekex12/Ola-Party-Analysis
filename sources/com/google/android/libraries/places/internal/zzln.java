package com.google.android.libraries.places.internal;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
final class zzln {
    private static final zzlp zza = null;

    static {
        zza = zzb(zzlp.zzo());
    }

    static /* bridge */ /* synthetic */ zzlp zza() {
        return zza;
    }

    private static zzlp zzb(String[] r7) {
        zzlp r0 = zzlq.zza();     // Catch: NoClassDefFoundError -> L4
    L5:
        if (r0 == null) goto L7;
        return r0;
    L7:
        StringBuilder r1 = new StringBuilder();
        int r2 = r7.length;
        int r3 = 0;
    L8:
        if (r3 >= r2) goto L18;
        String r4 = r7[r3];
        return (zzlp) Class.forName(r4).getConstructor(new Class[0]).newInstance(new Object[0]);
    L12:
        th = th;
        if ((th instanceof InvocationTargetException) == false) goto L16;
        th = th.getCause();
    L16:
        r1.append('\n');
        r1.append(r4);
        r1.append(": ");
        r1.append(th);
        r3 = r3 + 1;
        goto L8
    L18:
        throw new IllegalStateException(r1.insert(0, "No logging platforms found:").toString());
    L4:
        r0 = null;
        goto L5
    }
}
