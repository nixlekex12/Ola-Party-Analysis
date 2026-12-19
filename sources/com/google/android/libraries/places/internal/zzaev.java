package com.google.android.libraries.places.internal;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
final class zzaev extends zzaex {
    final /* synthetic */ zzafe zza;
    private int zzb;
    private final int zzc;

    zzaev(zzafe r1) {
        this.zza = r1;
        this.zzc = r1.zzd();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zzb >= this.zzc) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzaez
    public final byte zza() {
        int r0 = this.zzb;
        if (r0 >= this.zzc) goto L7;
        this.zzb = r0 + 1;
        return this.zza.zzb(r0);
    L7:
        throw new NoSuchElementException();
    }
}
