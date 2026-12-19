package org.twebrtc;

import android.graphics.Matrix;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes12.dex */
public class VideoFrame implements RefCounted {
    public ByteBuffer[] augmentedData;
    public final Buffer buffer;
    public final int rotation;
    public final long timestampNs;

    public interface Buffer extends RefCounted {
        @CalledByNative("Buffer")
        Buffer cropAndScale(int r1, int r2, int r3, int r4, int r5, int r6);

        @CalledByNative("Buffer")
        int getBufferType();

        @CalledByNative("Buffer")
        int getHeight();

        @CalledByNative("Buffer")
        int getWidth();

        @Override // org.twebrtc.RefCounted
        @CalledByNative("Buffer")
        void release();

        @Override // org.twebrtc.RefCounted
        @CalledByNative("Buffer")
        void retain();

        @Nullable
        @CalledByNative("Buffer")
        I420Buffer toI420();
    }

    public interface I420Buffer extends Buffer {
        @Override // org.twebrtc.VideoFrame.Buffer
        int getBufferType();

        @CalledByNative("I420Buffer")
        ByteBuffer getDataU();

        @CalledByNative("I420Buffer")
        ByteBuffer getDataV();

        @CalledByNative("I420Buffer")
        ByteBuffer getDataY();

        @CalledByNative("I420Buffer")
        int getStrideU();

        @CalledByNative("I420Buffer")
        int getStrideV();

        @CalledByNative("I420Buffer")
        int getStrideY();
    }

    public interface TextureBuffer extends Buffer {

        public static final enum Type extends Enum<Type> {
            public static final /* synthetic */ Type[] $VALUES = null;
            public static final Type OES = null;
            public static final Type RGB = null;
            public final int glTarget;

            static {
                Type r0 = new Type("OES", 0, 36197);
                OES = r0;
                Type r1 = new Type("RGB", 1, 3553);
                RGB = r1;
                $VALUES = new Type[]{r0, r1};
            }

            public Type(String r1, int r2, int r3) {
                super(r1, r2);
                this.glTarget = r3;
            }

            public static Type valueOf(String r1) {
                return (Type) Enum.valueOf(Type.class, r1);
            }

            public static Type[] values() {
                return (Type[]) $VALUES.clone();
            }

            public int getGlTarget() {
                return this.glTarget;
            }
        }

        TextureBuffer applyTransformMatrix(Matrix r1, int r2, int r3);

        int getTextureId();

        Matrix getTransformMatrix();

        Type getType();
    }

    @CalledByNative
    public VideoFrame(Buffer r2, int r3, long r4) {
        if (r2 == null) goto L11;
        if ((r3 % 90) != 0) goto L9;
        this.buffer = r2;
        this.rotation = r3;
        this.timestampNs = r4;
        return;
    L9:
        throw new IllegalArgumentException("rotation must be a multiple of 90");
    L11:
        throw new IllegalArgumentException("buffer not allowed to be null");
    }

    public ByteBuffer[] getAugmentedData() {
        return this.augmentedData;
    }

    @CalledByNative
    public Buffer getBuffer() {
        return this.buffer;
    }

    public int getRotatedHeight() {
        if ((this.rotation % 180) != 0) goto L7;
        return this.buffer.getHeight();
    L7:
        return this.buffer.getWidth();
    }

    public int getRotatedWidth() {
        if ((this.rotation % 180) != 0) goto L7;
        return this.buffer.getWidth();
    L7:
        return this.buffer.getHeight();
    }

    @CalledByNative
    public int getRotation() {
        return this.rotation;
    }

    @CalledByNative
    public long getTimestampNs() {
        return this.timestampNs;
    }

    @Override // org.twebrtc.RefCounted
    @CalledByNative
    public void release() {
        this.buffer.release();
    }

    @Override // org.twebrtc.RefCounted
    public void retain() {
        this.buffer.retain();
    }

    @CalledByNative
    public void setAugmentedData(ByteBuffer[] r1) {
        this.augmentedData = r1;
    }
}
