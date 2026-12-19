package com.google.android.gms.ads.nativead;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.MediaContent;
import com.google.android.gms.ads.internal.util.client.zzm;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbip;

/* JADX INFO: loaded from: classes2.dex */
public class MediaView extends FrameLayout {

    @Nullable
    private MediaContent zza;
    private boolean zzb;
    private ImageView.ScaleType zzc;
    private boolean zzd;
    private zzb zze;
    private zzc zzf;

    public MediaView(@NonNull Context r1) {
        super(r1);
    }

    public MediaView(@NonNull Context r1, @NonNull AttributeSet r2) {
        super(r1, r2);
    }

    public MediaView(@NonNull Context r1, @NonNull AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @TargetApi(21)
    public MediaView(@NonNull Context r1, @NonNull AttributeSet r2, int r3, int r4) {
        super(r1, r2, r3, r4);
    }

    @Nullable
    public MediaContent getMediaContent() {
        return this.zza;
    }

    public void setImageScaleType(@NonNull ImageView.ScaleType r2) {
        this.zzd = true;
        this.zzc = r2;
        zzc r0 = this.zzf;
        if (r0 == null) goto L6;
        r0.zza.zzc(r2);
        return;
    }

    public void setMediaContent(@Nullable MediaContent r3) {
        this.zzb = true;
        this.zza = r3;
        zzb r0 = this.zze;
        if (r0 == null) goto L5;
        r0.zza.zzb(r3);
    L5:
        if (r3 == null) goto L25;
        zzbip r1 = r3.zza();     // Catch: RemoteException -> L18
        if (r1 != null) goto L10;
        return;
    L10:
        if (r3.hasVideoContent() == false) goto L13;
        boolean r4 = r1.zzs(ObjectWrapper.wrap(this));     // Catch: RemoteException -> L18
    L15:
        if (r4 == true) goto L24;
    L16:
        removeAllViews();     // Catch: RemoteException -> L18
        return;
    L24:
        return;
    L13:
        if (r3.zzb() == false) goto L16;
        r4 = r1.zzr(ObjectWrapper.wrap(this));     // Catch: RemoteException -> L18
    L18:
        e = move-exception;
        removeAllViews();
        zzm.zzh("", e);
        return;
    }

    protected final synchronized void zza(zzb r2) {
        monitor-enter(this);
        this.zze = r2;     // Catch: Throwable -> L10
        if (this.zzb == false) goto L8;
        MediaContent r0 = this.zza;     // Catch: Throwable -> L10
        r2.zza.zzb(r0);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    protected final synchronized void zzb(zzc r2) {
        monitor-enter(this);
        this.zzf = r2;     // Catch: Throwable -> L10
        if (this.zzd == false) goto L8;
        ImageView.ScaleType r0 = this.zzc;     // Catch: Throwable -> L10
        r2.zza.zzc(r0);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
