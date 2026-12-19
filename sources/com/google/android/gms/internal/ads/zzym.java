package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzym extends zzza implements Comparable {
    private final int zze;
    private final int zzf;

    public zzym(int r1, zzde r2, int r3, zzys r4, int r5) {
        super(r1, r2, r3);
        this.zze = zzze.zzo(r5, r4.zzT) ? 1 : 0;
        this.zzf = this.zzd.zza();
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object r1) {
        return zza((zzym) r1);
    }

    public final int zza(zzym r2) {
        return Integer.compare(this.zzf, r2.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzza
    public final int zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzza
    public final /* bridge */ /* synthetic */ boolean zzc(zzza r1) {
        zzym r2 = (zzym) r1;
        return false;
    }
}
