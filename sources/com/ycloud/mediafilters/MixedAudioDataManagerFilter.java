package com.ycloud.mediafilters;

import com.ycloud.api.common.SampleType;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.YYMediaSample;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class MixedAudioDataManagerFilter extends AbstractYYMediaFilter {
    private AtomicBoolean mInited;

    public MixedAudioDataManagerFilter() {
        this.mInited = new AtomicBoolean(false);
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
        c.j(this, "AudioDataManagerFilter init success!!");
        this.mInited.set(true);
        MixedAudioDataManager.instance().reset();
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
        MixedAudioDataManager.instance().writeMediaFormat(r6.mMediaFormat);
        c.j(this, "[MediaMuxer]Audio mediaformat: " + r6.mMediaFormat.toString() + " container what:" + r6.mMediaFormat.containsKey("what") + " enumSize:");
    L20:
        deliverToDownStream(r6);
        return true;
    L13:
        if ((r6.mBufferFlag & 2) != 0) goto L20;
        if (r6.mDataByteBuffer == null) goto L20;
        int r8 = r6.mBufferSize;
        if (r8 < 0) goto L20;
        ByteBuffer r9 = ByteBuffer.allocate(r8);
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
        MixedAudioDataManager.instance().write(r0);
        r6.mDataByteBuffer.rewind();
        goto L20
    }

    public void startRecord() {
        if (this.mInited.get() == false) goto L6;
        MixedAudioDataManager.instance().startRecord();
        return;
    }

    public void stopRecord() {
        if (this.mInited.get() == false) goto L6;
        MixedAudioDataManager.instance().stopRecord();
        return;
    }
}
