package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzdy implements Iterator {
    final /* synthetic */ zzec zza;
    private int zzb;
    private boolean zzc;
    private Iterator zzd;

    /* synthetic */ zzdy(zzec r1, zzdx r2) {
        this.zza = r1;
        this.zzb = -1;
    }

    private final Iterator zza() {
        if (this.zzd != null) goto L6;
        this.zzd = zzec.zzh(this.zza).entrySet().iterator();
    L6:
        return this.zzd;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if ((this.zzb + 1) >= zzec.zzf(this.zza).size()) goto L5;
        return true;
    L5:
        if (zzec.zzh(this.zza).isEmpty() == false) goto L7;
        return false;
    L7:
        if (zza().hasNext() == true) goto L13;
        return false;
    L13:
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.zzc = true;
        int r1 = this.zzb + 1;
        this.zzb = r1;
        if (r1 >= zzec.zzf(this.zza).size()) goto L5;
        Object r0 = zzec.zzf(this.zza).get(this.zzb);
    L7:
        return (Map.Entry) r0;
    L5:
        r0 = zza().next();
        goto L7
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.zzc == false) goto L11;
        this.zzc = false;
        zzec.zzi(this.zza);
        if (this.zzb >= zzec.zzf(this.zza).size()) goto L8;
        zzec r0 = this.zza;
        int r1 = this.zzb;
        this.zzb = r1 - 1;
        zzec.zzd(r0, r1);
        return;
    L8:
        zza().remove();
        return;
    L11:
        throw new IllegalStateException("remove() was called before next()");
    }
}
