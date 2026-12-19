package com.applovin.impl;

import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s30 {
    public static /* bridge */ /* synthetic */ void a(AudioTrack r0, Executor r1, AudioTrack$StreamEventCallback r2) {
        r0.registerStreamEventCallback(r1, r2);
    }
}
