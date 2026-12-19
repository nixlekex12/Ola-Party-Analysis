package com.tencent.tcr.sdk.plugin.impl;

import android.graphics.Matrix;
import com.tencent.tcr.sdk.api.VideoFrame;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class r implements VideoFrame {
    public final org.twebrtc.VideoFrame a;
    public final VideoFrame.Buffer b;

    public class a implements VideoFrame.I420Buffer {
        public final org.twebrtc.VideoFrame.I420Buffer a;

        public a(r r1, org.twebrtc.VideoFrame.I420Buffer r2) {
            this.a = r2;
        }

        @Override // com.tencent.tcr.sdk.api.VideoFrame.I420Buffer
        public ByteBuffer getDataU() {
            return this.a.getDataU();
        }

        @Override // com.tencent.tcr.sdk.api.VideoFrame.I420Buffer
        public ByteBuffer getDataV() {
            return this.a.getDataV();
        }

        @Override // com.tencent.tcr.sdk.api.VideoFrame.I420Buffer
        public ByteBuffer getDataY() {
            return this.a.getDataY();
        }

        @Override // com.tencent.tcr.sdk.api.VideoFrame.I420Buffer
        public int getStrideU() {
            return this.a.getStrideU();
        }

        @Override // com.tencent.tcr.sdk.api.VideoFrame.I420Buffer
        public int getStrideV() {
            return this.a.getStrideV();
        }

        @Override // com.tencent.tcr.sdk.api.VideoFrame.I420Buffer
        public int getStrideY() {
            return this.a.getStrideY();
        }

        @Override // com.tencent.tcr.sdk.api.VideoFrame.Buffer
        public void release() {
            this.a.release();
        }

        @Override // com.tencent.tcr.sdk.api.VideoFrame.Buffer
        public void retain() {
            this.a.retain();
        }

        @Override // com.tencent.tcr.sdk.api.VideoFrame.Buffer
        public VideoFrame.I420Buffer toI420() {
            return this;
        }
    }

    public class b implements VideoFrame.TextureBuffer {
        public final org.twebrtc.VideoFrame.TextureBuffer a;
        public final /* synthetic */ r b;

        public b(r r1, org.twebrtc.VideoFrame.TextureBuffer r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.tencent.tcr.sdk.api.VideoFrame.TextureBuffer
        public int getTextureID() {
            return this.a.getTextureId();
        }

        @Override // com.tencent.tcr.sdk.api.VideoFrame.TextureBuffer
        public Matrix getTransformMatrix() {
            return this.a.getTransformMatrix();
        }

        @Override // com.tencent.tcr.sdk.api.VideoFrame.Buffer
        public void release() {
            this.a.release();
        }

        @Override // com.tencent.tcr.sdk.api.VideoFrame.Buffer
        public void retain() {
            this.a.retain();
        }

        @Override // com.tencent.tcr.sdk.api.VideoFrame.Buffer
        public VideoFrame.I420Buffer toI420() {
            return new a(this.b, this.a.toI420());
        }
    }

    public r(org.twebrtc.VideoFrame r2) {
        this.a = r2;
        if ((r2.getBuffer() instanceof org.twebrtc.VideoFrame.TextureBuffer) == false) goto L5;
        VideoFrame.Buffer r0 = new b(this, (org.twebrtc.VideoFrame.TextureBuffer) r2.getBuffer());
    L6:
        this.b = r0;
        return;
    L5:
        r0 = new a(this, (org.twebrtc.VideoFrame.I420Buffer) r2.getBuffer());
        goto L6
    }

    @Override // com.tencent.tcr.sdk.api.VideoFrame
    public VideoFrame.Buffer getBuffer() {
        return this.b;
    }

    @Override // com.tencent.tcr.sdk.api.VideoFrame
    public int getHeight() {
        return this.a.getBuffer().getHeight();
    }

    @Override // com.tencent.tcr.sdk.api.VideoFrame
    public int getRotation() {
        return this.a.getRotation();
    }

    @Override // com.tencent.tcr.sdk.api.VideoFrame
    public long getTimestampNs() {
        return this.a.getTimestampNs();
    }

    @Override // com.tencent.tcr.sdk.api.VideoFrame
    public int getWidth() {
        return this.a.getBuffer().getWidth();
    }

    @Override // com.tencent.tcr.sdk.api.VideoFrame
    public void release() {
        this.a.release();
    }

    @Override // com.tencent.tcr.sdk.api.VideoFrame
    public void retain() {
        this.a.retain();
    }
}
