package com.google.android.gms.internal.common;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Iterator;
import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;
import org.jspecify.nullness.NullMarked;

/* JADX INFO: loaded from: classes3.dex */
@NullMarked
abstract class zzj implements Iterator {

    @CheckForNull
    private Object zza;
    private int zzb;

    protected zzj() {
        this.zzb = 2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int r0 = this.zzb;
        if (r0 == 4) goto L19;
        int r2 = r0 - 1;
        if (r0 == 0) goto L17;
        if (r2 != 0) goto L9;
        return true;
    L9:
        if (r2 == 2) goto L14;
        this.zzb = 4;
        this.zza = zza();
        if (this.zzb == 3) goto L14;
        this.zzb = 1;
        return true;
    L14:
        return false;
    L17:
        throw null;
    L19:
        throw new IllegalStateException();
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

    @CanIgnoreReturnValue
    @CheckForNull
    protected final Object zzb() {
        this.zzb = 3;
        return null;
    }
}
