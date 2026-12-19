package com.google.android.gms.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzdq;
import com.google.android.gms.ads.internal.client.zzfj;
import com.google.android.gms.ads.internal.util.client.zzm;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes2.dex */
public final class VideoController {
    private final Object zza;

    @Nullable
    private zzdq zzb;

    @Nullable
    private VideoLifecycleCallbacks zzc;

    public static abstract class VideoLifecycleCallbacks {
        public VideoLifecycleCallbacks() {
        }

        public void onVideoEnd() {
        }

        public void onVideoMute(boolean r1) {
        }

        public void onVideoPause() {
        }

        public void onVideoPlay() {
        }

        public void onVideoStart() {
        }
    }

    public VideoController() {
        this.zza = new Object();
    }

    @KeepForSdk
    public int getPlaybackState() {
        Object r0 = this.zza;
        monitor-enter(r0);
        zzdq r1 = this.zzb;     // Catch: Throwable -> L15
        if (r1 != null) goto L18;
        monitor-exit(r0);     // Catch: Throwable -> L15
        return 0;
    L18:
        int r2 = r1.zzh();     // Catch: RemoteException -> L11 Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r2;
    L11:
        e = move-exception;
        zzm.zzh("Unable to call getPlaybackState on video controller.", e);     // Catch: Throwable -> L15
        return 0;
    L15:
        th = move-exception;
        throw th;
    }

    @Nullable
    public VideoLifecycleCallbacks getVideoLifecycleCallbacks() {
        Object r0 = this.zza;
        monitor-enter(r0);
        VideoLifecycleCallbacks r1 = this.zzc;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public boolean hasVideoContent() {
        Object r0 = this.zza;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.zzb == null) goto L7;
        boolean r1 = true;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = false;
        goto L8
    }

    public boolean isClickToExpandEnabled() {
        Object r0 = this.zza;
        monitor-enter(r0);
        zzdq r1 = this.zzb;     // Catch: Throwable -> L15
        if (r1 != null) goto L18;
        monitor-exit(r0);     // Catch: Throwable -> L15
        return false;
    L18:
        boolean r2 = r1.zzo();     // Catch: RemoteException -> L11 Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r2;
    L11:
        e = move-exception;
        zzm.zzh("Unable to call isClickToExpandEnabled.", e);     // Catch: Throwable -> L15
        return false;
    L15:
        th = move-exception;
        throw th;
    }

    public boolean isCustomControlsEnabled() {
        Object r0 = this.zza;
        monitor-enter(r0);
        zzdq r1 = this.zzb;     // Catch: Throwable -> L15
        if (r1 != null) goto L18;
        monitor-exit(r0);     // Catch: Throwable -> L15
        return false;
    L18:
        boolean r2 = r1.zzp();     // Catch: RemoteException -> L11 Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r2;
    L11:
        e = move-exception;
        zzm.zzh("Unable to call isUsingCustomPlayerControls.", e);     // Catch: Throwable -> L15
        return false;
    L15:
        th = move-exception;
        throw th;
    }

    public boolean isMuted() {
        Object r0 = this.zza;
        monitor-enter(r0);
        zzdq r1 = this.zzb;     // Catch: Throwable -> L15
        if (r1 != null) goto L18;
        monitor-exit(r0);     // Catch: Throwable -> L15
        return true;
    L18:
        boolean r2 = r1.zzq();     // Catch: RemoteException -> L11 Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r2;
    L11:
        e = move-exception;
        zzm.zzh("Unable to call isMuted on video controller.", e);     // Catch: Throwable -> L15
        return true;
    L15:
        th = move-exception;
        throw th;
    }

    public void mute(boolean r3) {
        Object r0 = this.zza;
        monitor-enter(r0);
        zzdq r1 = this.zzb;     // Catch: Throwable -> L14
        if (r1 != null) goto L17;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L17:
        r1.zzj(r3);     // Catch: RemoteException -> L10 Throwable -> L14
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L10:
        e = move-exception;
        zzm.zzh("Unable to call mute on video controller.", e);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    public void pause() {
        Object r0 = this.zza;
        monitor-enter(r0);
        zzdq r1 = this.zzb;     // Catch: Throwable -> L14
        if (r1 != null) goto L17;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L17:
        r1.zzk();     // Catch: RemoteException -> L10 Throwable -> L14
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L10:
        e = move-exception;
        zzm.zzh("Unable to call pause on video controller.", e);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    public void play() {
        Object r0 = this.zza;
        monitor-enter(r0);
        zzdq r1 = this.zzb;     // Catch: Throwable -> L14
        if (r1 != null) goto L17;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L17:
        r1.zzl();     // Catch: RemoteException -> L10 Throwable -> L14
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L10:
        e = move-exception;
        zzm.zzh("Unable to call play on video controller.", e);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    public void setVideoLifecycleCallbacks(@Nullable VideoLifecycleCallbacks r4) {
        Object r0 = this.zza;
        monitor-enter(r0);
        this.zzc = r4;     // Catch: Throwable -> L17
        zzdq r1 = this.zzb;     // Catch: Throwable -> L17
        if (r1 != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L8:
        if (r4 != null) goto L21;
        zzfj r5 = null;
    L11:
        r1.zzm(r5);     // Catch: RemoteException -> L13 Throwable -> L17
    L15:
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L13:
        e = move-exception;
        zzm.zzh("Unable to call setVideoLifecycleCallbacks on video controller.", e);     // Catch: Throwable -> L17
        goto L15
    L21:
        r5 = new zzfj(r4);     // Catch: RemoteException -> L13 Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    public void stop() {
        Object r0 = this.zza;
        monitor-enter(r0);
        zzdq r1 = this.zzb;     // Catch: Throwable -> L14
        if (r1 != null) goto L17;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L17:
        r1.zzn();     // Catch: RemoteException -> L10 Throwable -> L14
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L10:
        e = move-exception;
        zzm.zzh("Unable to call stop on video controller.", e);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final zzdq zza() {
        Object r0 = this.zza;
        monitor-enter(r0);
        zzdq r1 = this.zzb;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zzb(@Nullable zzdq r2) {
        Object r0 = this.zza;
        monitor-enter(r0);
        this.zzb = r2;     // Catch: Throwable -> L9
        VideoLifecycleCallbacks r3 = this.zzc;     // Catch: Throwable -> L9
        if (r3 == null) goto L7;
        setVideoLifecycleCallbacks(r3);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
