package com.thunder.livesdk.video;

import com.yy.videoplayer.VideoDecodeEventNotify;
import com.yy.videoplayer.VideoRenderNotify;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public interface b {
    void onDecodedFrameData(long r1, int r3, int r4, byte[] r5, int r6, long r7);

    void onFirstFrameDecodeNotify(long r1, long r3, long r5);

    void onFirstFrameRenderNotify(long r1, int r3, int r4, long r5);

    void onHardwareDecodeErrorNotify(long r1, long r3, int r5);

    void onVideoDecodeNotify(VideoDecodeEventNotify r1);

    void onVideoRenderNotify(ArrayList<VideoRenderNotify> r1);

    void onViewStateNotify(long r1, int r3);
}
