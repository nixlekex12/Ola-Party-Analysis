package com.yy.videoplayer;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public interface b {
    void a(long r1, String r3, byte[] r4, byte[] r5);

    boolean b();

    void c(long r1, long r3, int r5, int r6);

    boolean d();

    void e(int r1, Map<Integer, Integer> r2);

    void g(long r1, long r3, long r5, long r7, int r9);

    void h(VideoDecodeEventNotify r1);

    void i(long r1, long r3, int r5, long r6);

    void j(long r1, long r3, long r5, double r7);

    void k(boolean r1, boolean r2, boolean r3, boolean r4);

    void onDecodedFrameData(long r1, int r3, int r4, byte[] r5, int r6, long r7);

    void onFirstFrameDecodeNotify(long r1, long r3, long r5);

    void onHardwareDecodeErrorNotify(long r1, long r3, int r5);

    void onVideoRenderNotify(ArrayList<VideoRenderNotify> r1);

    void onViewStateNotify(long r1, int r3);
}
