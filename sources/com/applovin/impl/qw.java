package com.applovin.impl;

import android.media.MediaCodec;
import android.media.MediaCodec$OnFrameRenderedListener;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qw {
    public static /* bridge */ /* synthetic */ void a(MediaCodec r0, MediaCodec$OnFrameRenderedListener r1, Handler r2) {
        r0.setOnFrameRenderedListener(r1, r2);
    }
}
