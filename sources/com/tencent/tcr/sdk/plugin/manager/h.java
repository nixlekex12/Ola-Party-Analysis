package com.tencent.tcr.sdk.plugin.manager;

import com.tencent.tcr.sdk.plugin.webrtc.b0;
import org.twebrtc.VideoFrame;
import org.twebrtc.VideoSink;

/* JADX INFO: loaded from: classes4.dex */
public class h implements VideoSink {
    public volatile b0 a;
    public volatile VideoSink b;

    public h() {
    }

    @Override // org.twebrtc.VideoSink
    public void onFrame(VideoFrame r2) {
        VideoSink r0 = this.b;
        if (r0 == null) goto L5;
        r0.onFrame(r2);
    L5:
        b0 r1 = this.a;
        if (r1 == null) goto L9;
        r1.onFrame(r2);
        return;
    }
}
