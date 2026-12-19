package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzab {
    private zzaa zza;
    private zzaa zzb;
    private final List zzc;

    public zzab() {
        this.zza = new zzaa("", 0, null);
        this.zzb = new zzaa("", 0, null);
        this.zzc = new ArrayList();
    }

    public zzab(zzaa r1) {
        this.zza = r1;
        this.zzb = r1.zzb();
        this.zzc = new ArrayList();
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzab r0 = new zzab(this.zza.zzb());
        Iterator r1 = this.zzc.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        zzaa r2 = (zzaa) r1.next();
        r0.zzc.add(r2.zzb());
        goto L4
    L6:
        return r0;
    }

    public final zzaa zza() {
        return this.zza;
    }

    public final zzaa zzb() {
        return this.zzb;
    }

    public final List zzc() {
        return this.zzc;
    }

    public final void zzd(zzaa r1) {
        this.zza = r1;
        this.zzb = r1.zzb();
        this.zzc.clear();
    }

    public final void zze(String r3, long r4, Map r6) {
        this.zzc.add(new zzaa(r3, r4, r6));
    }

    public final void zzf(zzaa r1) {
        this.zzb = r1;
    }
}
