package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhf {

    @Nullable
    private Uri zza;
    private Map zzb;
    private long zzc;
    private final long zzd;
    private int zze;

    public zzhf() {
        this.zzb = Collections.emptyMap();
        this.zzd = -1;
    }

    /* synthetic */ zzhf(zzhh r3, zzhe r4) {
        this.zza = r3.zza;
        this.zzb = r3.zzd;
        this.zzc = r3.zze;
        this.zzd = r3.zzf;
        this.zze = r3.zzg;
    }

    public final zzhf zza(int r1) {
        this.zze = 6;
        return this;
    }

    public final zzhf zzb(Map r1) {
        this.zzb = r1;
        return this;
    }

    public final zzhf zzc(long r1) {
        this.zzc = r1;
        return this;
    }

    public final zzhf zzd(Uri r1) {
        this.zza = r1;
        return this;
    }

    public final zzhh zze() {
        if (this.zza == null) goto L7;
        return new zzhh(this.zza, 0, 1, null, this.zzb, this.zzc, this.zzd, null, this.zze, null, null);
    L7:
        throw new IllegalStateException("The uri must be set.");
    }
}
