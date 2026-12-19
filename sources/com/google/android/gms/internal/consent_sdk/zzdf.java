package com.google.android.gms.internal.consent_sdk;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
final class zzdf extends zzdj {
    private static final Object zza = null;
    private Object zzb;

    static {
        zza = new Object();
    }

    zzdf(Object r1) {
        this.zzb = r1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zzb == zza) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object r0 = this.zzb;
        Object r1 = zza;
        if (r0 == r1) goto L7;
        this.zzb = r1;
        return r0;
    L7:
        throw new NoSuchElementException();
    }
}
