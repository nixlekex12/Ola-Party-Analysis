package com.facebook.ads.redexgen.X;

import android.media.MediaCodec;
import android.media.MediaCodec$OnFrameRenderedListener;
import android.os.Handler;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class IQ implements MediaCodec$OnFrameRenderedListener {
    public final /* synthetic */ C3F A00;

    public IQ(C3F r2, MediaCodec r3) {
        this.A00 = r2;
        r3.setOnFrameRenderedListener(this, new Handler());
    }

    public /* synthetic */ IQ(C3F r1, MediaCodec r2, IO r3) {
        this(r1, r2);
    }

    public final void onFrameRendered(MediaCodec r2, long r3, long r5) {
        if (this == this.A00.A00) goto L5;
        return;
    L5:
        this.A00.A1S();
    }
}
