package com.google.android.gms.internal.auth;

import android.net.Uri;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcz {
    final String zza;
    final Uri zzb;
    final String zzc;
    final String zzd;
    final boolean zze;
    final boolean zzf;
    final boolean zzg;
    final boolean zzh;

    @Nullable
    final zzdg zzi;

    public zzcz(Uri r11) {
        this(null, r11, "", "", false, false, false, false, null);
    }

    private zzcz(String r1, Uri r2, String r3, String r4, boolean r5, boolean r6, boolean r7, boolean r8, @Nullable zzdg r9) {
        this.zzb = r2;
        this.zzc = "";
        this.zzd = "";
        this.zze = r5;
        this.zzg = r7;
    }

    public final zzcz zza() {
        return new zzcz(null, this.zzb, this.zzc, this.zzd, this.zze, false, true, false, null);
    }

    public final zzcz zzb() {
        if (this.zzc.isEmpty() == false) goto L7;
        return new zzcz(null, this.zzb, this.zzc, this.zzd, true, false, this.zzg, false, null);
    L7:
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    public final zzdc zzc(String r2, double r3) {
        return new zzcx(this, r2, Double.valueOf(0.0d), true);
    }

    public final zzdc zzd(String r2, long r3) {
        return new zzcv(this, r2, Long.valueOf(r3), true);
    }

    public final zzdc zze(String r3, boolean r4) {
        return new zzcw(this, r3, Boolean.valueOf(r4), true);
    }

    public final zzdc zzf(String r8, Object r9, zzhu r10) {
        return new zzcy(this, "getTokenRefactor__blocked_packages", r9, true, r10, null);
    }
}
