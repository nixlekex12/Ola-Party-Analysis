package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import com.google.android.gms.ads.admanager.AppEventListener;
import com.google.android.gms.ads.formats.OnAdManagerAdViewLoadedListener;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbkc extends zzbjf {
    private final OnAdManagerAdViewLoadedListener zza;

    public zzbkc(OnAdManagerAdViewLoadedListener r1) {
        this.zza = r1;
    }

    static /* bridge */ /* synthetic */ OnAdManagerAdViewLoadedListener zzc(zzbkc r0) {
        return r0.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbjg
    public final void zze(com.google.android.gms.ads.internal.client.zzbu r4, IObjectWrapper r5) {
        if (r4 == null) goto L32;
        if (r5 == null) goto L33;
        AdManagerAdView r1 = new AdManagerAdView((Context) ObjectWrapper.unwrap(r5));
        AppEventListener r6 = null;
    L15:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    L30:
    L24:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    L26:
        com.google.android.gms.ads.internal.util.client.zzf.zza.post(new zzbkb(this, r1, r4));
        return;
    L18:
        if ((r4.zzj() instanceof zzbbb) == false) goto L26;
        zzbbb r2 = (zzbbb) r4.zzj();     // Catch: RemoteException -> L24
        if (r2 == null) goto L22;
        r6 = r2.zzb();     // Catch: RemoteException -> L24
    L22:
        r1.setAppEventListener(r6);     // Catch: RemoteException -> L24
        goto L26
    L8:
        if ((r4.zzi() instanceof com.google.android.gms.ads.internal.client.zzg) == false) goto L30;
        com.google.android.gms.ads.internal.client.zzg r3 = (com.google.android.gms.ads.internal.client.zzg) r4.zzi();     // Catch: RemoteException -> L15
        if (r3 == null) goto L12;
        AdListener r7 = r3.zzb();     // Catch: RemoteException -> L15
    L13:
        r1.setAdListener(r7);     // Catch: RemoteException -> L15
        goto L30
    L12:
        r7 = null;
        goto L13
    L33:
        return;
    }
}
