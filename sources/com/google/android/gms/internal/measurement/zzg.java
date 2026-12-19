package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzg {
    public final zzg zza;
    final zzax zzb;
    final Map zzc;
    final Map zzd;

    public zzg(zzg r2, zzax r3) {
        this.zzc = new HashMap();
        this.zzd = new HashMap();
        this.zza = r2;
        this.zzb = r3;
    }

    public final zzg zza() {
        return new zzg(this, this.zzb);
    }

    public final zzap zzb(zzap r2) {
        return this.zzb.zza(this, r2);
    }

    public final zzap zzc(zzae r4) {
        zzap r0 = zzap.zzf;
        Iterator r1 = r4.zzk();
    L4:
        if (r1.hasNext() == false) goto L7;
        int r2 = ((Integer) r1.next()).intValue();
        r0 = this.zzb.zza(this, r4.zze(r2));
        if ((r0 instanceof zzag) == false) goto L4;
    L7:
        return r0;
    }

    public final zzap zzd(String r4) {
        if (this.zzc.containsKey(r4) == true) goto L5;
        zzg r0 = this.zza;
        if (r0 == null) goto L11;
        return r0.zzd(r4);
    L11:
        throw new IllegalArgumentException(String.format("%s is not defined", new Object[]{r4}));
    L5:
        return (zzap) this.zzc.get(r4);
    }

    public final void zze(String r2, zzap r3) {
        if (this.zzd.containsKey(r2) == false) goto L5;
        return;
    L5:
        if (r3 != null) goto L8;
        this.zzc.remove(r2);
        return;
    L8:
        this.zzc.put(r2, r3);
    }

    public final void zzf(String r2, zzap r3) {
        zze(r2, r3);
        this.zzd.put(r2, Boolean.TRUE);
    }

    public final void zzg(String r2, zzap r3) {
        if (this.zzc.containsKey(r2) == true) goto L12;
        zzg r0 = this.zza;
        if (r0 == null) goto L12;
        if (r0.zzh(r2) == false) goto L12;
        this.zza.zzg(r2, r3);
        return;
    L12:
        if (this.zzd.containsKey(r2) == false) goto L14;
        return;
    L14:
        if (r3 != null) goto L17;
        this.zzc.remove(r2);
        return;
    L17:
        this.zzc.put(r2, r3);
    }

    public final boolean zzh(String r2) {
        if (this.zzc.containsKey(r2) == false) goto L6;
        return true;
    L6:
        zzg r0 = this.zza;
        if (r0 != null) goto L9;
        return false;
    L9:
        return r0.zzh(r2);
    }
}
