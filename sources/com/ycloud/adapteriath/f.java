package com.ycloud.adapteriath;

import com.ycloud.mediafilters.FrameConsumer;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class f implements FrameConsumer {
    private tv.athena.live.vsprotocol.c a;
    private AtomicInteger b;
    private AtomicInteger c;
    private int d;

    public f(tv.athena.live.vsprotocol.c r3, int r4, int r5, int r6) {
        this.b = new AtomicInteger(720);
        this.c = new AtomicInteger(1280);
        this.d = 0;
        this.a = r3;
        this.b.set(r4);
        this.c.set(r5);
        this.d = r6;
        com.ycloud.toolbox.log.c.a("ATHVideoFrameConsumerWrapper", "Instantiate width:" + r4 + ", height:" + r5 + ", rotation:" + r6);
    }

    @Override // com.ycloud.mediafilters.FrameConsumer
    public int getHeight() {
        return this.c.get();
    }

    @Override // com.ycloud.mediafilters.FrameConsumer
    public int getRotation() {
        return this.d;
    }

    @Override // com.ycloud.mediafilters.FrameConsumer
    public int getWidth() {
        return this.b.get();
    }

    @Override // com.ycloud.mediafilters.FrameConsumer
    public void onFeeding(int r10, long r11, int r13, int r14) {
        tv.athena.live.vsprotocol.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.consumeTextureFrame(r10, 3553, r13, r14, 0, r11, com.ycloud.toolbox.gles.utils.b.g);
        return;
    }

    @Override // com.ycloud.mediafilters.FrameConsumer
    public void onFeeding(ByteBuffer r9, long r10, int r12, int r13) {
        tv.athena.live.vsprotocol.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.consumeByteArrayFrame(r9.array(), 1, r12, r13, this.d, r10);
        return;
    }

    @Override // com.ycloud.mediafilters.FrameConsumer
    public void setHeight(int r3) {
        this.c.set(r3);
        com.ycloud.toolbox.log.c.a("ATHVideoFrameConsumerWrapper", "Change height:" + r3);
    }

    @Override // com.ycloud.mediafilters.FrameConsumer
    public void setWidth(int r3) {
        this.b.set(r3);
        com.ycloud.toolbox.log.c.a("ATHVideoFrameConsumerWrapper", "Change width:" + r3);
    }
}
