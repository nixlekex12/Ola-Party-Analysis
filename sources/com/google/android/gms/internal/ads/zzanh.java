package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
final class zzanh {
    private static final Comparator zza = null;
    private final zzani zzb;
    private final int zzc;

    static {
        zza = new zzanf();
    }

    /* synthetic */ zzanh(zzani r1, int r2, zzang r3) {
        this.zzb = r1;
        this.zzc = r2;
    }

    static /* bridge */ /* synthetic */ int zza(zzanh r0) {
        return r0.zzc;
    }

    static /* synthetic */ int zzb(zzanh r0, zzanh r1) {
        return Integer.compare(r0.zzb.zzb, r1.zzb.zzb);
    }

    static /* bridge */ /* synthetic */ zzani zzc(zzanh r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ Comparator zzd() {
        return zza;
    }
}
