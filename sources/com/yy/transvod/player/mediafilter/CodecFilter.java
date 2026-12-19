package com.yy.transvod.player.mediafilter;

import android.media.MediaFormat;
import android.os.Message;
import com.facebook.ads.AdError;
import com.yy.transvod.player.common.IYYThread;
import com.yy.transvod.player.common.MediaAllocator;
import com.yy.transvod.player.core.IVodMessageHandler;
import com.yy.transvod.player.core.QualityMonitor;
import com.yy.transvod.player.core.TransVodStatistic;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.MediaConst;
import com.yy.transvod.player.mediacodec.MediaInfo;
import com.yy.transvod.player.mediacodec.MediaSample;
import com.yy.transvod.player.opengles.DummyRenderPayload;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
abstract class CodecFilter extends ThreadFilter {
    private ByteBuffer mExtraDataBuffer;
    protected MediaFormat mFormat;
    protected long mInputFrameCount;
    protected AtomicBoolean mIsStop;
    protected MediaInfo mMediaInfo;
    private final TreeMap<Long, MediaSample> mMediaSampleMap;
    protected long mOutputFrameCount;
    protected WeakReference<QualityMonitor> mQualityMonitor;
    protected long mVideoFpsStaticsTimeStart;
    private final String tag;

    CodecFilter() {
        this.tag = CodecFilter.class.getSimpleName();
        this.mFormat = null;
        this.mMediaInfo = MediaInfo.alloc();
        this.mInputFrameCount = 0;
        this.mOutputFrameCount = 0;
        this.mVideoFpsStaticsTimeStart = 0;
        this.mIsStop = new AtomicBoolean(false);
        this.mQualityMonitor = new WeakReference(null);
        this.mMediaSampleMap = new TreeMap();
    }

    private MediaSample getOutputMediaSample(long r4, boolean r6) {
        TreeMap<Long, MediaSample> r0 = this.mMediaSampleMap;
        monitor-enter(r0);
        if (r6 == false) goto L7;
        MediaSample r1 = this.mMediaSampleMap.get(Long.valueOf(r4));     // Catch: Throwable -> L23
    L6:
        MediaSample r2 = r1;     // Catch: Throwable -> L23
        if (r2 != null) goto L10;
    L20:
        freeSample(r2);     // Catch: Throwable -> L23
        monitor-exit(r0);     // Catch: Throwable -> L23
        return null;
    L10:
        if (MediaInfo.isValid(this.mMediaInfo) == false) goto L20;
        if (r6 == false) goto L14;
    L18:
        monitor-exit(r0);     // Catch: Throwable -> L23
        return r2;
    L14:
        if (r2.isAudio == true) goto L18;
        if (r2.keyFrame == false) goto L18;
        checkMediaSampleMap(r4);     // Catch: Throwable -> L23
        goto L18
    L7:
        r1 = this.mMediaSampleMap.remove(Long.valueOf(r4));     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;
    }

    protected void addToMediaSampleTreeMap(long r3, MediaSample r5) {
        TreeMap<Long, MediaSample> r0 = this.mMediaSampleMap;
        monitor-enter(r0);
        this.mMediaSampleMap.put(Long.valueOf(r3), r5);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    protected void checkMediaSampleMap(long r6) {
        Iterator<Map.Entry<Long, MediaSample>> r0 = this.mMediaSampleMap.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        Map.Entry<Long, MediaSample> r1 = r0.next();
        if (r1.getKey().longValue() >= r6) goto L4;
        MediaSample r2 = r1.getValue();
        if (r2 == null) goto L10;
        TLog.warn(this, "checkMediaSampleMap : freeSample.pts = " + r2.pts + " keyFramePts = " + r6);
        statisticDrop(r2, 6, "exception occurs");
        freeSample(r2);
    L10:
        r0.remove();
        goto L4
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void config(String r4, Object r5, int r6, boolean r7) {
        this.mInputFrameCount = 0;
        this.mOutputFrameCount = 0;
        if (r4.compareTo("setFormat") == 0) goto L5;
    L7:
        super.config(r4, r5, r6, r7);
        return;
    L5:
        if ((r5 instanceof MediaFormat) == false) goto L7;
        Message r0 = new Message();
        r0.what = AdError.INTERNAL_ERROR_CODE;
        r0.obj = r5;
        r0.arg1 = r6;
        this.mThread.removeMessages(AdError.INTERNAL_ERROR_CODE);
        this.mThread.sendMessage(r0);
        TLog.info(this, "CodecFilter sendEmptyMessage(CODEC_FILTER_CREATE_DECODER)");
        goto L7
    }

    public abstract void handleCreateDecoder(MediaFormat r1, int r2);

    protected void handleDecoderError() {
        TLog.info(this, "CodecFilter handleDecoderError");
        WeakReference<IVodMessageHandler> r0 = this.mMessageHander;
        if (r0 == null) goto L8;
        IVodMessageHandler r1 = r0.get();
        if (r1 == null) goto L9;
        TLog.info(this, "CodecFilter do handleDecoderError");
        r1.handleMessage(Message.obtain(null, 5100, 0, 0, this.mMediaSource));
        return;
    L9:
        return;
    }

    public abstract void handleEndOfStream();

    public abstract void handleFlushDecoder();

    protected void handleHWDecoderSwitch(String r5) {
        TLog.info(this, "CodecFilter handleHWDecoderSwitch : " + r5);
        WeakReference<IVodMessageHandler> r6 = this.mMessageHander;
        if (r6 == null) goto L8;
        IVodMessageHandler r7 = r6.get();
        if (r7 == null) goto L9;
        TLog.info(this, "CodecFilter do handleHWDecoderSwitch");
        r7.handleMessage(Message.obtain(null, 5103, 0, 0, this.mMediaSource));
        return;
    L9:
        return;
    }

    @Override // com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.common.IYYThread.Callback
    public void handleMessage(Message r3) {
        int r0 = r3.what;
        if (r0 == 2602) goto L9;
        switch(r0) {
            case 2001: goto L8;
            case 2002: goto L7;
            case 2003: goto L6;
            default: goto L5;
        };
    L5:
        super.handleMessage(r3);
        return;
    L6:
        handleFlushDecoder();
        return;
    L7:
        handleEndOfStream();
        return;
    L8:
        handleCreateDecoder((MediaFormat) r3.obj, r3.arg1);
        return;
    L9:
        TLog.info(this, "MEDIA_PIPELINE_SYNC done");
        ((DummyRenderPayload) r3.obj).markAsProcessed();
    }

    protected void handleNotifyHWBufferDecoderMode() {
        TLog.info(this, "CodecFilter handleSwitchToHWBufferDecoderMode");
        WeakReference<IVodMessageHandler> r0 = this.mMessageHander;
        if (r0 == null) goto L8;
        IVodMessageHandler r1 = r0.get();
        if (r1 == null) goto L9;
        TLog.info(this, "CodecFilter do handleSwitchToHWBufferDecoderMode");
        r1.handleMessage(Message.obtain(null, 5104, 0, 0, this.mMediaSource));
        return;
    L9:
        return;
    }

    public abstract int internalProcessInput(MediaSample r1);

    protected boolean isExtraDataChange(MediaSample r3) {
        ByteBuffer r4 = ByteBuffer.wrap(r3.avFrame.spsPps);
        if (this.mExtraDataBuffer != null) goto L6;
        this.mExtraDataBuffer = r4;
    L6:
        if (r4.equals(this.mExtraDataBuffer) == true) goto L9;
        TLog.info(this, "isExtraDataChange true size = " + r4.remaining());
        this.mExtraDataBuffer = r4;
        return true;
    L9:
        return false;
    }

    @Override // com.yy.transvod.player.mediafilter.ThreadFilter
    protected void onInputAvailable() {
        MediaSample r0 = this.mInputQueue.peek();
        if (r0 != null) goto L6;
        this.mThread.removeMessages(2102);
        return;
    L6:
        IMediaFilter r2 = this.mDownStream;
        if (r2 == null) goto L9;
        r2.setFilterEnable(r0.isSeekVideoFrameLoad);
    L9:
        TransVodStatistic.plant(r0, 5);
        int r1 = internalProcessInput(r0);
        if (r1 != (-2)) goto L16;
        MediaController r3 = this.mController;
        if (r3 == null) goto L19;
        r3.handlerror(r1);
        return;
    L19:
        return;
    L16:
        if (this.mInputQueue.isEmpty() == true) goto L20;
        this.mThread.sendEmptyMessage(2102);
        return;
    }

    protected MediaSample peekOutputMediaSample(long r2) {
        return getOutputMediaSample(r2, true);
    }

    protected MediaSample pollOutputMediaSample(long r2) {
        return getOutputMediaSample(r2, false);
    }

    public void postSyncMessage() {
        this.mThread.removeMessages(2602);
        DummyRenderPayload r0 = new DummyRenderPayload();
        if (this.mThread.sendMessage(Message.obtain(null, 2602, r0)) == false) goto L13;
        TLog.info(this, "waitStop ： MEDIA_PIPELINE_SYNC start");
        r0.blockUntilDelivered(2);     // Catch: InterruptedException -> L7
    L9:
        TLog.info(this, "waitStop ： MEDIA_PIPELINE_SYNC end");
        return;
    L7:
        e = move-exception;
        e.printStackTrace();
        TLog.error(this, "waitStop ： MEDIA_PIPELINE_STOP wait fo error : " + e.toString());
        goto L9
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public final void processMediaSample(MediaSample r5) {
        if (this.mIsStop.get() == false) goto L6;
        TLog.error(this, "CodecFilter codec is stop");
        return;
    L6:
        this.mInputFrameCount++;
        this.mInputQueue.add(r5);
        MediaController r6 = this.mController;
        if (r6 != null) goto L9;
        return;
    L9:
        if (this.mFilterEnable == true) goto L11;
        return;
    L11:
        if (r6.getStatus() != 4) goto L16;
        this.mThread.sendEmptyMessage(2102);
        return;
    }

    @Override // com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void release() {
        StringBuilder r0 = new StringBuilder();
        r0.append("CodecFilter.release enter. type:");
        String[] r1 = MediaConst.FRAME_TYPE_TEXT;
        r0.append(r1[this.mMediaInfo.type]);
        TLog.info(this, r0.toString());
        super.release();
        this.mFormat = null;
        releaseMediaSamples();
        TLog.info(this, String.format("inputCount:%d, outputCount:%d", new Object[]{Long.valueOf(this.mInputFrameCount), Long.valueOf(this.mOutputFrameCount)}));
        TLog.info(this, "CodecFilter.release leave. type:" + r1[this.mMediaInfo.type]);
    }

    protected void releaseInputQueue() {
        if (this.mInputQueue.isEmpty() == true) goto L11;
        int r1 = 0;
    L5:
        MediaSample r2 = this.mInputQueue.poll();
        if (r2 == null) goto L8;
        r1 = r1 + 1;
        MediaAllocator.getInstance().free(r2);
        goto L5
    L8:
        TLog.info(this, String.format("there are still %d entries in queue that not decoded.", new Object[]{Integer.valueOf(r1)}));
        return;
    }

    protected void releaseMediaSampleMap() {
        TreeMap<Long, MediaSample> r0 = this.mMediaSampleMap;
        monitor-enter(r0);
        Iterator<Map.Entry<Long, MediaSample>> r1 = this.mMediaSampleMap.entrySet().iterator();     // Catch: Throwable -> L13
    L6:
        if (r1.hasNext() == false) goto L11;
        MediaSample r2 = r1.next().getValue();     // Catch: Throwable -> L13
        if (r2 == null) goto L10;
        TLog.warn(this, "releaseMediaSampleMap : freeSample.pts = " + r2.pts);     // Catch: Throwable -> L13
        freeSample(r2);     // Catch: Throwable -> L13
    L10:
        r1.remove();     // Catch: Throwable -> L13
        goto L6
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    protected void releaseMediaSamples() {
        if (this.mInputQueue.isEmpty() == true) goto L10;
        int r0 = 0;
    L5:
        MediaSample r4 = this.mInputQueue.poll();
        if (r4 == null) goto L8;
        r0 = r0 + 1;
        statisticDrop(r4, 5, "player is stopped");
        MediaAllocator.getInstance().free(r4);
        goto L5
    L8:
        TLog.info(this, String.format("CodecFilter there are still %d entries in queue that not decoded.", new Object[]{Integer.valueOf(r0)}));
    L10:
        if (this.mOutputQueue.isEmpty() == true) goto L19;
        int r1 = 0;
    L12:
        MediaSample r5 = this.mOutputQueue.poll();
        if (r5 == null) goto L15;
        r1 = r1 + 1;
        statisticDrop(r5, 6, "player is stopped");
        MediaAllocator.getInstance().free(r5);
        goto L12
    L15:
        TLog.info(this, String.format("CodecFilter there are still %d entries in queue that not presented.", new Object[]{Integer.valueOf(r1)}));
        return;
    }

    protected void releaseOutputQueue() {
        if (this.mOutputQueue.isEmpty() == true) goto L11;
        int r1 = 0;
    L5:
        MediaSample r2 = this.mOutputQueue.poll();
        if (r2 == null) goto L8;
        r1 = r1 + 1;
        MediaAllocator.getInstance().free(r2);
        goto L5
    L8:
        TLog.info(this, String.format("there are still %d entries in queue that not presented.", new Object[]{Integer.valueOf(r1)}));
        return;
    }

    @Override // com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void setup() {
        StringBuilder r0 = new StringBuilder();
        r0.append("CodecFilter.setup enter. type:");
        String[] r1 = MediaConst.FRAME_TYPE_TEXT;
        r0.append(r1[this.mMediaInfo.type]);
        TLog.info(this, r0.toString());
        IYYThread r2 = this.mThread;
        Object[] r3 = new Object[1];
        if (this.mTrackId != 0) goto L5;
        String r4 = "video";
    L6:
        r3[0] = r4;
        r2.setName(String.format("%s decode", r3));
        this.mInputFrameCount = 0;
        this.mOutputFrameCount = 0;
        this.mIsStop.set(false);
        super.setup();
        TLog.info(this, "CodecFilter.setup leave. type:" + r1[this.mMediaInfo.type]);
        return;
    L5:
        r4 = "audio";
        goto L6
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void stop() {
        TLog.info(this, "CodecFilter.setop enter.");
        this.mIsStop.set(true);
        this.mThread.removeMessages(1002);
        this.mThread.sendEmptyMessage(1002);
    }
}
