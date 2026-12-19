package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzanj implements Comparable {
    public final int zza;
    public final zzand zzb;

    public zzanj(int r1, zzand r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object r2) {
        int r3 = ((zzanj) r2).zza;
        return Integer.compare(this.zza, r3);
    }
}
