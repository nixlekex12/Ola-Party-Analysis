package com.google.android.gms.internal.ads;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzgah implements Iterator {
    int zzb;
    int zzc;
    int zzd;
    final /* synthetic */ zzgal zze;

    /* synthetic */ zzgah(zzgal r1, zzgag r2) {
        this.zze = r1;
        this.zzb = zzgal.zza(r1);
        this.zzc = r1.zze();
        this.zzd = -1;
    }

    private final void zzb() {
        if (zzgal.zza(this.zze) != this.zzb) goto L6;
        return;
    L6:
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zzc < 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        zzb();
        if (hasNext() == false) goto L7;
        int r0 = this.zzc;
        this.zzd = r0;
        Object r1 = zza(r0);
        this.zzc = this.zze.zzf(this.zzc);
        return r1;
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        zzb();
        if (this.zzd < 0) goto L5;
        boolean r0 = true;
    L6:
        zzfyg.zzk(r0, "no calls to next() since the last call to remove()");
        this.zzb += 32;
        int r1 = this.zzd;
        zzgal r2 = this.zze;
        r2.remove(zzgal.zzg(r2, r1));
        this.zzc--;
        this.zzd = -1;
        return;
    L5:
        r0 = false;
        goto L6
    }

    abstract Object zza(int r1);
}
