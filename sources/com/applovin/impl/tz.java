package com.applovin.impl;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tz {
    public static /* bridge */ /* synthetic */ boolean a(AudioFormat r0, AudioAttributes r1) {
        return AudioTrack.isDirectPlaybackSupported(r0, r1);
    }
}
