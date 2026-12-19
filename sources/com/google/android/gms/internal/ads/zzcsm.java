package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class zzcsm {
    private final zzcun zza;
    private final View zzb;
    private final zzfgu zzc;

    @Nullable
    private final zzchd zzd;

    public zzcsm(View r1, @Nullable zzchd r2, zzcun r3, zzfgu r4) {
        this.zzb = r1;
        this.zzd = r2;
        this.zza = r3;
        this.zzc = r4;
    }

    public static final zzdha zzf(final Context r2, final VersionInfoParcel r3, final zzfgt r4, final zzfho r5) {
        return new zzdha(new zzcsk(r2, r3, r4, r5), zzcci.zzf);
    }

    public static final Set zzg(zzcue r2) {
        return Collections.singleton(new zzdha(r2, zzcci.zzf));
    }

    public static final zzdha zzh(zzcuc r2) {
        return new zzdha(r2, zzcci.zze);
    }

    public final View zza() {
        return this.zzb;
    }

    @Nullable
    public final zzchd zzb() {
        return this.zzd;
    }

    public final zzcun zzc() {
        return this.zza;
    }

    public zzdax zzd(Set r2) {
        return new zzdax(r2);
    }

    public final zzfgu zze() {
        return this.zzc;
    }
}
