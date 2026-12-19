package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
final class zzhds extends zzgzt {
    final zzhdw zza;
    zzgzv zzb;
    final /* synthetic */ zzhdy zzc;

    zzhds(zzhdy r3) {
        this.zzc = r3;
        this.zza = new zzhdw(r3, null);
        this.zzb = zzb();
    }

    private final zzgzv zzb() {
        zzhdw r0 = this.zza;
        if (r0.hasNext() == true) goto L5;
        return null;
    L5:
        return r0.zza().zzs();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zzb == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzgzv
    public final byte zza() {
        zzgzv r0 = this.zzb;
        if (r0 == null) goto L9;
        byte r1 = r0.zza();
        if (this.zzb.hasNext() == true) goto L7;
        this.zzb = zzb();
    L7:
        return r1;
    L9:
        throw new NoSuchElementException();
    }
}
