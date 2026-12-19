package com.google.android.datatransport.runtime.dagger.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class Preconditions {
    private Preconditions() {
    }

    public static <T> void checkBuilderRequirement(T r1, Class<T> r2) {
        if (r1 == null) goto L5;
        return;
    L5:
        throw new IllegalStateException(r2.getCanonicalName() + " must be set");
    }

    public static <T> T checkNotNull(T r0) {
        r0.getClass();
        return r0;
    }

    public static <T> T checkNotNull(T r0, String r1) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        throw new NullPointerException(r1);
    }

    public static <T> T checkNotNull(T r2, String r3, Object r4) {
        if (r2 == null) goto L4;
        return r2;
    L4:
        if (r3.contains("%s") == false) goto L16;
        if (r3.indexOf("%s") != r3.lastIndexOf("%s")) goto L14;
        if ((r4 instanceof Class) == false) goto L10;
        String r5 = ((Class) r4).getCanonicalName();
    L12:
        throw new NullPointerException(r3.replace("%s", r5));
    L10:
        r5 = String.valueOf(r4);
        goto L12
    L14:
        throw new IllegalArgumentException("errorMessageTemplate has more than one format specifier");
    L16:
        throw new IllegalArgumentException("errorMessageTemplate has no format specifiers");
    }
}
