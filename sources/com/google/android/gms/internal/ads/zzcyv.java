package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcyv {
    private final Context zza;
    private final zzfho zzb;
    private final Bundle zzc;

    @Nullable
    private final zzfhg zzd;

    @Nullable
    private final zzcyn zze;

    @Nullable
    private final zzehq zzf;

    /* synthetic */ zzcyv(zzcyt r1, zzcyu r2) {
        this.zza = zzcyt.zza(r1);
        this.zzb = zzcyt.zzm(r1);
        this.zzc = zzcyt.zzb(r1);
        this.zzd = zzcyt.zzl(r1);
        this.zze = zzcyt.zzc(r1);
        this.zzf = zzcyt.zzk(r1);
    }

    final Context zza(Context r1) {
        return this.zza;
    }

    @Nullable
    final Bundle zzb() {
        return this.zzc;
    }

    @Nullable
    final zzcyn zzc() {
        return this.zze;
    }

    final zzcyt zzd() {
        zzcyt r0 = new zzcyt();
        r0.zze(this.zza);
        r0.zzi(this.zzb);
        r0.zzf(this.zzc);
        r0.zzg(this.zze);
        r0.zzd(this.zzf);
        return r0;
    }

    final zzehq zze(String r2) {
        zzehq r0 = this.zzf;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return new zzehq(r2);
    }

    @Nullable
    final zzfhg zzf() {
        return this.zzd;
    }

    final zzfho zzg() {
        return this.zzb;
    }
}
