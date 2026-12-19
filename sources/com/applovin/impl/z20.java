package com.applovin.impl;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z20 {
    public static /* bridge */ /* synthetic */ int a(AudioFormat r0, AudioAttributes r1) {
        return AudioManager.getPlaybackOffloadSupport(r0, r1);
    }
}
