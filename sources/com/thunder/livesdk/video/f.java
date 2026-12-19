package com.thunder.livesdk.video;

import android.content.Context;
import com.yy.videoplayer.VideoDecodeEventNotify;
import com.yy.videoplayer.VideoRenderNotify;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class f implements com.yy.videoplayer.b, com.yy.videoplayer.a {
    private Context a;
    private b b;

    public f(Context r1, b r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.yy.videoplayer.b
    public void a(long r1, String r3, byte[] r4, byte[] r5) {
    }

    @Override // com.yy.videoplayer.b
    public boolean b() {
        return ThunderVideoConfig.h();
    }

    @Override // com.yy.videoplayer.b
    public void c(long r8, long r10, int r12, int r13) {
        this.b.onFirstFrameRenderNotify(r8, r12, r13, r10);
    }

    @Override // com.yy.videoplayer.b
    public boolean d() {
        return true;
    }

    @Override // com.yy.videoplayer.b
    public void e(int r1, Map<Integer, Integer> r2) {
    }

    @Override // com.yy.videoplayer.a
    public void f(long r1, long r3) {
    }

    @Override // com.yy.videoplayer.b
    public void g(long r1, long r3, long r5, long r7, int r9) {
    }

    @Override // com.yy.videoplayer.b
    public void h(VideoDecodeEventNotify r2) {
        this.b.onVideoDecodeNotify(r2);
    }

    @Override // com.yy.videoplayer.b
    public void i(long r1, long r3, int r5, long r6) {
    }

    @Override // com.yy.videoplayer.b
    public void j(long r1, long r3, long r5, double r7) {
    }

    @Override // com.yy.videoplayer.b
    public void k(boolean r1, boolean r2, boolean r3, boolean r4) {
    }

    @Override // com.yy.videoplayer.b
    public void onDecodedFrameData(long r11, int r13, int r14, byte[] r15, int r16, long r17) {
        this.b.onDecodedFrameData(r11, r13, r14, r15, r16, r17);
    }

    @Override // com.yy.videoplayer.b
    public void onFirstFrameDecodeNotify(long r8, long r10, long r12) {
        this.b.onFirstFrameDecodeNotify(r8, r10, r12);
    }

    @Override // com.yy.videoplayer.b
    public void onHardwareDecodeErrorNotify(long r7, long r9, int r11) {
        this.b.onHardwareDecodeErrorNotify(r7, r9, r11);
    }

    @Override // com.yy.videoplayer.a
    public void onUpdateVideoSizeChanged(long r1, int r3, int r4) {
    }

    @Override // com.yy.videoplayer.b
    public void onVideoRenderNotify(ArrayList<VideoRenderNotify> r2) {
        this.b.onVideoRenderNotify(r2);
    }

    @Override // com.yy.videoplayer.b
    public void onViewStateNotify(long r2, int r4) {
        this.b.onViewStateNotify(r2, r4);
    }
}
