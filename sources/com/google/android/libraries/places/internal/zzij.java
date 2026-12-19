package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzij implements Iterator {

    @CheckForNull
    private Object zza;
    private int zzb;

    protected zzij() {
        this.zzb = 2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zzb == 4) goto L5;
        boolean r0 = true;
    L6:
        zziy.zzj(r0);
        int r1 = this.zzb;
        int r4 = r1 - 1;
        if (r1 == 0) goto L18;
        if (r4 != 0) goto L10;
        return true;
    L10:
        if (r4 == 2) goto L15;
        this.zzb = 4;
        this.zza = zza();
        if (this.zzb == 3) goto L15;
        this.zzb = 1;
        return true;
    L15:
        return false;
    L18:
        throw null;
    L5:
        r0 = false;
        goto L6
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext() == false) goto L7;
        this.zzb = 2;
        Object r0 = this.zza;
        this.zza = null;
        return r0;
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @CheckForNull
    protected abstract Object zza();

    @CheckForNull
    protected final Object zzb() {
        this.zzb = 3;
        return null;
    }
}
