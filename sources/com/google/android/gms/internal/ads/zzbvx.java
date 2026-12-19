package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.query.QueryInfoGenerationCallback;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbvx {
    private static zzcbg zza;
    private final Context zzb;
    private final AdFormat zzc;

    @Nullable
    private final com.google.android.gms.ads.internal.client.zzdx zzd;

    @Nullable
    private final String zze;

    public zzbvx(Context r1, AdFormat r2, @Nullable com.google.android.gms.ads.internal.client.zzdx r3, @Nullable String r4) {
        this.zzb = r1;
        this.zzc = r2;
        this.zzd = r3;
        this.zze = r4;
    }

    @Nullable
    public static zzcbg zza(Context r3) {
        monitor-enter(zzbvx.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L7;
        zza = com.google.android.gms.ads.internal.client.zzay.zza().zzr(r3, new zzbrb());     // Catch: Throwable -> L10
    L7:
        zzcbg r4 = zza;     // Catch: Throwable -> L10
        monitor-exit(zzbvx.class);     // Catch: Throwable -> L10
        return r4;
    }

    public final void zzb(QueryInfoGenerationCallback r8) {
        zzcbg r0 = zza(this.zzb);
        if (r0 != null) goto L7;
        String r1 = "Internal Error, query info generator is null.";
    L5:
        r8.onFailure(r1);
        return;
    L7:
        Context r2 = this.zzb;
        com.google.android.gms.ads.internal.client.zzdx r3 = this.zzd;
        IObjectWrapper r4 = ObjectWrapper.wrap(r2);
        if (r3 != null) goto L10;
        com.google.android.gms.ads.internal.client.zzm r5 = new com.google.android.gms.ads.internal.client.zzm();
        r5.zzg(System.currentTimeMillis());
        com.google.android.gms.ads.internal.client.zzl r6 = r5.zza();
    L11:
        zzcbk r7 = new zzcbk(this.zze, this.zzc.name(), null, r6);
        r0.zzf(r4, r7, new zzbvw(this, r8));     // Catch: RemoteException -> L14
        return;
    L14:
        r1 = "Internal Error.";
        goto L5
    L10:
        Context r9 = this.zzb;
        r6 = com.google.android.gms.ads.internal.client.zzp.zza.zza(r9, r3);
        goto L11
    }
}
