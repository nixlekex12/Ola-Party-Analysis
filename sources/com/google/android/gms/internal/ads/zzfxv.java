package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfxv {
    static final CharSequence zza(@CheckForNull Object r1) {
        Objects.requireNonNull(r1);
        if ((r1 instanceof CharSequence) == false) goto L6;
        return (CharSequence) r1;
    L6:
        return r1.toString();
    }

    public static final StringBuilder zzb(StringBuilder r1, Iterable r2, String r3) {
        Iterator r4 = r2.iterator();
    L11:
        e = move-exception;
        throw new AssertionError(e);
    L4:
        if (r4.hasNext() == false) goto L10;
        CharSequence r0 = zza(r4.next());     // Catch: IOException -> L11
    L6:
        r1.append(r0);     // Catch: IOException -> L11
        if (r4.hasNext() == false) goto L10;
        r1.append(r3);     // Catch: IOException -> L11
        r0 = zza(r4.next());     // Catch: IOException -> L11
    L10:
        return r1;
    }
}
