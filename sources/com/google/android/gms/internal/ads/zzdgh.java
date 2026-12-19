package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdgh extends zzdez implements zzdgj {
    public zzdgh(Set r1) {
        super(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzdgj
    public final void zza(String r2) {
        final String r0 = "MalformedJson";
        zzq(new zzdgb(r0));
    }

    @Override // com.google.android.gms.internal.ads.zzdgj
    public final void zzb(final String r2, final String r3) {
        zzq(new zzdge(r2, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzdgj
    public final void zzc(final String r2) {
        zzq(new zzdgd(r2));
    }

    @Override // com.google.android.gms.internal.ads.zzdgj
    public final void zzd(final String r2) {
        zzq(new zzdgf(r2));
    }

    @Override // com.google.android.gms.internal.ads.zzdgj
    public final void zze() {
        zzq(new zzdgg());
    }

    @Override // com.google.android.gms.internal.ads.zzdgj
    public final void zzf() {
        zzq(new zzdgc());
    }
}
