package com.ycloud.mediafilters;

import android.media.MediaFormat;
import com.ycloud.api.common.SampleType;
import com.ycloud.api.config.i;
import com.ycloud.api.process.b;
import com.ycloud.mediacodec.VideoDecodeType;
import com.ycloud.mediaprocess.f;
import com.ycloud.toolbox.log.c;
import com.ycloud.toolbox.video.a;
import com.ycloud.ymrmodel.YYMediaSample;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class VideoDecoderGroupFilter extends AbstractYYMediaFilter implements MediaBufferQueue.OutputCallback<YYMediaSample> {
    f mExportSession;
    MediaBufferQueue mInputMediaBufferQueue;
    AtomicReference<b> mMediaListener;
    OutputFilter mOutputFilter;
    AbstractMediaDecoderFilter mVideoDecoder;
    MediaFilterContext mVideoFilterContext;
    MediaFormat mVideoFormat;
    Yuv2RgbAsyncFilter mYuv2RgbBufferFilter;

    public static class OutputFilter extends YYMediaFilter {
        private long mLastDecodeOuputPts;
        private int mLastOutputSampleId;
        private AtomicInteger mOutputIds;

        public OutputFilter() {
            this.mLastDecodeOuputPts = -1;
            this.mLastOutputSampleId = -1;
            this.mOutputIds = new AtomicInteger(0);
        }

        @Override // com.ycloud.mediafilters.YYMediaFilter, com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
        public boolean processMediaSample(YYMediaSample r5, Object r6) {
            int r0 = this.mOutputIds.getAndAdd(1);
            if (r0 >= this.mLastOutputSampleId) goto L6;
            c.j(this, "[discard] video pts: " + r5.mYYPtsMillions + " mLastOutputSampleId:" + this.mLastOutputSampleId);
            return true;
        L6:
            this.mLastOutputSampleId = r0;
            r5.mSampleId = r0;
            if (r5.mEndOfStream == false) goto L9;
            c.j(this, "[decode] frameCnt=" + this.mLastOutputSampleId + " pts: " + this.mLastDecodeOuputPts);
        L11:
            return super.processMediaSample(r5, r6);
        L9:
            this.mLastDecodeOuputPts = r5.mYYPtsMillions;
            goto L11
        }

        public void reset() {
            this.mOutputIds.set(0);
        }
    }

    public VideoDecoderGroupFilter(MediaFilterContext r3, f r4) {
        this.mOutputFilter = new OutputFilter();
        this.mYuv2RgbBufferFilter = null;
        this.mInputMediaBufferQueue = null;
        this.mExportSession = null;
        this.mMediaListener = new AtomicReference(null);
        this.mVideoFilterContext = r3;
        this.mExportSession = r4;
    }

    private void doStopDecode() {
        AbstractMediaDecoderFilter r0 = this.mVideoDecoder;
        if (r0 == null) goto L12;
        r0.releaseDecoder();
        if ((this.mVideoDecoder instanceof FfmpegDecoderFilter) == false) goto L8;
        this.mYuv2RgbBufferFilter.quit();
        this.mYuv2RgbBufferFilter.removeAllDownStream();
        this.mYuv2RgbBufferFilter = null;
    L8:
        if ((this.mVideoDecoder instanceof FfmpegMediaCodecDecoderFilter) == false) goto L10;
        this.mYuv2RgbBufferFilter.quit();
        this.mYuv2RgbBufferFilter.removeAllDownStream();
        this.mYuv2RgbBufferFilter = null;
    L10:
        this.mVideoDecoder.removeAllDownStream();
        removeDownStream(this.mVideoDecoder);
        this.mVideoDecoder = null;
        this.mVideoFormat = null;
        return;
    }

    private void initDecoder(MediaFormat r3, VideoDecodeType r4) {
        this.mVideoFormat = r3;
        int r0 = a.a(r3);
        if (r4 != VideoDecodeType.HARD_DECODE) goto L8;
        if (7 == r0) goto L8;
        initHardDecoder(r3);
        return;
    L8:
        if (i.d().f() == false) goto L10;
        initFfmpegCodecDecoder(r3);
        return;
    L10:
        initSwDecoder(r3);
    }

    private void initFfmpegCodecDecoder(MediaFormat r3) {
        FfmpegMediaCodecDecoderFilter r0 = new FfmpegMediaCodecDecoderFilter(this.mVideoFilterContext);
        this.mVideoDecoder = r0;
        r0.setInputBufferQueue(this.mInputMediaBufferQueue);
        ((FfmpegMediaCodecDecoderFilter) this.mVideoDecoder).setVideoDecoderGroup(this);
        Yuv2RgbAsyncFilter r1 = new Yuv2RgbAsyncFilter(this.mVideoFilterContext, r3);
        this.mYuv2RgbBufferFilter = r1;
        ((FfmpegMediaCodecDecoderFilter) this.mVideoDecoder).setOutputBufferQueue(r1.getInputSampleQueue());
        ((FfmpegMediaCodecDecoderFilter) this.mVideoDecoder).setOutputFilter(this.mYuv2RgbBufferFilter);
        this.mYuv2RgbBufferFilter.addDownStream(this.mOutputFilter);
        c.j(this, "initSwDecoder");
        this.mVideoDecoder.initDecoder(this.mVideoFormat);
    }

    private void initHardDecoder(MediaFormat r3) {
        H264HwDecoderFilter r4 = new H264HwDecoderFilter(this.mVideoFilterContext, true);
        this.mVideoDecoder = r4;
        r4.setInputBufferQueue(this.mInputMediaBufferQueue);
        ((H264HwDecoderFilter) this.mVideoDecoder).setVideoDecoderGroup(this);
        c.j(this, "initHardDecoder");
        this.mVideoDecoder.initDecoder(this.mVideoFormat);
        this.mVideoDecoder.addDownStream(this.mOutputFilter);
    }

    private void initSwDecoder(MediaFormat r3) {
        FfmpegDecoderFilter r0 = new FfmpegDecoderFilter(this.mVideoFilterContext);
        this.mVideoDecoder = r0;
        r0.setInputBufferQueue(this.mInputMediaBufferQueue);
        ((FfmpegDecoderFilter) this.mVideoDecoder).setVideoDecoderGroup(this);
        Yuv2RgbAsyncFilter r1 = new Yuv2RgbAsyncFilter(this.mVideoFilterContext, r3);
        this.mYuv2RgbBufferFilter = r1;
        ((FfmpegDecoderFilter) this.mVideoDecoder).setOutputBufferQueue(r1.getInputSampleQueue());
        ((FfmpegDecoderFilter) this.mVideoDecoder).setOutputFilter(this.mYuv2RgbBufferFilter);
        this.mYuv2RgbBufferFilter.addDownStream(this.mOutputFilter);
        c.j(this, "initSwDecoder");
        this.mVideoDecoder.initDecoder(this.mVideoFormat);
    }

    public AbstractYYMediaFilter getOutputFilter() {
        return this.mOutputFilter;
    }

    public void onDecodeError(VideoDecodeType r3, int r4, String r5) {
        c.e(this, "[decoder] onDecodeError: " + r3);
        if (r3 != VideoDecodeType.HARD_DECODE) goto L7;
        i.d().i(true);
        f r6 = this.mExportSession;
        if (r6 == null) goto L11;
        r6.m();
        this.mExportSession.h();
        return;
    L11:
        return;
    L7:
        AtomicReference<b> r7 = this.mMediaListener;
        if (r7 == null) goto L13;
        r7.get().onError(r4, r5);
        return;
    }

    /* JADX INFO: renamed from: outputMediaSample, reason: avoid collision after fix types in other method */
    public void outputMediaSample2(YYMediaSample r3) {
        Thread.currentThread().getId();
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.mSampleType != SampleType.VIDEO) goto L35;
        boolean r0 = false;
        AbstractMediaDecoderFilter r1 = this.mVideoDecoder;
        if (r1 == null) goto L15;
        if ((r1 instanceof H264HwDecoderFilter) == false) goto L15;
        if (i.d().b() == false) goto L15;
        r0 = true;
    L15:
        if (r3.mSampleId == 0) goto L17;
        if (r0 == true) goto L17;
    L19:
        if (this.mVideoFormat != null) goto L26;
        MediaFormat r2 = r3.mMediaFormat;
        if (r2 == null) goto L26;
        initDecoder(r2, this.mVideoFilterContext.getVideoDecodeType());
        if (r3.mBufferSize != 0) goto L26;
        this.mInputMediaBufferQueue.remove();
        return;
    L26:
        this.mVideoFilterContext.getFilterFlowController().onVideoDecodeInput();
        if (this.mVideoFormat == null) goto L33;
        AbstractMediaDecoderFilter r4 = this.mVideoDecoder;
        if (r4 == null) goto L34;
        r4.decodeFrame();
        return;
    L34:
        return;
    L33:
        return;
    L17:
        doStopDecode();
        this.mOutputFilter.reset();
        goto L19
    }

    @Override // com.ycloud.mediafilters.MediaBufferQueue.OutputCallback
    public /* bridge */ /* synthetic */ void outputMediaSample(YYMediaSample r1) {
        outputMediaSample2(r1);
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r1, Object r2) {
        return false;
    }

    public void setInputBufferQueue(MediaBufferQueue r3) {
        this.mInputMediaBufferQueue = r3;
        AbstractMediaDecoderFilter r0 = this.mVideoDecoder;
        if (r0 != null) goto L5;
    L7:
        if (r0 != null) goto L9;
    L11:
        if (r0 != null) goto L13;
    L15:
        if (r3 == null) goto L18;
        r3.setOutputCallback(this);
        return;
    L18:
        return;
    L13:
        if ((r0 instanceof FfmpegMediaCodecDecoderFilter) == false) goto L15;
        ((FfmpegMediaCodecDecoderFilter) r0).setInputBufferQueue(r3);
        goto L15
    L9:
        if ((r0 instanceof FfmpegDecoderFilter) == false) goto L11;
        ((FfmpegDecoderFilter) r0).setInputBufferQueue(r3);
        goto L15
    L5:
        if ((r0 instanceof H264HwDecoderFilter) == false) goto L7;
        ((H264HwDecoderFilter) r0).setInputBufferQueue(r3);
        goto L15
    }

    public void setMediaListener(b r2) {
        this.mMediaListener = new AtomicReference(r2);
    }

    public void stopDecode() {
        c.j(this, "stopDecode==");
        doStopDecode();
        this.mExportSession = null;
    }
}
