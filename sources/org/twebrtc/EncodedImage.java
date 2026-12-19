package org.twebrtc;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes12.dex */
public class EncodedImage implements RefCounted {
    public final ByteBuffer buffer;
    public final long captureTimeMs;
    public final long captureTimeNs;
    public final int encodedHeight;
    public final int encodedWidth;
    public final FrameType frameType;

    @Nullable
    public final Integer qp;
    public final RefCountDelegate refCountDelegate;
    public final int rotation;

    /* JADX INFO: renamed from: org.twebrtc.EncodedImage$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {
        public ByteBuffer buffer;
        public long captureTimeNs;
        public int encodedHeight;
        public int encodedWidth;
        public FrameType frameType;

        @Nullable
        public Integer qp;

        @Nullable
        public Runnable releaseCallback;
        public int rotation;

        public Builder() {
        }

        public /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public EncodedImage createEncodedImage() {
            return new EncodedImage(this.buffer, this.releaseCallback, this.encodedWidth, this.encodedHeight, this.captureTimeNs, this.frameType, this.rotation, this.qp, null);
        }

        public Builder setBuffer(ByteBuffer r1, @Nullable Runnable r2) {
            this.buffer = r1;
            this.releaseCallback = r2;
            return this;
        }

        @Deprecated
        public Builder setCaptureTimeMs(long r2) {
            this.captureTimeNs = TimeUnit.MILLISECONDS.toNanos(r2);
            return this;
        }

        public Builder setCaptureTimeNs(long r1) {
            this.captureTimeNs = r1;
            return this;
        }

        public Builder setEncodedHeight(int r1) {
            this.encodedHeight = r1;
            return this;
        }

        public Builder setEncodedWidth(int r1) {
            this.encodedWidth = r1;
            return this;
        }

        public Builder setFrameType(FrameType r1) {
            this.frameType = r1;
            return this;
        }

        public Builder setQp(@Nullable Integer r1) {
            this.qp = r1;
            return this;
        }

        public Builder setRotation(int r1) {
            this.rotation = r1;
            return this;
        }
    }

    public static final enum FrameType extends Enum<FrameType> {
        public static final /* synthetic */ FrameType[] $VALUES = null;
        public static final FrameType EmptyFrame = null;
        public static final FrameType VideoFrameDelta = null;
        public static final FrameType VideoFrameKey = null;
        public final int nativeIndex;

        static {
            FrameType r0 = new FrameType("EmptyFrame", 0, 0);
            EmptyFrame = r0;
            FrameType r1 = new FrameType("VideoFrameKey", 1, 3);
            VideoFrameKey = r1;
            FrameType r3 = new FrameType("VideoFrameDelta", 2, 4);
            VideoFrameDelta = r3;
            $VALUES = new FrameType[]{r0, r1, r3};
        }

        public FrameType(String r1, int r2, int r3) {
            super(r1, r2);
            this.nativeIndex = r3;
        }

        @CalledByNative("FrameType")
        public static FrameType fromNativeIndex(int r5) {
            FrameType[] r0 = values();
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L9;
            FrameType r3 = r0[r2];
            if (r3.getNative() == r5) goto L6;
            r2 = r2 + 1;
            goto L3
        L6:
            return r3;
        L9:
            throw new IllegalArgumentException("Unknown native frame type: " + r5);
        }

        public static FrameType valueOf(String r1) {
            return (FrameType) Enum.valueOf(FrameType.class, r1);
        }

        public static FrameType[] values() {
            return (FrameType[]) $VALUES.clone();
        }

        public int getNative() {
            return this.nativeIndex;
        }
    }

    @CalledByNative
    public EncodedImage(ByteBuffer r1, @Nullable Runnable r2, int r3, int r4, long r5, FrameType r7, int r8, @Nullable Integer r9) {
        this.buffer = r1;
        this.encodedWidth = r3;
        this.encodedHeight = r4;
        this.captureTimeMs = TimeUnit.NANOSECONDS.toMillis(r5);
        this.captureTimeNs = r5;
        this.frameType = r7;
        this.rotation = r8;
        this.qp = r9;
        this.refCountDelegate = new RefCountDelegate(r2);
    }

    public /* synthetic */ EncodedImage(ByteBuffer r1, Runnable r2, int r3, int r4, long r5, FrameType r7, int r8, Integer r9, AnonymousClass1 r10) {
        this(r1, r2, r3, r4, r5, r7, r8, r9);
    }

    public static Builder builder() {
        return new Builder(null);
    }

    @CalledByNative
    private ByteBuffer getBuffer() {
        return this.buffer;
    }

    @CalledByNative
    private long getCaptureTimeNs() {
        return this.captureTimeNs;
    }

    @CalledByNative
    private int getEncodedHeight() {
        return this.encodedHeight;
    }

    @CalledByNative
    private int getEncodedWidth() {
        return this.encodedWidth;
    }

    @CalledByNative
    private int getFrameType() {
        return this.frameType.getNative();
    }

    @Nullable
    @CalledByNative
    private Integer getQp() {
        return this.qp;
    }

    @CalledByNative
    private int getRotation() {
        return this.rotation;
    }

    @Override // org.twebrtc.RefCounted
    public void release() {
        this.refCountDelegate.release();
    }

    @Override // org.twebrtc.RefCounted
    public void retain() {
        this.refCountDelegate.retain();
    }
}
