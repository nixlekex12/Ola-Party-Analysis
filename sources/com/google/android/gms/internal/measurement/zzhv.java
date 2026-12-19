package com.google.android.gms.internal.measurement;

import android.net.Uri;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhv {
    final String zza;
    final Uri zzb;
    final String zzc;
    final String zzd;
    final boolean zze;
    final boolean zzf;
    final boolean zzg;
    final boolean zzh;

    @Nullable
    final zzic zzi;

    public zzhv(Uri r11) {
        this(null, r11, "", "", false, false, false, false, null);
    }

    private zzhv(String r1, Uri r2, String r3, String r4, boolean r5, boolean r6, boolean r7, boolean r8, @Nullable zzic r9) {
        this.zzb = r2;
        this.zzc = "";
        this.zzd = "";
        this.zze = r5;
        this.zzg = r7;
    }

    public final zzhv zza() {
        return new zzhv(null, this.zzb, this.zzc, this.zzd, this.zze, false, true, false, null);
    }

    public final zzhv zzb() {
        if (this.zzc.isEmpty() == false) goto L7;
        return new zzhv(null, this.zzb, this.zzc, this.zzd, true, false, this.zzg, false, null);
    L7:
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    public final zzhy zzc(String r2, double r3) {
        return new zzht(this, "measurement.test.double_flag", Double.valueOf(-3.0d), true);
    }

    public final zzhy zzd(String r2, long r3) {
        return new zzhr(this, r2, Long.valueOf(r3), true);
    }

    public final zzhy zze(String r3, String r4) {
        return new zzhu(this, r3, r4, true);
    }

    public final zzhy zzf(String r3, boolean r4) {
        return new zzhs(this, r3, Boolean.valueOf(r4), true);
    }
}
