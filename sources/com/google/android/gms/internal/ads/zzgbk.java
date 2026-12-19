package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
final enum zzgbk extends Enum implements Iterator {
    public static final zzgbk zza = null;
    private static final /* synthetic */ zzgbk[] zzb = null;

    static {
        zzgbk r0 = new zzgbk("INSTANCE", 0);
        zza = r0;
        zzb = new zzgbk[]{r0};
    }

    private zzgbk(String r1, int r2) {
        super("INSTANCE", 0);
    }

    public static zzgbk[] values() {
        return (zzgbk[]) zzb.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        zzfyg.zzk(false, "no calls to next() since the last call to remove()");
    }
}
