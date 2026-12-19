package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.formats.MediaView;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbiq {
    private final zzbip zza;
    private final MediaView zzb;
    private final VideoController zzc;

    @VisibleForTesting
    public zzbiq(zzbip r5) {
        this.zzc = new VideoController();
        this.zza = r5;
        MediaView r1 = null;
        Context r6 = (Context) ObjectWrapper.unwrap(r5.zzh());     // Catch: RemoteException -> L5 Throwable -> L7
    L9:
        if (r6 == null) goto L18;
        MediaView r2 = new MediaView(r6);
        if (true != this.zza.zzs(ObjectWrapper.wrap(r2))) goto L18;
        r1 = r2;
    L16:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    L18:
        this.zzb = r1;
        return;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        r6 = null;
        goto L9
    }

    public final zzbip zza() {
        return this.zza;
    }

    @Nullable
    public final String zzb() {
        return this.zza.zzi();
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return null;
    }
}
