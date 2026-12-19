package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbun extends NativeAd.Image {
    private final zzbhv zza;

    @Nullable
    private final Drawable zzb;

    @Nullable
    private final Uri zzc;
    private final double zzd;
    private final int zze;
    private final int zzf;

    public zzbun(zzbhv r4) {
        this.zza = r4;
        Uri r1 = null;
        IObjectWrapper r5 = r4.zzf();     // Catch: RemoteException -> L7
        if (r5 == null) goto L9;
        Drawable r6 = (Drawable) ObjectWrapper.unwrap(r5);     // Catch: RemoteException -> L7
    L10:
        this.zzb = r6;
        r1 = this.zza.zze();     // Catch: RemoteException -> L13
    L15:
        this.zzc = r1;
        double r2 = this.zza.zzb();     // Catch: RemoteException -> L18
    L20:
        this.zzd = r2;
        int r7 = -1;
        int r3 = this.zza.zzd();     // Catch: RemoteException -> L23
    L25:
        this.zze = r3;
        r7 = this.zza.zzc();     // Catch: RemoteException -> L28
    L30:
        this.zzf = r7;
        return;
    L28:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    L23:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        r3 = -1;
    L18:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        r2 = 1.0d;
    L13:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    L9:
        r6 = null;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        goto L9
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.Image
    @Nullable
    public final Drawable getDrawable() {
        return this.zzb;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.Image
    public final double getScale() {
        return this.zzd;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.Image
    @Nullable
    public final Uri getUri() {
        return this.zzc;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.Image
    public final int zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.Image
    public final int zzb() {
        return this.zze;
    }
}
