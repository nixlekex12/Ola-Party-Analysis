package com.applovin.impl;

import android.media.AudioFocusRequest;
import android.media.AudioManager;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e00 {
    public static /* bridge */ /* synthetic */ AudioFocusRequest.Builder a(AudioFocusRequest.Builder r0, AudioManager.OnAudioFocusChangeListener r1) {
        return r0.setOnAudioFocusChangeListener(r1);
    }
}
