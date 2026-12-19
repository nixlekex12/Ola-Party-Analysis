package com.facebook.ads.redexgen.X;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class QW implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ C8D A00;

    public QW(C8D r1) {
        this.A00 = r1;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int r3) {
        new Handler(Looper.getMainLooper()).post(new LL(this, r3));
    }
}
