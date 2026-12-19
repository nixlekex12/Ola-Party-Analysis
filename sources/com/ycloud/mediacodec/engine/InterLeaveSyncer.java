package com.ycloud.mediacodec.engine;

import com.ycloud.api.common.SampleType;
import com.ycloud.toolbox.log.c;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class InterLeaveSyncer {
    private static long sBlockInterleaveDeltaMs = 3000;
    private AtomicBoolean mAudioEndOfStream;
    private AtomicBoolean mEnable;
    private AtomicLong mInputInterleaveDelta;
    private AtomicLong mInputLastAudioDts;
    private AtomicLong mInputLastVideoDts;
    private AtomicLong mOutputInterleaveDelta;
    private AtomicLong mOutputLastAudioDts;
    private AtomicLong mOutputLastVideoDts;
    private AtomicBoolean mVideoEndOfStream;

    public static class InterleaveStreamChecker {
        private long mFastPathDtsBegin;
        private long mFastPathDuation;
        private long mLastPassedDts;
        private SampleType mSampleType;
        private boolean mStoped;
        public InterLeaveSyncer mSyncer;

        public InterleaveStreamChecker(InterLeaveSyncer r1, SampleType r2) {
            this.mSyncer = r1;
            this.mSampleType = r2;
        }

        public void check() {
            if (InterLeaveSyncer.access$000(this.mSyncer).get() == true) goto L5;
            return;
        L5:
            long r0 = this.mFastPathDtsBegin;
            if (r0 != 0) goto L8;
        L12:
            long r1 = this.mSyncer.getOutputDelta(this.mSampleType);
            if (r1 >= InterLeaveSyncer.access$100()) goto L19;
            if (r1 < 0) goto L19;
            this.mFastPathDuation = InterLeaveSyncer.access$100() - r1;
            this.mFastPathDtsBegin = this.mLastPassedDts;
            c.j(this, "[mux] InterleaveStreamCheck passed, delta=" + r1 + " sampleType=" + this.mSampleType);
            return;
        L19:
            if (r1 < InterLeaveSyncer.access$100()) goto L37;
            int r2 = 0;
        L39:
            Thread.sleep(20);     // Catch: InterruptedException -> L24
            c.j(this, "[mux] InterleaveStreamCheck sleep sampleType=" + this.mSampleType);     // Catch: InterruptedException -> L24
        L27:
            if (this.mSyncer.getOutputDelta(this.mSampleType) < (InterLeaveSyncer.access$100() / 3)) goto L36;
            int r4 = r2 + 1;
            if (r2 >= 10) goto L36;
            if (InterLeaveSyncer.access$000(this.mSyncer).get() == false) goto L36;
            if (this.mStoped == true) goto L36;
            r2 = r4;
        L36:
            this.mFastPathDuation = 0;
            this.mFastPathDtsBegin = 0;
            return;
        L24:
            e = move-exception;
            e.printStackTrace();
            goto L27
        L37:
            c.j(this, "[mux] InterleaveStreamCheck slow sampleType=" + this.mSampleType);
            this.mFastPathDuation = InterLeaveSyncer.access$100();
            this.mFastPathDtsBegin = this.mLastPassedDts;
            return;
        L8:
            if (this.mFastPathDuation == 0) goto L12;
            if (Math.abs(this.mLastPassedDts - r0) >= this.mFastPathDuation) goto L12;
        }

        public void setLastDts(long r1) {
            this.mLastPassedDts = r1;
        }

        public void stop() {
            this.mStoped = true;
        }
    }

    static {
    }

    public InterLeaveSyncer() {
        this.mEnable = new AtomicBoolean(false);
        this.mOutputLastAudioDts = new AtomicLong(0);
        this.mOutputLastVideoDts = new AtomicLong(0);
        this.mOutputInterleaveDelta = new AtomicLong(0);
        this.mInputLastAudioDts = new AtomicLong(0);
        this.mInputLastVideoDts = new AtomicLong(0);
        this.mInputInterleaveDelta = new AtomicLong(0);
        this.mAudioEndOfStream = new AtomicBoolean(false);
        this.mVideoEndOfStream = new AtomicBoolean(false);
    }

    static /* synthetic */ AtomicBoolean access$000(InterLeaveSyncer r0) {
        return r0.mEnable;
    }

    static /* synthetic */ long access$100() {
        return sBlockInterleaveDeltaMs;
    }

    public InterleaveStreamChecker createStreamChecker(SampleType r2) {
        return new InterleaveStreamChecker(this, r2);
    }

    public void enableSync(boolean r3) {
        this.mEnable.set(r3);
        c.j(this, "[mux] enableSync, enable=" + r3);
    }

    public long getInputDelta(SampleType r5) {
        if (r5 != SampleType.AUDIO) goto L10;
        if (this.mVideoEndOfStream.get() == false) goto L8;
        return -100000;
    L8:
        return 0 - this.mInputInterleaveDelta.get();
    L10:
        if (this.mAudioEndOfStream.get() == false) goto L13;
        return -100000;
    L13:
        return this.mInputInterleaveDelta.get();
    }

    public long getOutputDelta(SampleType r5) {
        if (r5 != SampleType.AUDIO) goto L10;
        if (this.mVideoEndOfStream.get() == false) goto L8;
        return -100000;
    L8:
        return 0 - this.mOutputInterleaveDelta.get();
    L10:
        if (this.mAudioEndOfStream.get() == false) goto L13;
        return -100000;
    L13:
        return this.mOutputInterleaveDelta.get();
    }

    public void setEndOfStream(SampleType r3) {
        if (r3 != SampleType.AUDIO) goto L7;
        AtomicBoolean r4 = this.mAudioEndOfStream;
    L5:
        r4.set(true);
        return;
    L7:
        if (r3 != SampleType.VIDEO) goto L10;
        r4 = this.mVideoEndOfStream;
        goto L5
    }

    public void setInputLastDts(SampleType r3, long r4) {
        if (r3 != SampleType.AUDIO) goto L7;
        AtomicLong r5 = this.mInputLastAudioDts;
    L5:
        r5.set(r4);
    L9:
        this.mInputInterleaveDelta.set(this.mInputLastVideoDts.get() - this.mInputLastAudioDts.get());
        return;
    L7:
        if (r3 != SampleType.VIDEO) goto L9;
        r5 = this.mInputLastVideoDts;
        goto L5
    }

    public void setOutputLastDts(SampleType r3, long r4) {
        if (r3 != SampleType.AUDIO) goto L7;
        AtomicLong r5 = this.mOutputLastAudioDts;
    L5:
        r5.set(r4);
    L9:
        this.mOutputInterleaveDelta.set(this.mOutputLastVideoDts.get() - this.mOutputLastAudioDts.get());
        return;
    L7:
        if (r3 != SampleType.VIDEO) goto L9;
        r5 = this.mOutputLastVideoDts;
        goto L5
    }
}
