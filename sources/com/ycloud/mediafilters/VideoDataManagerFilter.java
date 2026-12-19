package com.ycloud.mediafilters;

import com.ycloud.api.common.SampleType;
import com.ycloud.api.videorecord.i;
import com.ycloud.datamanager.b;
import com.ycloud.datamanager.d;
import com.ycloud.mediarecord.RecordConfig;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.YYMediaSample;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class VideoDataManagerFilter extends AbstractYYMediaFilter {
    private MediaFilterContext mFilterContext;
    private AtomicBoolean mInited;
    private i mRecordListener;

    public VideoDataManagerFilter(MediaFilterContext r3) {
        this.mInited = new AtomicBoolean(false);
        this.mFilterContext = r3;
        init();
    }

    private void recordCallback(int r3, float r4) {
        if (this.mRecordListener != null) goto L7;
        RecordConfig r0 = this.mFilterContext.getRecordConfig();
        if (r0 == null) goto L7;
        this.mRecordListener = r0.getRecordListener();
    L7:
        i r1 = this.mRecordListener;
        if (r1 == null) goto L18;
        if (r3 != 0) goto L12;
        r1.onProgress(r4);
        return;
    L12:
        if (r3 != 1) goto L15;
        r1.onStart(true);
        return;
    L15:
        if (r3 != 2) goto L21;
        r1.onStop(true);
        return;
    L21:
        return;
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter
    public void deInit() {
        super.deInit();
        if (this.mInited.getAndSet(false) == true) goto L7;
        String r0 = "[tracer] VideoDataManagerFilter deinit, but it is not initialized state!!!";
    L5:
        c.j(this, r0);
        return;
    L7:
        this.mInited.set(false);
        r0 = "[tracer] VideoDataManagerFilter deinit success!!!";
        goto L5
    }

    public void init() {
        if (this.mInited.get() == false) goto L6;
        c.j(this, "VideoDataManagerFilter is initialized already, so just return");
        return;
    L6:
        c.j(this, "VideoDataManagerFilter init success!!");
        this.mInited.set(true);
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r6, Object r7) {
        if (this.mInited.get() == true) goto L5;
        return false;
    L5:
        if (r6.mSampleType == SampleType.VIDEO) goto L8;
        return false;
    L8:
        if (r6.mMediaFormat == null) goto L13;
        if (r6.mDataByteBuffer != null) goto L13;
        b.q().C(r6.mMediaFormat);
        c.j(this, "[MediaMuxer]video mediaformat: " + r6.mMediaFormat.toString() + " container what:" + r6.mMediaFormat.containsKey("what") + " enumSize:");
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
        d r0 = new d();
        r0.a = r9;
        r0.d = r6.mBufferFlag;
        r0.b = r6.mBufferOffset;
        r0.c = r6.mBufferSize;
        r0.e = r6.mAndoridPtsNanos / 1000;
        r0.f = r6.mFrameType;
        r0.g = r6.bodyFrameDataArrClone();
        r0.h = r6.faceFrameDataArrClone();
        b.q().B(r0);
        r6.mDataByteBuffer.rewind();
        goto L20
    }

    public void startRecord() {
        if (this.mInited.get() == false) goto L5;
        b.q().z();
    L5:
        recordCallback(1, 0.0f);
    }

    public void stopRecord() {
        if (this.mInited.get() == false) goto L5;
        b.q().A();
    L5:
        recordCallback(2, 0.0f);
    }
}
