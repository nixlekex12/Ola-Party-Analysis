package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.ads.formats.NativeAd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbhp extends NativeAd.AdChoicesInfo {
    private final zzbho zza;
    private final List zzb;
    private String zzc;

    public zzbhp(zzbho r5) {
        this.zzb = new ArrayList();
        this.zza = r5;
        this.zzc = r5.zzg();     // Catch: RemoteException -> L5
    L26:
        Iterator r6 = r5.zzh().iterator();     // Catch: RemoteException -> L23
    L8:
        if (r6.hasNext() == false) goto L22;
        Object r1 = r6.next();     // Catch: RemoteException -> L23
        zzbhv r3 = null;
        if ((r1 instanceof IBinder) == false) goto L19;
        IBinder r2 = (IBinder) r1;     // Catch: RemoteException -> L23
        if (r2 == null) goto L19;
        IInterface r4 = r2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");     // Catch: RemoteException -> L23
        if ((r4 instanceof zzbhv) == false) goto L18;
        r3 = (zzbhv) r4;     // Catch: RemoteException -> L23
        goto L19
    L18:
        r3 = new zzbht(r2);     // Catch: RemoteException -> L23
    L19:
        if (r3 == null) goto L8;
        this.zzb.add(new zzbhw(r3));     // Catch: RemoteException -> L23
        goto L8
    L22:
        return;
    L23:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        this.zzc = "";
        goto L26
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.AdChoicesInfo
    public final List<NativeAd.Image> getImages() {
        return this.zzb;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.AdChoicesInfo
    public final CharSequence getText() {
        return this.zzc;
    }
}
