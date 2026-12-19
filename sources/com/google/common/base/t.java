package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import java.lang.reflect.Method;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class t {

    @CheckForNull
    @GwtIncompatible
    private static final Object a = null;

    @CheckForNull
    @GwtIncompatible
    private static final Method b = null;

    @CheckForNull
    @GwtIncompatible
    private static final Method c = null;

    static {
        Object r0 = b();
        a = r0;
        Method r1 = null;
        if (r0 != null) goto L5;
        Method r2 = null;
    L6:
        b = r2;
        if (r0 == null) goto L10;
        r1 = d(r0);
    L10:
        c = r1;
        return;
    L5:
        r2 = a();
        goto L6
    }

    @CheckForNull
    @GwtIncompatible
    private static Method a() {
        return c("getStackTraceElement", new Class[]{Throwable.class, Integer.TYPE});
    }

    @CheckForNull
    @GwtIncompatible
    private static Object b() {
        return Class.forName("sun.misc.SharedSecrets", false, null).getMethod("getJavaLangAccess", new Class[0]).invoke(null, new Object[0]);
    L5:
        e = move-exception;
        throw e;
    L10:
        return null;
    }

    @CheckForNull
    @GwtIncompatible
    private static Method c(String r3, Class<?>... r4) throws ThreadDeath {
        return Class.forName("sun.misc.JavaLangAccess", false, null).getMethod(r3, r4);
    L6:
        e = move-exception;
        throw e;
    L5:
        return null;
    }

    @CheckForNull
    @GwtIncompatible
    private static Method d(Object r6) {
        Method r1 = c("getStackTraceDepth", new Class[]{Throwable.class});     // Catch: Throwable -> L8
        if (r1 != null) goto L6;
        return null;
    L6:
        r1.invoke(r6, new Object[]{new Throwable()});     // Catch: Throwable -> L8
        return r1;
    L8:
        return null;
    }

    public static void e(Throwable r1) {
        o.p(r1);
        if ((r1 instanceof RuntimeException) == true) goto L10;
        if ((r1 instanceof Error) == true) goto L8;
        return;
    L8:
        throw ((Error) r1);
    L10:
        throw ((RuntimeException) r1);
    }
}
