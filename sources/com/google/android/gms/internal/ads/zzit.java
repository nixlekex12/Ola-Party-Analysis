package com.google.android.gms.internal.ads;

import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
final class zzit implements AudioManager.OnAudioFocusChangeListener {
    final /* synthetic */ zziv zza;
    private final Handler zzb;

    public zzit(zziv r1, Handler r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(final int r2) {
        Runnable r0 = new zzis(this, r2);
        this.zzb.post(r0);
    }
}
