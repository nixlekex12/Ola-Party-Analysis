package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.nativead.NativeAd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbul extends NativeAd.AdChoicesInfo {
    private final List zza;
    private String zzb;

    public zzbul(zzbho r5) {
        this.zza = new ArrayList();
        this.zzb = r5.zzg();     // Catch: RemoteException -> L5
    L23:
        Iterator r6 = r5.zzh().iterator();     // Catch: RemoteException -> L18
    L8:
        if (r6.hasNext() == false) goto L17;
        Object r1 = r6.next();     // Catch: RemoteException -> L18
        if ((r1 instanceof IBinder) == false) goto L13;
        zzbhv r2 = zzbhu.zzg((IBinder) r1);     // Catch: RemoteException -> L18
    L14:
        if (r2 == null) goto L8;
        this.zza.add(new zzbun(r2));     // Catch: RemoteException -> L18
        goto L8
    L13:
        r2 = null;
        goto L14
    L17:
        return;
    L18:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        this.zzb = "";
        goto L23
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.AdChoicesInfo
    public final List<NativeAd.Image> getImages() {
        return this.zza;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.AdChoicesInfo
    public final CharSequence getText() {
        return this.zzb;
    }
}
