package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class zzdik {
    private final zzdjp zza;

    @Nullable
    private final zzchd zzb;

    public zzdik(zzdjp r1, @Nullable zzchd r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public static final zzdha zzh(zzflz r2) {
        return new zzdha(r2, zzcci.zzf);
    }

    public static final zzdha zzi(zzdju r2) {
        return new zzdha(r2, zzcci.zzf);
    }

    @Nullable
    public final View zza() {
        zzchd r0 = this.zzb;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.zzG();
    }

    @Nullable
    public final View zzb() {
        zzchd r0 = this.zzb;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.zzG();
    }

    @Nullable
    public final zzchd zzc() {
        return this.zzb;
    }

    public final zzdha zzd(Executor r4) {
        final zzchd r2 = this.zzb;
        return new zzdha(new zzdij(r2), r4);
    }

    public final zzdjp zze() {
        return this.zza;
    }

    public Set zzf(zzcyi r3) {
        return Collections.singleton(new zzdha(r3, zzcci.zzf));
    }

    public Set zzg(zzcyi r3) {
        return Collections.singleton(new zzdha(r3, zzcci.zzf));
    }
}
