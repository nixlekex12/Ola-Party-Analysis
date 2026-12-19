package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzbpy {
    private final Object zza;
    private final Object zzb;
    private zzbqh zzc;
    private zzbqh zzd;

    public zzbpy() {
        this.zza = new Object();
        this.zzb = new Object();
    }

    private static final Context zzc(Context r1) {
        Context r0 = r1.getApplicationContext();
        if (r0 != null) goto L5;
        return r1;
    L5:
        return r0;
    }

    public final zzbqh zza(Context r5, VersionInfoParcel r6, @Nullable zzfmq r7) {
        Object r0 = this.zza;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc != null) goto L7;
        Context r8 = zzc(r5);     // Catch: Throwable -> L10
        zzbeg r2 = zzbep.zza;     // Catch: Throwable -> L10
        this.zzc = new zzbqh(r8, r6, (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2), r7);     // Catch: Throwable -> L10
    L7:
        zzbqh r9 = this.zzc;     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r9;
    }

    public final zzbqh zzb(Context r4, VersionInfoParcel r5, zzfmq r6) {
        Object r0 = this.zzb;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.zzd != null) goto L7;
        this.zzd = new zzbqh(zzc(r4), r5, (String) zzbgu.zzb.zze(), r6);     // Catch: Throwable -> L10
    L7:
        zzbqh r7 = this.zzd;     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r7;
    }
}
