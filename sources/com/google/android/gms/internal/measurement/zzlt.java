package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
final class zzlt implements zzlg {
    private final zzlj zza;
    private final String zzb;
    private final Object[] zzc;
    private final int zzd;

    zzlt(zzlj r4, String r5, Object[] r6) {
        this.zza = r4;
        this.zzb = r5;
        this.zzc = r6;
        char r7 = r5.charAt(0);
        if (r7 >= 55296) goto L6;
        this.zzd = r7;
        return;
    L6:
        int r8 = r7 & 8191;
        int r0 = 13;
        int r1 = 1;
    L7:
        int r2 = r1 + 1;
        char r3 = r5.charAt(r1);
        if (r3 < 55296) goto L10;
        r8 = r8 | ((r3 & 8191) << r0);
        r0 = r0 + 13;
        r1 = r2;
        goto L7
    L10:
        this.zzd = r8 | (r3 << r0);
    }

    @Override // com.google.android.gms.internal.measurement.zzlg
    public final zzlj zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzlg
    public final boolean zzb() {
        if ((this.zzd & 2) != 2) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzlg
    public final int zzc() {
        if ((this.zzd & 1) != 1) goto L5;
        return 1;
    L5:
        return 2;
    }

    final String zzd() {
        return this.zzb;
    }

    final Object[] zze() {
        return this.zzc;
    }
}
