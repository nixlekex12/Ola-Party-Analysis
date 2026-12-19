package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzhdq implements zzhdb {
    private final zzhde zza;
    private final String zzb;
    private final Object[] zzc;
    private final int zzd;

    zzhdq(zzhde r4, String r5, Object[] r6) {
        this.zza = r4;
        this.zzb = r5;
        this.zzc = r6;
        char r7 = r5.charAt(0);
        if (r7 >= 55296) goto L6;
        this.zzd = r7;
        return;
    L6:
        int r8 = r7 & 8191;
        int r0 = 1;
        int r1 = 13;
    L7:
        int r2 = r0 + 1;
        char r3 = r5.charAt(r0);
        if (r3 < 55296) goto L10;
        r8 = r8 | ((r3 & 8191) << r1);
        r1 = r1 + 13;
        r0 = r2;
        goto L7
    L10:
        this.zzd = r8 | (r3 << r1);
    }

    @Override // com.google.android.gms.internal.ads.zzhdb
    public final zzhde zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhdb
    public final boolean zzb() {
        if ((this.zzd & 2) != 2) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzhdb
    public final int zzc() {
        int r0 = this.zzd;
        if ((r0 & 1) == 0) goto L7;
        return 1;
    L7:
        if ((r0 & 4) != 4) goto L10;
        return 3;
    L10:
        return 2;
    }

    final String zzd() {
        return this.zzb;
    }

    final Object[] zze() {
        return this.zzc;
    }
}
