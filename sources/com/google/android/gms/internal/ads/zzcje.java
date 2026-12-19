package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcje {
    private VersionInfoParcel zza;
    private Context zzb;
    private long zzc;
    private WeakReference zzd;

    public zzcje() {
    }

    static /* bridge */ /* synthetic */ long zza(zzcje r2) {
        return r2.zzc;
    }

    static /* bridge */ /* synthetic */ Context zzb(zzcje r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ VersionInfoParcel zzc(zzcje r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ WeakReference zzg(zzcje r0) {
        return r0.zzd;
    }

    public final zzcje zzd(long r1) {
        this.zzc = r1;
        return this;
    }

    public final zzcje zze(Context r2) {
        this.zzd = new WeakReference(r2);
        if (r2.getApplicationContext() == null) goto L5;
        r2 = r2.getApplicationContext();
    L5:
        this.zzb = r2;
        return this;
    }

    public final zzcje zzf(VersionInfoParcel r1) {
        this.zza = r1;
        return this;
    }
}
