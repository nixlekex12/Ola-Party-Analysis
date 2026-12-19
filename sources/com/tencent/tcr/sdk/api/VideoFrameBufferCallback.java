package com.tencent.tcr.sdk.api;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public interface VideoFrameBufferCallback {
    void onMediaCodecFormat(String r1, int r2, int r3);

    void onVideoBufferCallback(ByteBuffer r1, int r2, int r3, long r4);
}
