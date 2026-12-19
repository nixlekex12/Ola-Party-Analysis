package com.ycloud.mediafilters;

import android.os.Handler;
import com.inmobi.commons.core.configs.CrashConfig;
import com.ycloud.api.common.SampleType;
import com.ycloud.datamanager.a;
import com.ycloud.datamanager.b;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.YYMediaSample;

/* JADX INFO: loaded from: classes4.dex */
public class AVSyncFilter extends AbstractYYMediaFilter {
    private static int kTIME_OUT_MS = 2000;
    private boolean mAudioStop;
    private volatile long mAudioTotalLen;
    private volatile boolean mRequestStop;
    private volatile long mRequestStopPTS;
    private Handler mStopProcessHandler;
    private Runnable mStopRunnable;
    private boolean mVideoStop;
    private volatile long mVideoTotalLen;

    static {
    }

    public AVSyncFilter() {
    }

    private void checkStop() {
        monitor-enter(this);
    L21:
        th = move-exception;
        throw th;
    L4:
        if (this.mRequestStop == false) goto L19;
        int r4 = 1;
        if ((System.currentTimeMillis() - this.mRequestStopPTS) <= kTIME_OUT_MS) goto L8;
        boolean r0 = true;
    L10:
        if (this.mVideoStop == true) goto L12;
    L13:
        if (r0 == false) goto L19;
    L14:
        this.mStopProcessHandler.post(this.mStopRunnable);     // Catch: Throwable -> L21
        this.mRequestStop = false;     // Catch: Throwable -> L21
        Object[] r3 = new Object[3];     // Catch: Throwable -> L21
        r3[0] = Long.valueOf(this.mAudioTotalLen / 1000);     // Catch: Throwable -> L21
        r3[1] = Long.valueOf(this.mVideoTotalLen / 1000);     // Catch: Throwable -> L21
        if (r0 == true) goto L18;
        r4 = 0;
    L18:
        r3[2] = Integer.valueOf(r4);     // Catch: Throwable -> L21
        c.k("AVSyncFilter", " stop audioLen %d : videoLen %d time out %d", r3);     // Catch: Throwable -> L21
        goto L19
    L12:
        if (this.mAudioStop == true) goto L14;
    L8:
        r0 = false;
    L19:
        monitor-exit(this);     // Catch: Throwable -> L21
    }

    private void processAudioSample(YYMediaSample r7) {
        this.mAudioTotalLen = a.n().i();
        if (this.mRequestStop == false) goto L16;
        if (this.mAudioStop == true) goto L16;
        if (this.mAudioTotalLen <= this.mVideoTotalLen) goto L10;
    L8:
        this.mAudioStop = true;
        goto L16
    L10:
        if (this.mVideoStop == false) goto L16;
        if ((this.mVideoTotalLen - this.mAudioTotalLen) <= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L8;
        c.l("AVSyncFilter", "processAudioSample " + (this.mAudioTotalLen - this.mVideoTotalLen) + " >> " + r7.mAndoridPtsNanos + " >> " + this.mAudioTotalLen + ":" + this.mVideoTotalLen);
    L16:
        if (this.mAudioStop == true) goto L18;
        deliverToDownStream(r7);
    L18:
        checkStop();
    }

    private void processVideoSample(YYMediaSample r8) {
        this.mVideoTotalLen = b.q().i();
        if (this.mRequestStop == false) goto L16;
        if (this.mVideoStop == true) goto L16;
        if (this.mVideoTotalLen < this.mAudioTotalLen) goto L10;
    L8:
        this.mVideoStop = true;
        goto L16
    L10:
        if (this.mAudioStop == false) goto L16;
        if ((this.mAudioTotalLen - this.mVideoTotalLen) <= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L8;
        int r1 = (int) ((this.mAudioTotalLen - this.mVideoTotalLen) - 60000);
        c.l("AVSyncFilter", "processVideoSample " + r1 + " >> " + r8.mAndoridPtsNanos + " >> " + this.mAudioTotalLen + ":" + this.mVideoTotalLen);
        r8.mAndoridPtsNanos = r8.mAndoridPtsNanos + ((long) (r1 * 1000));
        this.mVideoStop = true;
        deliverToDownStream(r8);
        this.mVideoTotalLen = b.q().i();
    L16:
        if (this.mVideoStop == true) goto L18;
        deliverToDownStream(r8);
    L18:
        checkStop();
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r2, Object r3) {
        if (r2.mMediaFormat == null) goto L8;
        if (r2.mDataByteBuffer != null) goto L8;
    L9:
        deliverToDownStream(r2);
        return true;
    L8:
        if ((r2.mBufferFlag & 2) != 0) goto L9;
        if (r2.mDataByteBuffer != null) goto L13;
        return true;
    L13:
        if (r2.mBufferSize < 0) goto L24;
        SampleType r4 = r2.mSampleType;
        if (r4 != SampleType.VIDEO) goto L18;
        processVideoSample(r2);
        return true;
    L18:
        if (r4 != SampleType.AUDIO) goto L26;
        processAudioSample(r2);
        return true;
    L26:
        return true;
    L24:
        return true;
    }

    public void startRecord() {
        this.mRequestStop = false;
        this.mAudioStop = false;
        this.mVideoStop = false;
        this.mVideoTotalLen = 0;
        this.mAudioTotalLen = 0;
    }

    public void stopRecord(Runnable r5, long r6, boolean r8) {
        this.mRequestStopPTS = System.currentTimeMillis();
        this.mAudioTotalLen = r6;
        this.mAudioStop = r8;
        this.mStopRunnable = r5;
        this.mStopProcessHandler = new Handler();
        this.mRequestStop = true;
        if (this.mVideoTotalLen != 0) goto L5;
    L6:
        c.k("AVSyncFilter", " have not receive sample ,so stop. audioLen %d : videoLen %d ", new Object[]{Long.valueOf(this.mAudioTotalLen / 1000), Long.valueOf(this.mVideoTotalLen / 1000)});
        this.mStopRunnable.run();
        this.mRequestStop = false;
        return;
    L5:
        if (this.mAudioTotalLen == 0) goto L6;
    }
}
