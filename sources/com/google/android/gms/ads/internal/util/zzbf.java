package com.google.android.gms.ads.internal.util;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbf {
    private final List zza;
    private final List zzb;
    private final List zzc;

    public zzbf() {
        this.zza = new ArrayList();
        this.zzb = new ArrayList();
        this.zzc = new ArrayList();
    }

    static /* bridge */ /* synthetic */ List zzc(zzbf r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ List zzd(zzbf r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ List zze(zzbf r0) {
        return r0.zza;
    }

    public final zzbf zza(String r7, double r8, double r10) {
        int r0 = 0;
    L4:
        if (r0 >= this.zza.size()) goto L13;
        double r1 = ((Double) this.zzc.get(r0)).doubleValue();
        double r3 = ((Double) this.zzb.get(r0)).doubleValue();
        if (r8 < r1) goto L13;
        if (r1 != r8) goto L12;
        if (r10 < r3) goto L13;
    L12:
        r0 = r0 + 1;
    L13:
        this.zza.add(r0, r7);
        this.zzc.add(r0, Double.valueOf(r8));
        this.zzb.add(r0, Double.valueOf(r10));
        return this;
    }

    public final zzbh zzb() {
        return new zzbh(this, null);
    }
}
