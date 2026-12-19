package com.tencent.tcr.sdk.api;

import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class TcrSessionConfig {
    public final boolean enableCustomAudioCapture;
    public final boolean enableLowLegacyRendering;
    public final long idleThreshold;
    public final int inputSampleRate;
    public final int lowFpsThresholdCount;
    public final int lowFpsThresholdDuration;
    public final TcrSession.Observer observer;
    public final ArrayList<VideoCodecType> preferredCodecList;
    public final boolean useStereoInput;
    public final VideoFrameBufferCallback videoFrameBufferCallback;

    /* JADX INFO: renamed from: com.tencent.tcr.sdk.api.TcrSessionConfig$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder {
        private boolean enableCustomAudioCapture;
        private boolean enableLowLegacyRendering;
        private long idleThreshold;
        private int inputSampleRate;
        private int lowFpsThresholdCount;
        private int lowFpsThresholdDuration;
        private TcrSession.Observer observer;
        private ArrayList<VideoCodecType> preferredCodecList;
        private boolean useStereoInput;
        private VideoFrameBufferCallback videoFrameBufferCallback;

        public Builder() {
            this.idleThreshold = 300000;
            this.lowFpsThresholdCount = -1;
            this.lowFpsThresholdDuration = -1;
        }

        public static /* synthetic */ long access$000(Builder r2) {
            return r2.idleThreshold;
        }

        public static /* synthetic */ int access$100(Builder r0) {
            return r0.lowFpsThresholdCount;
        }

        public static /* synthetic */ int access$200(Builder r0) {
            return r0.lowFpsThresholdDuration;
        }

        public static /* synthetic */ VideoFrameBufferCallback access$300(Builder r0) {
            return r0.videoFrameBufferCallback;
        }

        public static /* synthetic */ boolean access$400(Builder r0) {
            return r0.enableLowLegacyRendering;
        }

        public static /* synthetic */ ArrayList access$500(Builder r0) {
            return r0.preferredCodecList;
        }

        public static /* synthetic */ TcrSession.Observer access$600(Builder r0) {
            return r0.observer;
        }

        public static /* synthetic */ boolean access$700(Builder r0) {
            return r0.enableCustomAudioCapture;
        }

        public static /* synthetic */ int access$800(Builder r0) {
            return r0.inputSampleRate;
        }

        public static /* synthetic */ boolean access$900(Builder r0) {
            return r0.useStereoInput;
        }

        public TcrSessionConfig build() {
            return new TcrSessionConfig(this, null);
        }

        public Builder enableCustomAudioCapture(boolean r1, int r2, boolean r3) {
            this.enableCustomAudioCapture = r1;
            this.inputSampleRate = r2;
            this.useStereoInput = r3;
            return this;
        }

        public Builder enableLowLegacyRendering(boolean r1) {
            this.enableLowLegacyRendering = r1;
            return this;
        }

        public Builder idleThreshold(long r1) {
            this.idleThreshold = r1;
            return this;
        }

        public Builder lowFpsThreshold(int r1, int r2) {
            this.lowFpsThresholdCount = r1;
            this.lowFpsThresholdDuration = r2;
            return this;
        }

        public Builder observer(TcrSession.Observer r1) {
            this.observer = r1;
            return this;
        }

        @Deprecated
        public Builder preferredCodec(VideoCodecType r2) {
            ArrayList<VideoCodecType> r0 = new ArrayList();
            this.preferredCodecList = r0;
            r0.add(r2);
            return this;
        }

        public Builder preferredCodecList(ArrayList<VideoCodecType> r1) {
            this.preferredCodecList = r1;
            return this;
        }

        public Builder videoFrameCallback(VideoFrameBufferCallback r1) {
            this.videoFrameBufferCallback = r1;
            return this;
        }
    }

    public static final enum VideoCodecType extends Enum<VideoCodecType> {
        private static final /* synthetic */ VideoCodecType[] $VALUES = null;
        public static final VideoCodecType H264 = null;
        public static final VideoCodecType H265 = null;
        public static final VideoCodecType VP8 = null;
        public static final VideoCodecType VP9 = null;

        static {
            VideoCodecType r0 = new VideoCodecType("H265", 0);
            H265 = r0;
            VideoCodecType r1 = new VideoCodecType("H264", 1);
            H264 = r1;
            VideoCodecType r3 = new VideoCodecType("VP8", 2);
            VP8 = r3;
            VideoCodecType r5 = new VideoCodecType("VP9", 3);
            VP9 = r5;
            $VALUES = new VideoCodecType[]{r0, r1, r3, r5};
        }

        private VideoCodecType(String r1, int r2) {
            super(r1, r2);
        }

        public static VideoCodecType valueOf(String r1) {
            return (VideoCodecType) Enum.valueOf(VideoCodecType.class, r1);
        }

        public static VideoCodecType[] values() {
            return (VideoCodecType[]) $VALUES.clone();
        }
    }

    private TcrSessionConfig(Builder r3) {
        this.idleThreshold = Builder.access$000(r3);
        this.lowFpsThresholdCount = Builder.access$100(r3);
        this.lowFpsThresholdDuration = Builder.access$200(r3);
        this.videoFrameBufferCallback = Builder.access$300(r3);
        this.enableLowLegacyRendering = Builder.access$400(r3);
        this.preferredCodecList = Builder.access$500(r3);
        this.observer = Builder.access$600(r3);
        this.enableCustomAudioCapture = Builder.access$700(r3);
        this.inputSampleRate = Builder.access$800(r3);
        this.useStereoInput = Builder.access$900(r3);
    }

    public /* synthetic */ TcrSessionConfig(Builder r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static Builder builder() {
        return new Builder();
    }

    @NonNull
    public String toString() {
        return "TcrSessionConfig{idleThreshold=" + this.idleThreshold + ", lowFpsThresholdCount=" + this.lowFpsThresholdCount + ", lowFpsThresholdDuration=" + this.lowFpsThresholdDuration + ", mVideoFrameBufferCallback=" + this.videoFrameBufferCallback + ", enableLowLegacyRendering=" + this.enableLowLegacyRendering + ", preferredCodecList=" + this.preferredCodecList + '}';
    }
}
