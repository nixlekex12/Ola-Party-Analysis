package com.google.android.gms.maps.model;

import android.graphics.Bitmap;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class BitmapDescriptorFactory {
    private static com.google.android.gms.internal.maps.zze zzcm;

    private BitmapDescriptorFactory() {
    }

    public static BitmapDescriptor defaultMarker() {
        return new BitmapDescriptor(zzg().zzi());
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public static BitmapDescriptor defaultMarker(float r2) {
        return new BitmapDescriptor(zzg().zza(r2));
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public static BitmapDescriptor fromAsset(String r2) {
        return new BitmapDescriptor(zzg().zza(r2));
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public static BitmapDescriptor fromBitmap(Bitmap r2) {
        return new BitmapDescriptor(zzg().zza(r2));
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public static BitmapDescriptor fromFile(String r2) {
        return new BitmapDescriptor(zzg().zzb(r2));
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public static BitmapDescriptor fromPath(String r2) {
        return new BitmapDescriptor(zzg().zzc(r2));
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public static BitmapDescriptor fromResource(int r2) {
        return new BitmapDescriptor(zzg().zza(r2));
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public static void zza(com.google.android.gms.internal.maps.zze r1) {
        if (zzcm == null) goto L5;
        return;
    L5:
        zzcm = (com.google.android.gms.internal.maps.zze) Preconditions.checkNotNull(r1);
    }

    private static com.google.android.gms.internal.maps.zze zzg() {
        return (com.google.android.gms.internal.maps.zze) Preconditions.checkNotNull(zzcm, "IBitmapDescriptorFactory is not initialized");
    }
}
