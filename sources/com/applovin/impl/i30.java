package com.applovin.impl;

import android.media.AudioTrack;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i30 {
    public static /* bridge */ /* synthetic */ int a(AudioTrack r0, ByteBuffer r1, int r2, int r3, long r4) {
        return r0.write(r1, r2, r3, r4);
    }
}
