package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.VideoController;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdrc extends VideoController.VideoLifecycleCallbacks {
    private final zzdlt zza;

    public zzdrc(zzdlt r1) {
        this.zza = r1;
    }

    @Nullable
    private static com.google.android.gms.ads.internal.client.zzdt zza(zzdlt r1) {
        com.google.android.gms.ads.internal.client.zzdq r2 = r1.zzj();
        if (r2 != null) goto L8;
        return null;
    L8:
        return r2.zzi();
    L7:
        return null;
    }

    @Override // com.google.android.gms.ads.VideoController.VideoLifecycleCallbacks
    public final void onVideoEnd() {
        com.google.android.gms.ads.internal.client.zzdt r0 = zza(this.zza);
        if (r0 != null) goto L10;
        return;
    L10:
        r0.zze();     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Unable to call onVideoEnd()", e);
    }

    @Override // com.google.android.gms.ads.VideoController.VideoLifecycleCallbacks
    public final void onVideoPause() {
        com.google.android.gms.ads.internal.client.zzdt r0 = zza(this.zza);
        if (r0 != null) goto L10;
        return;
    L10:
        r0.zzg();     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Unable to call onVideoEnd()", e);
    }

    @Override // com.google.android.gms.ads.VideoController.VideoLifecycleCallbacks
    public final void onVideoStart() {
        com.google.android.gms.ads.internal.client.zzdt r0 = zza(this.zza);
        if (r0 != null) goto L10;
        return;
    L10:
        r0.zzi();     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Unable to call onVideoEnd()", e);
    }
}
