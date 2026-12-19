package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzid implements zzhb {
    private final zzhb zza;
    private long zzb;
    private Uri zzc;
    private Map zzd;

    public zzid(zzhb r1) {
        this.zza = r1;
        this.zzc = Uri.EMPTY;
        this.zzd = Collections.emptyMap();
    }

    @Override // com.google.android.gms.internal.ads.zzu
    public final int zza(byte[] r3, int r4, int r5) throws IOException {
        int r6 = this.zza.zza(r3, r4, r5);
        if (r6 == (-1)) goto L5;
        this.zzb += (long) r6;
    L5:
        return r6;
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final long zzb(zzhh r3) throws IOException {
        this.zzc = r3.zza;
        this.zzd = Collections.emptyMap();
        long r0 = this.zza.zzb(r3);
        Uri r4 = zzc();
        r4.getClass();
        this.zzc = r4;
        this.zzd = zze();
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    @Nullable
    public final Uri zzc() {
        return this.zza.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final void zzd() throws IOException {
        this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final Map zze() {
        return this.zza.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final void zzf(zzie r2) {
        r2.getClass();
        this.zza.zzf(r2);
    }

    public final long zzg() {
        return this.zzb;
    }

    public final Uri zzh() {
        return this.zzc;
    }

    public final Map zzi() {
        return this.zzd;
    }
}
