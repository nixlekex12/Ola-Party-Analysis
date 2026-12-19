package com.ycloud.mediafilters;

import com.ycloud.api.common.SampleType;
import com.ycloud.datamanager.a;
import com.ycloud.mediarecord.audio.AudioRecordConstant;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.YYMediaSample;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public class AudioDataManagerFilter extends AbstractYYMediaFilter {
    private MediaFilterContext mFilterContext;
    private AtomicBoolean mInited;
    private long mLastAudioFrameReceiveStamp;
    private long mLastAudioFrameSetPts;
    private int mStandardAduioInterval;

    public AudioDataManagerFilter(MediaFilterContext r3) {
        this.mInited = new AtomicBoolean(false);
        this.mFilterContext = r3;
        this.mStandardAduioInterval = (((AudioRecordConstant.CHANNELS * Segment.SHARE_MINIMUM) * 1000) * 1000) / AudioRecordConstant.SAMPLE_RATE;
        init();
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter
    public void deInit() {
        super.deInit();
        if (this.mInited.getAndSet(false) == true) goto L7;
        String r0 = "[tracer] AudioDataManagerFilter deinit, but it is not initialized state!!!";
    L5:
        c.j(this, r0);
        return;
    L7:
        this.mInited.set(false);
        r0 = "[tracer] AudioDataManagerFilter deinit success!!!";
        goto L5
    }

    public void init() {
        if (this.mInited.get() == false) goto L6;
        c.j(this, "AudioDataManagerFilter is initialized already, so just return");
        return;
    L6:
        this.mLastAudioFrameReceiveStamp = 0;
        this.mLastAudioFrameSetPts = 0;
        c.j(this, "AudioDataManagerFilter init success!!");
        this.mInited.set(true);
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r6, Object r7) {
        if (this.mInited.get() == true) goto L5;
        return false;
    L5:
        if (r6.mSampleType == SampleType.AUDIO) goto L8;
        return false;
    L8:
        if (r6.mMediaFormat == null) goto L13;
        if (r6.mDataByteBuffer != null) goto L13;
        a.n().y(r6.mMediaFormat);
        c.j(this, "[MediaMuxer]Audio mediaformat: " + r6.mMediaFormat.toString() + " container what:" + r6.mMediaFormat.containsKey("what") + " enumSize:");
    L23:
        deliverToDownStream(r6);
        return true;
    L13:
        if ((r6.mBufferFlag & 2) != 0) goto L23;
        if (r6.mDataByteBuffer == null) goto L23;
        int r8 = r6.mBufferSize;
        if (r8 < 0) goto L23;
        ByteBuffer r9 = ByteBuffer.allocate(r8);
        if (r9.remaining() < r6.mDataByteBuffer.remaining()) goto L22;
        r9.put(r6.mDataByteBuffer);
        r9.asReadOnlyBuffer();
        r9.position(r6.mBufferOffset);
        r9.limit(r6.mBufferSize);
        com.ycloud.datamanager.c r0 = new com.ycloud.datamanager.c();
        r0.a = r9;
        r0.d = r6.mBufferFlag;
        r0.b = r6.mBufferOffset;
        r0.c = r6.mBufferSize;
        r0.e = r6.mAndoridPtsNanos / 1000;
        a.n().x(r0);
        r6.mDataByteBuffer.rewind();
        goto L23
    L22:
        c.e(IMediaFilter.TAG, "buffer not enough");
        goto L23
    }

    public void startRecord() {
        if (this.mInited.get() == false) goto L6;
        a.n().v();
        return;
    }

    public void stopRecord() {
        if (this.mInited.get() == false) goto L6;
        a.n().w();
        return;
    }
}
