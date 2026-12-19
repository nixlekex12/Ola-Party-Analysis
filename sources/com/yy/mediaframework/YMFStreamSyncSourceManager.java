package com.yy.mediaframework;

import com.yy.mediaframework.api.YMFVideoEncodeFrame;
import com.yy.mediaframework.utils.YMFLog;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes8.dex */
public class YMFStreamSyncSourceManager {
    private static YMFStreamSyncSourceManager mInstance;
    private AtomicBoolean mChangeSyncSourceFlag;
    private AtomicLong mHighStreamChangeSyncSourcePts;
    private byte[] mHighStreamExtraData;
    public AtomicInteger mHighStreamFirstSsrc;
    private AtomicLong mLowStreamChangeSyncSourcePts;
    private byte[] mLowStreamExtraData;
    public AtomicInteger mLowStreamFirstSsrc;
    private int mPrintHighStreamSsrc;
    private int mPrintLowStreamSsrc;

    public YMFStreamSyncSourceManager() {
        this.mChangeSyncSourceFlag = new AtomicBoolean(false);
        this.mHighStreamChangeSyncSourcePts = new AtomicLong(0);
        this.mLowStreamChangeSyncSourcePts = new AtomicLong(0);
        this.mHighStreamFirstSsrc = new AtomicInteger(0);
        this.mLowStreamFirstSsrc = new AtomicInteger(0);
        this.mPrintHighStreamSsrc = -1;
        this.mPrintLowStreamSsrc = -1;
        this.mHighStreamFirstSsrc.set(randomInt(10, 100));
        this.mLowStreamFirstSsrc.set(randomInt(10, 100));
    }

    private void getHighStreamExtraData(YMFVideoEncodeFrame r9) {
        if (this.mHighStreamExtraData != null) goto L6;
        this.mHighStreamExtraData = new byte[20];
    L6:
        if (r9.pts < this.mHighStreamChangeSyncSourcePts.get()) goto L8;
    L10:
        String r0 = "ssrc=" + this.mHighStreamFirstSsrc.get();
        int r1 = this.mHighStreamFirstSsrc.get();
    L11:
        String r2 = r0 + ":";
        System.arraycopy(r2.getBytes(), 0, this.mHighStreamExtraData, 0, r2.length());
        r9.extraData = this.mHighStreamExtraData;
        r9.extraDataLen = r2.length();
        if (this.mPrintHighStreamSsrc != r1) goto L14;
        return;
    L14:
        if (r9.pts > 0) goto L16;
        return;
    L16:
        if (r9.frameType >= 5) goto L21;
        YMFLog.error(this, "[SSRC]", "high " + r9.streamId + "  " + r9.pts + " ssrc:" + r2);
        this.mPrintHighStreamSsrc = r1;
        return;
    L21:
        return;
    L8:
        if (this.mHighStreamChangeSyncSourcePts.get() <= 0) goto L10;
        r0 = "ssrc=1";
        r1 = 1;
        goto L11
    }

    public static YMFStreamSyncSourceManager getInstance() {
        if (mInstance != null) goto L6;
        mInstance = new YMFStreamSyncSourceManager();
    L6:
        return mInstance;
    }

    private void getLowStreamExtraData(YMFVideoEncodeFrame r9) {
        if (this.mLowStreamExtraData != null) goto L6;
        this.mLowStreamExtraData = new byte[20];
    L6:
        if (r9.pts < this.mLowStreamChangeSyncSourcePts.get()) goto L8;
    L10:
        String r0 = "ssrc=" + this.mLowStreamFirstSsrc.get();
        int r1 = this.mLowStreamFirstSsrc.get();
    L11:
        String r2 = r0 + ":";
        System.arraycopy(r2.getBytes(), 0, this.mLowStreamExtraData, 0, r2.length());
        r9.extraData = this.mLowStreamExtraData;
        r9.extraDataLen = r2.length();
        if (this.mPrintLowStreamSsrc != r1) goto L14;
        return;
    L14:
        if (r9.pts > 0) goto L16;
        return;
    L16:
        if (r9.frameType >= 5) goto L21;
        YMFLog.error(this, "[SSRC]", "low" + r9.streamId + "  " + r9.pts + " ssrc:" + r2);
        this.mPrintLowStreamSsrc = r1;
        return;
    L21:
        return;
    L8:
        if (this.mLowStreamChangeSyncSourcePts.get() <= 0) goto L10;
        r0 = "ssrc=1";
        r1 = 1;
        goto L11
    }

    private static int randomInt(int r1, int r2) {
        return (new Random().nextInt(r2) % ((r2 - r1) + 1)) + r1;
    }

    public void changeEncoderConfig() {
        monitor-enter(this);
        this.mChangeSyncSourceFlag.set(true);     // Catch: Throwable -> L6
        this.mHighStreamChangeSyncSourcePts.set(-1);     // Catch: Throwable -> L6
        this.mLowStreamChangeSyncSourcePts.set(-1);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void changeVideoConfig() {
        monitor-enter(this);
        this.mChangeSyncSourceFlag.set(true);     // Catch: Throwable -> L6
        this.mHighStreamChangeSyncSourcePts.set(-1);     // Catch: Throwable -> L6
        this.mLowStreamChangeSyncSourcePts.set(-1);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void changeVideoSource() {
        monitor-enter(this);
        this.mChangeSyncSourceFlag.set(true);     // Catch: Throwable -> L6
        this.mHighStreamChangeSyncSourcePts.set(-1);     // Catch: Throwable -> L6
        this.mLowStreamChangeSyncSourcePts.set(-1);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void deInit() {
        this.mLowStreamChangeSyncSourcePts.set(-1);
        this.mHighStreamChangeSyncSourcePts.set(-1);
        this.mChangeSyncSourceFlag.set(false);
    }

    public boolean getAndResetSyncSourceFlag(long r4) {
        monitor-enter(this);
        boolean r0 = this.mChangeSyncSourceFlag.get();     // Catch: Throwable -> L8
        this.mChangeSyncSourceFlag.set(false);     // Catch: Throwable -> L8
        if (r0 == false) goto L6;
        this.mHighStreamChangeSyncSourcePts.set(r4);     // Catch: Throwable -> L8
        this.mLowStreamChangeSyncSourcePts.set(r4);     // Catch: Throwable -> L8
        this.mHighStreamFirstSsrc.getAndIncrement();     // Catch: Throwable -> L8
        this.mLowStreamFirstSsrc.getAndIncrement();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return r0;
    L8:
        th = move-exception;
        throw th;
    }

    public void getExtraData(YMFVideoEncodeFrame r2) {
        if (r2.streamId != 0) goto L5;
        getHighStreamExtraData(r2);
        return;
    L5:
        getLowStreamExtraData(r2);
    }

    public void reStartCapture() {
        monitor-enter(this);
        this.mChangeSyncSourceFlag.set(true);     // Catch: Throwable -> L6
        this.mHighStreamChangeSyncSourcePts.set(-1);     // Catch: Throwable -> L6
        this.mLowStreamChangeSyncSourcePts.set(-1);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
