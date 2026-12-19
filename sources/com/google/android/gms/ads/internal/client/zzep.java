package com.google.android.gms.ads.internal.client;

import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.MediaContent;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbhs;
import com.google.android.gms.internal.ads.zzbip;

/* JADX INFO: loaded from: classes2.dex */
public final class zzep implements MediaContent {
    private final zzbhs zza;
    private final VideoController zzb;

    @Nullable
    private final zzbip zzc;

    public zzep(zzbhs r2, @Nullable zzbip r3) {
        this.zzb = new VideoController();
        this.zza = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.ads.MediaContent
    public final float getAspectRatio() {
        return this.zza.zze();
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return 0.0f;
    }

    @Override // com.google.android.gms.ads.MediaContent
    public final float getCurrentTime() {
        return this.zza.zzf();
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return 0.0f;
    }

    @Override // com.google.android.gms.ads.MediaContent
    public final float getDuration() {
        return this.zza.zzg();
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return 0.0f;
    }

    @Override // com.google.android.gms.ads.MediaContent
    @Nullable
    public final Drawable getMainImage() {
        IObjectWrapper r0 = this.zza.zzi();     // Catch: RemoteException -> L6
        if (r0 == null) goto L12;
        return (Drawable) ObjectWrapper.unwrap(r0);
    L12:
        return null;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return null;
    }

    @Override // com.google.android.gms.ads.MediaContent
    public final VideoController getVideoController() {
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Exception occurred while getting video controller", e);
    L9:
        return this.zzb;
    L3:
        if (this.zza.zzh() == null) goto L9;
        this.zzb.zzb(this.zza.zzh());     // Catch: RemoteException -> L6
        goto L9
    }

    @Override // com.google.android.gms.ads.MediaContent
    public final boolean hasVideoContent() {
        return this.zza.zzl();
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return false;
    }

    @Override // com.google.android.gms.ads.MediaContent
    public final void setMainImage(@Nullable Drawable r2) {
        this.zza.zzj(ObjectWrapper.wrap(r2));     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    }

    @Override // com.google.android.gms.ads.MediaContent
    @Nullable
    public final zzbip zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.ads.MediaContent
    public final boolean zzb() {
        return this.zza.zzk();
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return false;
    }

    public final zzbhs zzc() {
        return this.zza;
    }
}
