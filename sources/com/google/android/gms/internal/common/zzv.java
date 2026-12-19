package com.google.android.gms.internal.common;

import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzv implements Iterable {
    final /* synthetic */ CharSequence zza;
    final /* synthetic */ zzx zzb;

    zzv(zzx r1, CharSequence r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return zzx.zze(this.zzb, this.zza);
    }

    public final String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append('[');
        Iterator r1 = iterator();
    L12:
        e = move-exception;
        throw new AssertionError(e);
    L4:
        if (r1.hasNext() == false) goto L10;
        CharSequence r3 = zzq.zza(r1.next(), ", ");     // Catch: IOException -> L12
    L6:
        r0.append(r3);     // Catch: IOException -> L12
        if (r1.hasNext() == false) goto L10;
        r0.append(", ");     // Catch: IOException -> L12
        r3 = zzq.zza(r1.next(), ", ");     // Catch: IOException -> L12
    L10:
        r0.append(']');
        return r0.toString();
    }
}
