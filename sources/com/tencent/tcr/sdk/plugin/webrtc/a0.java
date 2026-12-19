package com.tencent.tcr.sdk.plugin.webrtc;

import org.twebrtc.VideoCodecStatus;
import org.twebrtc.VideoDecoder;

/* JADX INFO: loaded from: classes4.dex */
public class a0 implements VideoDecoder.DecoderObserver {
    public a0() {
    }

    @Override // org.twebrtc.VideoDecoder.DecoderObserver
    public void onCreateFailed() {
        com.tencent.component.utils.d.a("VideoDecodeObserverImpl", "onCreateFailed");
    }

    @Override // org.twebrtc.VideoDecoder.DecoderObserver
    public void onCreateSuccess(boolean r3) {
        com.tencent.component.utils.d.a("VideoDecodeObserverImpl", "onCreateSuccess hw:" + r3);
    }

    @Override // org.twebrtc.VideoDecoder.DecoderObserver
    public void onDecodeError(boolean r4, VideoCodecStatus r5) {
        String r0 = "onDecodeError hwCodec:" + r4 + " videoCodecStatus:" + r5;
        com.tencent.component.utils.d.a("VideoDecodeObserverImpl", r0);
        com.tencent.tcr.sdk.plugin.manager.g r1 = com.tencent.tcr.sdk.plugin.manager.g.e.a;
        r1.a(r0);
        if (r5 != VideoCodecStatus.ERROR) goto L8;
        if (r4 == false) goto L6;
        long r6 = 1;
    L10:
        r1.a("decode_failed", Long.valueOf(r6));
        return;
    L6:
        r6 = 2;
        goto L10
    L8:
        if (r5 != VideoCodecStatus.FALLBACK_SOFTWARE) goto L12;
        r6 = 3;
        goto L10
    }

    @Override // org.twebrtc.VideoDecoder.DecoderObserver
    public void onInitResult(boolean r3, VideoCodecStatus r4) {
        com.tencent.component.utils.d.a("VideoDecodeObserverImpl", "onInitResult hwCodec:" + r3 + " videoCodecStatus:" + r4);
    }
}
