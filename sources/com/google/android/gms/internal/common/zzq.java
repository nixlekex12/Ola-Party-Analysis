package com.google.android.gms.internal.common;

import javax.annotation.CheckForNull;
import org.jspecify.nullness.NullMarked;

/* JADX INFO: loaded from: classes3.dex */
@NullMarked
public final class zzq {
    static final CharSequence zza(@CheckForNull Object r0, String r1) {
        r0.getClass();
        if ((r0 instanceof CharSequence) == false) goto L6;
        return (CharSequence) r0;
    L6:
        return r0.toString();
    }
}
