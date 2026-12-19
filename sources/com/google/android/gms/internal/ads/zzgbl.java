package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
final class zzgbl extends zzgdi {
    private Object zza;

    zzgbl(Object r1) {
        this.zza = r1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zza == this) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object r0 = this.zza;
        this.zza = this;
        if (r0 == this) goto L6;
        return r0;
    L6:
        throw new NoSuchElementException();
    }
}
