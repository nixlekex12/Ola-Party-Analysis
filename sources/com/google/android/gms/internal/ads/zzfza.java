package com.google.android.gms.internal.ads;

import java.lang.reflect.Method;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfza {

    @CheckForNull
    private static final Object zza = null;

    @CheckForNull
    private static final Method zzb = null;

    @CheckForNull
    private static final Method zzc = null;

    static {
        Object r0 = zza();
        zza = r0;
        Method r1 = null;
        if (r0 != null) goto L5;
        Method r2 = null;
    L6:
        zzb = r2;
        if (r0 == null) goto L10;
        r1 = zzc(r0);
    L10:
        zzc = r1;
        return;
    L5:
        r2 = zzb("getStackTraceElement", new Class[]{Throwable.class, Integer.TYPE});
        goto L6
    }

    @CheckForNull
    private static Object zza() {
        return Class.forName("sun.misc.SharedSecrets", false, null).getMethod("getJavaLangAccess", new Class[0]).invoke(null, new Object[0]);
    L5:
        e = move-exception;
        throw e;
    L10:
        return null;
    }

    @CheckForNull
    private static Method zzb(String r3, Class... r4) throws ThreadDeath {
        return Class.forName("sun.misc.JavaLangAccess", false, null).getMethod(r3, r4);
    L6:
        e = move-exception;
        throw e;
    L5:
        return null;
    }

    @CheckForNull
    private static Method zzc(Object r6) {
        Method r1 = zzb("getStackTraceDepth", new Class[]{Throwable.class});     // Catch: Throwable -> L8
        if (r1 != null) goto L6;
        return null;
    L6:
        r1.invoke(r6, new Object[]{new Throwable()});     // Catch: Throwable -> L8
        return r1;
    L8:
        return null;
    }
}
