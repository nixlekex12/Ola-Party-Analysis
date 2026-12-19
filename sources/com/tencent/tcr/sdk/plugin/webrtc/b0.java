package com.tencent.tcr.sdk.plugin.webrtc;

import org.twebrtc.VideoFrame;
import org.twebrtc.VideoSink;

/* JADX INFO: loaded from: classes4.dex */
public class b0 implements VideoSink {
    public com.tencent.tcr.sdk.api.VideoSink a;

    public b0(com.tencent.tcr.sdk.api.VideoSink r1) {
        this.a = r1;
    }

    @Override // org.twebrtc.VideoSink
    public void onFrame(VideoFrame r2) {
        com.tencent.tcr.sdk.plugin.impl.r r0 = new com.tencent.tcr.sdk.plugin.impl.r(r2);
        this.a.onFrame(r0);
    }
}
