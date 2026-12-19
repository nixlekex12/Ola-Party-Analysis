package com.google.android.gms.internal.ads;

import android.os.IBinder;

/* JADX INFO: loaded from: classes3.dex */
final class zzfvu extends zzfwo {
    private IBinder zza;
    private String zzb;
    private int zzc;
    private float zzd;
    private int zze;
    private String zzf;
    private byte zzg;

    zzfvu() {
    }

    @Override // com.google.android.gms.internal.ads.zzfwo
    public final zzfwo zza(String r1) {
        this.zzf = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfwo
    public final zzfwo zzb(String r1) {
        this.zzb = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfwo
    public final zzfwo zzc(int r1) {
        this.zzg = (byte) (this.zzg | 4);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfwo
    public final zzfwo zzd(int r1) {
        this.zzc = r1;
        this.zzg = (byte) (this.zzg | 1);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfwo
    public final zzfwo zze(float r1) {
        this.zzd = r1;
        this.zzg = (byte) (this.zzg | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfwo
    public final zzfwo zzf(int r1) {
        this.zzg = (byte) (this.zzg | 8);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfwo
    public final zzfwo zzg(IBinder r2) {
        if (r2 == null) goto L6;
        this.zza = r2;
        return this;
    L6:
        throw new NullPointerException("Null windowToken");
    }

    @Override // com.google.android.gms.internal.ads.zzfwo
    public final zzfwo zzh(int r1) {
        this.zze = r1;
        this.zzg = (byte) (this.zzg | 16);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfwo
    public final zzfwp zzi() {
        if (this.zzg != 31) goto L9;
        IBinder r3 = this.zza;
        if (r3 == null) goto L9;
        return new zzfvw(r3, this.zzb, this.zzc, this.zzd, 0, 0, null, this.zze, null, this.zzf, null, null);
    L9:
        StringBuilder r0 = new StringBuilder();
        if (this.zza != null) goto L13;
        r0.append(" windowToken");
    L13:
        if ((this.zzg & 1) != 0) goto L16;
        r0.append(" layoutGravity");
    L16:
        if ((this.zzg & 2) != 0) goto L19;
        r0.append(" layoutVerticalMargin");
    L19:
        if ((this.zzg & 4) != 0) goto L22;
        r0.append(" displayMode");
    L22:
        if ((this.zzg & 8) != 0) goto L25;
        r0.append(" triggerMode");
    L25:
        if ((this.zzg & 16) != 0) goto L28;
        r0.append(" windowWidthPx");
    L28:
        throw new IllegalStateException("Missing required properties:".concat(r0.toString()));
    }
}
