package com.applovin.impl;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a30 {
    public static /* bridge */ /* synthetic */ boolean a(AudioFormat r0, AudioAttributes r1) {
        return AudioManager.isOffloadedPlaybackSupported(r0, r1);
    }
}
