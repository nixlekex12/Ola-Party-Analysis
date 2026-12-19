package com.ycloud.mediacodec.engine;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(18)
public class QueuedMuxer {
    private MediaFormat mAudioFormat;
    private int mAudioTrackIndex;
    private ByteBuffer mByteBuffer;
    private boolean mEnabledAudio;
    private final Listener mListener;
    private final MediaMuxer mMuxer;
    private final List<SampleInfo> mSampleInfoList;
    private boolean mStarted;
    private MediaFormat mVideoFormat;
    private int mVideoTrackIndex;

    /* JADX INFO: renamed from: com.ycloud.mediacodec.engine.QueuedMuxer$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$ycloud$mediacodec$engine$QueuedMuxer$SampleType = null;

        static {
            int[] r0 = new int[SampleType.values().length];
            $SwitchMap$com$ycloud$mediacodec$engine$QueuedMuxer$SampleType = r0;
            r0[SampleType.VIDEO.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            $SwitchMap$com$ycloud$mediacodec$engine$QueuedMuxer$SampleType[SampleType.AUDIO.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public interface Listener {
        void onDetermineOutputFormat();
    }

    private static class SampleInfo {
        private final int mFlags;
        private final long mPresentationTimeUs;
        private final SampleType mSampleType;
        private final int mSize;

        private SampleInfo(SampleType r1, int r2, MediaCodec.BufferInfo r3) {
            this.mSampleType = r1;
            this.mSize = r2;
            this.mPresentationTimeUs = r3.presentationTimeUs;
            this.mFlags = r3.flags;
        }

        /* synthetic */ SampleInfo(SampleType r1, int r2, MediaCodec.BufferInfo r3, AnonymousClass1 r4) {
            this(r1, r2, r3);
        }

        static /* synthetic */ void access$000(SampleInfo r0, MediaCodec.BufferInfo r1, int r2) {
            r0.writeToBufferInfo(r1, r2);
        }

        static /* synthetic */ SampleType access$100(SampleInfo r0) {
            return r0.mSampleType;
        }

        static /* synthetic */ int access$200(SampleInfo r0) {
            return r0.mSize;
        }

        private void writeToBufferInfo(MediaCodec.BufferInfo r7, int r8) {
            r7.set(r8, this.mSize, this.mPresentationTimeUs, this.mFlags);
        }
    }

    public static final enum SampleType extends Enum<SampleType> {
        private static final /* synthetic */ SampleType[] $VALUES = null;
        public static final SampleType AUDIO = null;
        public static final SampleType VIDEO = null;

        static {
            SampleType r0 = new SampleType("VIDEO", 0);
            VIDEO = r0;
            SampleType r1 = new SampleType("AUDIO", 1);
            AUDIO = r1;
            $VALUES = new SampleType[]{r0, r1};
        }

        private SampleType(String r1, int r2) {
            super(r1, r2);
        }

        public static SampleType valueOf(String r1) {
            return (SampleType) Enum.valueOf(SampleType.class, r1);
        }

        public static SampleType[] values() {
            return (SampleType[]) $VALUES.clone();
        }
    }

    public QueuedMuxer(MediaMuxer r1, Listener r2) {
        this.mMuxer = r1;
        this.mListener = r2;
        this.mSampleInfoList = new ArrayList();
        this.mEnabledAudio = true;
    }

    private int getTrackIndexForSampleType(SampleType r2) {
        int r3 = AnonymousClass1.$SwitchMap$com$ycloud$mediacodec$engine$QueuedMuxer$SampleType[r2.ordinal()];
        if (r3 == 1) goto L11;
        if (r3 != 2) goto L9;
        return this.mAudioTrackIndex;
    L9:
        throw new AssertionError();
    L11:
        return this.mVideoTrackIndex;
    }

    private void onSetOutputFormat() {
        if (this.mEnabledAudio == false) goto L11;
        MediaFormat r0 = this.mVideoFormat;
        if (r0 != null) goto L7;
        return;
    L7:
        if (this.mAudioFormat == null) goto L25;
        this.mVideoTrackIndex = this.mMuxer.addTrack(r0);
        this.mAudioTrackIndex = this.mMuxer.addTrack(this.mAudioFormat);
    L15:
        this.mListener.onDetermineOutputFormat();
        this.mMuxer.start();
        this.mStarted = true;
        int r1 = 0;
        if (this.mByteBuffer != null) goto L18;
        this.mByteBuffer = ByteBuffer.allocate(0);
    L18:
        this.mByteBuffer.flip();
        MediaCodec.BufferInfo r2 = new MediaCodec.BufferInfo();
        Iterator<SampleInfo> r3 = this.mSampleInfoList.iterator();
    L20:
        if (r3.hasNext() == false) goto L22;
        SampleInfo r4 = r3.next();
        SampleInfo.access$000(r4, r2, r1);
        this.mMuxer.writeSampleData(getTrackIndexForSampleType(SampleInfo.access$100(r4)), this.mByteBuffer, r2);
        r1 = r1 + SampleInfo.access$200(r4);
        goto L20
    L22:
        this.mSampleInfoList.clear();
        this.mByteBuffer = null;
        return;
    L25:
        return;
    L11:
        MediaFormat r5 = this.mVideoFormat;
        if (r5 != null) goto L14;
        return;
    L14:
        this.mVideoTrackIndex = this.mMuxer.addTrack(r5);
        goto L15
    }

    public void setEnabledAudio(boolean r1) {
        this.mEnabledAudio = r1;
    }

    public void setOutputFormat(SampleType r2, MediaFormat r3) {
        int r4 = AnonymousClass1.$SwitchMap$com$ycloud$mediacodec$engine$QueuedMuxer$SampleType[r2.ordinal()];
        if (r4 != 1) goto L5;
        this.mVideoFormat = r3;
    L10:
        onSetOutputFormat();
        return;
    L5:
        if (r4 != 2) goto L8;
        this.mAudioFormat = r3;
        goto L10
    L8:
        throw new AssertionError();
    }

    public void writeSampleData(SampleType r4, ByteBuffer r5, MediaCodec.BufferInfo r6) {
        if (this.mStarted == false) goto L6;
        this.mMuxer.writeSampleData(getTrackIndexForSampleType(r4), r5, r6);
        return;
    L6:
        r5.limit(r6.offset + r6.size);
        r5.position(r6.offset);
        if (this.mByteBuffer != null) goto L9;
        this.mByteBuffer = ByteBuffer.allocateDirect(65536).order(ByteOrder.nativeOrder());
    L9:
        this.mByteBuffer.put(r5);
        this.mSampleInfoList.add(new SampleInfo(r4, r6.size, r6, null));
    }
}
