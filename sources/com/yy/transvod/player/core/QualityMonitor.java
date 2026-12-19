package com.yy.transvod.player.core;

import android.os.Message;
import com.huawei.hms.support.api.entity.auth.AuthCode;
import com.yy.base.taskexecutor.hook.h;
import com.yy.transvod.player.log.TLog;
import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes10.dex */
public class QualityMonitor {
    private static int mRenderFramerate;
    private float mDecodeFps;
    private int mDecodeHeight;
    private int mDecodeType;
    private int mDecodeWidth;
    private boolean mIsFisrstTimeTag;
    private boolean mIsVideoStallsHappen;
    private long mLastRenderTimeStamp;
    private long mLastTimeForDecodeBitrate;
    private long mLastTimeForFrameRate;
    private WeakReference<IVodMessageHandler> mMessageHander;
    private AtomicInteger mPlayTaskId;
    private int mRecToRenderDelay;
    private long mReceiveAudioDataInCycle;
    private long mReceiveVideoDataInCycle;
    private int mRenderFramesInCycle;
    private int mStallsType;
    private int mTimeTag;
    private Timer mTimer;

    static {
    }

    public QualityMonitor() {
        this.mPlayTaskId = new AtomicInteger(0);
        this.mMessageHander = new WeakReference(null);
        this.mIsFisrstTimeTag = true;
        this.mIsVideoStallsHappen = false;
        this.mStallsType = -1;
        this.mDecodeType = 0;
        this.mDecodeWidth = 0;
        this.mDecodeHeight = 0;
        this.mRecToRenderDelay = 0;
        this.mRenderFramesInCycle = 0;
        this.mReceiveVideoDataInCycle = 0;
        this.mReceiveAudioDataInCycle = 0;
        this.mLastRenderTimeStamp = 0;
        this.mLastTimeForDecodeBitrate = 0;
        this.mLastTimeForFrameRate = 0;
        this.mDecodeFps = 0.0f;
    }

    static /* synthetic */ boolean access$000(QualityMonitor r0) {
        return r0.mIsFisrstTimeTag;
    }

    static /* synthetic */ boolean access$002(QualityMonitor r0, boolean r1) {
        r0.mIsFisrstTimeTag = r1;
        return r1;
    }

    static /* synthetic */ long access$102(QualityMonitor r0, long r1) {
        r0.mReceiveVideoDataInCycle = r1;
        return r1;
    }

    static /* synthetic */ long access$202(QualityMonitor r0, long r1) {
        r0.mReceiveAudioDataInCycle = r1;
        return r1;
    }

    static /* synthetic */ int access$302(QualityMonitor r0, int r1) {
        r0.mRenderFramesInCycle = r1;
        return r1;
    }

    static /* synthetic */ int access$400(QualityMonitor r0) {
        return r0.mTimeTag;
    }

    static /* synthetic */ int access$402(QualityMonitor r0, int r1) {
        r0.mTimeTag = r1;
        return r1;
    }

    static /* synthetic */ int access$408(QualityMonitor r2) {
        int r0 = r2.mTimeTag;
        r2.mTimeTag = r0 + 1;
        return r0;
    }

    static /* synthetic */ long access$500(QualityMonitor r2) {
        return r2.mLastRenderTimeStamp;
    }

    static /* synthetic */ boolean access$600(QualityMonitor r0) {
        return r0.mIsVideoStallsHappen;
    }

    static /* synthetic */ boolean access$602(QualityMonitor r0, boolean r1) {
        r0.mIsVideoStallsHappen = r1;
        return r1;
    }

    static /* synthetic */ int access$700(QualityMonitor r0) {
        return r0.mStallsType;
    }

    static /* synthetic */ int access$702(QualityMonitor r0, int r1) {
        r0.mStallsType = r1;
        return r1;
    }

    static /* synthetic */ void access$800(QualityMonitor r0, int r1) {
        r0.doSendMessages(r1);
    }

    static /* synthetic */ int access$902(QualityMonitor r0, int r1) {
        r0.mRecToRenderDelay = r1;
        return r1;
    }

    private void doSendMessages(int r11) {
        IVodMessageHandler r0 = this.mMessageHander.get();
        if (r0 != null) goto L5;
        return;
    L5:
        Message r7 = null;
        switch(r11) {
            case 6000: goto L23;
            case 6001: goto L19;
            case 6002: goto L17;
            case 6003: goto L16;
            case 6004: goto L12;
            case 6005: goto L10;
            case 6006: goto L9;
            case 6007: goto L8;
            default: goto L25;
        };
    L8:
        int r12 = 6007;
        int r1 = (int) this.mDecodeFps;
    L24:
        r7 = Message.obtain(null, r12, r1, 0);
        goto L25
    L9:
        r7 = Message.obtain(null, AuthCode.StatusCode.PERMISSION_EXPIRED, 1, this.mStallsType);
        goto L25
    L10:
        r7 = Message.obtain(null, AuthCode.StatusCode.PERMISSION_NOT_AUTHORIZED, this.mIsVideoStallsHappen ? 1 : 0, this.mStallsType);
        goto L25
    L16:
        r7 = Message.obtain(null, 6003, this.mDecodeWidth, this.mDecodeHeight);
        TLog.info(this, String.format(Locale.getDefault(), "QualityMonitor output size %d * %d  , taskId %d", new Object[]{Integer.valueOf(this.mDecodeWidth), Integer.valueOf(this.mDecodeHeight), Integer.valueOf(this.mPlayTaskId.get())}));
        goto L25
    L17:
        r12 = 6002;
        r1 = this.mDecodeType;
        goto L24
    L23:
        r12 = 6000;
        r1 = this.mRecToRenderDelay;
    L25:
        r0.handleMessage(r7);
        return;
    L12:
        if (this.mLastTimeForDecodeBitrate != 0) goto L14;
        float r13 = 5.0f;
    L15:
        r7 = Message.obtain(null, AuthCode.StatusCode.PERMISSION_NOT_EXIST, (int) ((this.mReceiveVideoDataInCycle * 8) / r13), (int) ((this.mReceiveAudioDataInCycle * 8) / r13));
        this.mLastTimeForDecodeBitrate = System.currentTimeMillis();
        goto L25
    L14:
        r13 = (System.currentTimeMillis() - this.mLastTimeForDecodeBitrate) / 1000;
        goto L15
    L19:
        if (this.mLastTimeForFrameRate != 0) goto L21;
        float r14 = 2.0f;
    L22:
        int r15 = (int) (this.mRenderFramesInCycle / r14);
        mRenderFramerate = r15;
        r7 = Message.obtain(null, 6001, r15, 0);
        this.mLastTimeForFrameRate = System.currentTimeMillis();
        goto L25
    L21:
        r14 = (System.currentTimeMillis() - this.mLastTimeForFrameRate) / 1000;
        goto L22
    }

    public static int getFrameRate() {
        return mRenderFramerate;
    }

    public void addReceiveAudioDataSizeInCycle(int r5) {
        this.mReceiveAudioDataInCycle += (long) r5;
    }

    public void addReceiveVideoDataSizeInCycle(int r5) {
        this.mReceiveVideoDataInCycle += (long) r5;
    }

    public void addRenderFramesInCycle() {
        this.mRenderFramesInCycle++;
    }

    public int getmDecodeType() {
        return this.mDecodeType;
    }

    public void setCallback(IVodMessageHandler r2) {
        this.mMessageHander = new WeakReference(r2);
    }

    public void setDecodeFps(float r1) {
        this.mDecodeFps = r1;
        doSendMessages(6007);
    }

    public void setDecodeOutputSize(int r1, int r2) {
        this.mDecodeWidth = r1;
        this.mDecodeHeight = r2;
        doSendMessages(6003);
    }

    public void setDecodeType(int r1) {
        this.mDecodeType = r1;
        doSendMessages(6002);
    }

    public void setLastRenderTimeStamp(long r1) {
        this.mLastRenderTimeStamp = r1;
    }

    public void setRecToRenderDelay(int r1) {
        this.mRecToRenderDelay = r1;
    }

    public void setStallType(int r1) {
        this.mStallsType = r1;
    }

    public void start(int r7) {
        this.mPlayTaskId.set(r7);
        TLog.info(this, String.format(Locale.getDefault(), "QualityMonitor playTaskId %d", new Object[]{Integer.valueOf(this.mPlayTaskId.get())}));
        TLog.info(this, "QualityMonitor start");
        if (this.mTimer != null) goto L5;
        h r0 = new h("\u200bcom.yy.transvod.player.core.QualityMonitor", "com.yy.transvod.player.core.QualityMonitor#start");
        this.mTimer = r0;
        r0.schedule(new AnonymousClass1(this), 1000, 100);
    L5:
        TLog.info(this, "QualityMonitor start 111");
    }

    public void stop() {
        Timer r0 = this.mTimer;
        if (r0 == null) goto L6;
        r0.cancel();
        this.mTimer = null;
        this.mIsFisrstTimeTag = true;
        this.mLastTimeForFrameRate = 0;
        this.mLastTimeForDecodeBitrate = 0;
        return;
    }
}
