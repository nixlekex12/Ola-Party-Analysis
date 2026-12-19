package com.yy.mediaframework.inteligence.framerate;

import com.huawei.hms.framework.common.ContainerUtils;
import com.yy.mediaframework.base.VideoEncoderType;
import com.yy.mediaframework.inteligence.common.ResolutionModifyConfig;
import com.yy.mediaframework.inteligence.common.ResolutionModifyNotFoundException;
import com.yy.mediaframework.utils.YMFLog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class CaptureSyncEncodeFrameRateModify implements IFrameRateModify {
    public AdjustFrameRateModify mAjustFRModify;
    private String mConfigStr;
    private int mCurrentBitRateSuggest;
    private boolean mEnableSyncFps;
    private int mFrameCount;
    private int mLastBitRateSuggest;
    private long mLastCountTime;
    private List<Integer> mLastFps;
    private int mModifiedEncFps;
    private long mNewTurnTime;
    private int mSampleEncFpsDiff;
    private long mStatInterval;
    private int mSyncFpsInterval;

    public CaptureSyncEncodeFrameRateModify() {
        this.mEnableSyncFps = true;
        this.mSampleEncFpsDiff = 3;
        this.mSyncFpsInterval = 15;
        this.mStatInterval = 5;
        this.mLastFps = new ArrayList();
        this.mConfigStr = null;
        this.mLastBitRateSuggest = 0;
        this.mCurrentBitRateSuggest = 0;
        this.mAjustFRModify = null;
        this.mModifiedEncFps = 0;
    }

    private int checkSyncFps(int r14) {
        this.mFrameCount++;
        long r0 = System.currentTimeMillis();
        if (this.mNewTurnTime != 0) goto L7;
        this.mNewTurnTime = r0;
        this.mLastCountTime = r0;
    L5:
        this.mLastFps.clear();
        return r14;
    L7:
        long r2 = r0 - this.mLastCountTime;
        if (r2 < (this.mStatInterval * 1000)) goto L14;
        this.mLastFps.add(Integer.valueOf((int) (this.mFrameCount / (r2 / 1000.0f))));
        if (this.mLastFps.size() <= 100) goto L12;
        this.mLastFps.remove(0);
    L12:
        this.mLastCountTime = r0;
        this.mFrameCount = 0;
    L14:
        if ((r0 - this.mNewTurnTime) >= (this.mSyncFpsInterval * 1000)) goto L16;
        return r14;
    L16:
        int r6 = this.mFrameCount;
        if (r6 != 0) goto L19;
    L21:
        AdjustFrameRateModify r3 = this.mAjustFRModify;
        if (r3 == null) goto L26;
        int r7 = this.mCurrentBitRateSuggest;
        if (r7 <= 0) goto L26;
        r3.publishNetworkCodeRate(r7);
        YMFLog.info(this, "[Encoder ]", "update suggest bitrate, last:" + this.mLastBitRateSuggest + ", now:" + this.mCurrentBitRateSuggest);
    L26:
        this.mLastBitRateSuggest = this.mCurrentBitRateSuggest;
        this.mNewTurnTime = r0;
        if (this.mLastFps.isEmpty() == false) goto L29;
        return r14;
    L29:
        int r1 = this.mLastFps.size();
        int r4 = 0;
        int r8 = 0;
        int r9 = 0;
        int r10 = 0;
    L30:
        if (r4 >= r1) goto L37;
        int r11 = this.mLastFps.get(r4).intValue();
        if (r4 <= 0) goto L36;
        if (Math.abs(r11 - r10) <= 3) goto L36;
        r9 = r9 + 1;
    L36:
        r8 = r8 + r11;
        r4 = r4 + 1;
        r10 = r11;
        goto L30
    L37:
        int r12 = r8 / r1;
        if (r9 > (r1 / 2)) goto L54;
        if (r12 <= 7) goto L54;
        int r5 = this.mSampleEncFpsDiff;
        if (r12 >= (r14 - r5)) goto L43;
    L44:
        AdjustFrameRateModify r13 = this.mAjustFRModify;
        if (r13 != null) goto L47;
    L49:
        int r15 = 0;
    L50:
        YMFLog.info(this, "[Encoder ]", "sample len:" + r1 + ", vibratCount:" + r9 + ", sync camera fps:" + r12 + ", old enc fps:" + r14 + ", suggest fps:" + r15);
        int r16 = this.mModifiedEncFps;
        this.mModifiedEncFps = r12;
        if (r12 == r16) goto L5;
        this.mLastCountTime = 0;
        this.mFrameCount = 0;
        this.mNewTurnTime = 0;
        return r12;
    L47:
        if ((r13 instanceof AdjustFrameRateModify) == false) goto L49;
        r15 = (int) r13.getLastFrameRate();
        goto L50
    L43:
        if (r12 > (r5 + r14)) goto L44;
    L54:
        YMFLog.info(this, "[Encoder ]", "sample len:" + r1 + ", vibratCount:" + r9 + ", camera fps:" + r12 + ", enc fps:" + r14);
        goto L5
    L19:
        if (r2 <= 0) goto L21;
        this.mLastFps.add(Integer.valueOf((int) (r6 / (r2 / 1000.0f))));
        goto L21
    }

    private void setSyncSampleEncParams(String r3, String r4) {
        r3.hashCode();
        byte r1 = -1;
        switch(r3.hashCode()) {
            case -649105266: goto L14;
            case -623052469: goto L10;
            case -324580557: goto L6;
            default: goto L18;
        };
    L6:
        if (r3.equals("syncFpsInterval") == false) goto L18;
        r1 = 2;
        goto L18
    L10:
        if (r3.equals("enableSyncFps") == false) goto L18;
        r1 = 1;
        goto L18
    L14:
        if (r3.equals("fpsDiff") == false) goto L18;
        r1 = 0;
    L18:
        switch(r1) {
            case 0: goto L22;
            case 1: goto L21;
            case 2: goto L20;
            default: goto L26;
        };
    L20:
        this.mSyncFpsInterval = Integer.parseInt(r4);
        StringBuilder r5 = new StringBuilder();
        r5.append("setSyncSampleEncParams syncFpsInterval:");
        int r0 = this.mSyncFpsInterval;
    L23:
        r5.append(r0);
    L24:
        YMFLog.info(this, "[Encoder ]", r5.toString());
        return;
    L21:
        this.mEnableSyncFps = Boolean.parseBoolean(r4);
        r5 = new StringBuilder();
        r5.append("setSyncSampleEncParams enableSyncFps:");
        r5.append(this.mEnableSyncFps);
        goto L24
    L22:
        this.mSampleEncFpsDiff = Integer.parseInt(r4);
        r5 = new StringBuilder();
        r5.append("setSyncSampleEncParams fpsDiff:");
        r0 = this.mSampleEncFpsDiff;
        goto L23
    }

    private void updateSyncFpsParam(String r10) {
        if (r10 != null) goto L5;
        return;
    L5:
        String r1 = this.mConfigStr;
        if (r1 != null) goto L8;
    L23:
        String[] r2 = r10.split(":");     // Catch: Exception -> L20
        int r4 = 0;
    L12:
        if (r4 >= r2.length) goto L18;
        YMFLog.info(this, "[Encoder ]", "updateSyncFpsParam parse:" + r2[r4]);     // Catch: Exception -> L20
        String[] r5 = r2[r4].split(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: Exception -> L20
        if (r5.length != 2) goto L16;
        YMFLog.info(this, "[Encoder ]", "updateSyncFpsParam param item, name:" + r5[0] + ", value:" + r5[1]);     // Catch: Exception -> L20
        setSyncSampleEncParams(r5[0], r5[1]);     // Catch: Exception -> L20
    L17:
        r4 = r4 + 1;     // Catch: Exception -> L20
        goto L12
    L16:
        YMFLog.info(this, "[Encoder ]", "updateSyncFpsParam invalid param item:" + Arrays.toString(r5));     // Catch: Exception -> L20
        goto L17
    L18:
        this.mConfigStr = r10;     // Catch: Exception -> L20
        return;
    L20:
        e = move-exception;
        YMFLog.info(this, "[Encoder ]", "updateSyncFpsParam parse exception:" + e);
        return;
    L8:
        if (r1.equals(r10) == false) goto L23;
    }

    public int checkFrameRate(int r1, String r2, VideoEncoderType r3) {
        updateSyncFpsParam(r2);
        if (this.mEnableSyncFps == true) goto L5;
        return r1;
    L5:
        if (r3 == VideoEncoderType.HARD_ENCODER_H264) goto L9;
        if (r3 == VideoEncoderType.HARD_ENCODER_H265) goto L9;
        return r1;
    L9:
        return checkSyncFps(r1);
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public float getLastFrameRate() {
        AdjustFrameRateModify r0 = this.mAjustFRModify;
        if (r0 != null) goto L5;
        return 0.0f;
    L5:
        return r0.getLastFrameRate();
    }

    public void init(int r9, int r10, int r11, int r12, List<ResolutionModifyConfig> r13) {
        YMFLog.info(this, "[Encoder ]", "init FrameRateModify frameRate:" + r9 + ", codeRate:" + r10 + ", width:" + r11 + ", heigh:" + r12 + "config:" + Arrays.toString(r13.toArray()));
        AdjustFrameRateModify r2 = new AdjustFrameRateModify();     // Catch: ResolutionModifyNotFoundException -> L5
        this.mAjustFRModify = r2;     // Catch: ResolutionModifyNotFoundException -> L5
        r2.init(r9, r10, r11, r12, r13);     // Catch: ResolutionModifyNotFoundException -> L5
        return;
    L5:
        e = move-exception;
        YMFLog.error(this, "[Encoder ]", "init FrameRateModify exception:%s", new Object[]{e.toString()});
        this.mAjustFRModify = null;
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public boolean onInterceptDoFrame(long r2) {
        AdjustFrameRateModify r0 = this.mAjustFRModify;
        if (r0 != null) goto L5;
        return true;
    L5:
        return r0.onInterceptDoFrame(r2);
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public void publishCurrentFrameRate(int r2) {
        AdjustFrameRateModify r0 = this.mAjustFRModify;
        if (r0 == null) goto L6;
        r0.publishCurrentFrameRate(r2);
        return;
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public void publishCurrentResolution(int r2, int r3, int r4) {
        AdjustFrameRateModify r0 = this.mAjustFRModify;
        if (r0 == null) goto L6;
        r0.publishCurrentResolution(r2, r3, r4);
        return;
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public void publishNetworkCodeRate(int r3) {
        YMFLog.info(this, "[Encoder ]", "setNetworkBitrateSuggest:" + r3 + ", last:" + this.mLastBitRateSuggest + " enableSyncFps:" + this.mEnableSyncFps);
        this.mCurrentBitRateSuggest = r3;
        AdjustFrameRateModify r0 = this.mAjustFRModify;
        if (r0 == null) goto L6;
        r0.publishNetworkCodeRate(r3);
        return;
    }

    public void reInit(int r4, int r5, int r6, int r7, List<ResolutionModifyConfig> r8) {
        YMFLog.info(this, "[Encoder ]", "reInit");
        this.mLastCountTime = 0;
        this.mFrameCount = 0;
        this.mNewTurnTime = 0;
        this.mModifiedEncFps = 0;
        release();
        init(r4, r5, r6, r7, r8);
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public void release() {
        AdjustFrameRateModify r0 = this.mAjustFRModify;
        if (r0 == null) goto L6;
        r0.release();
        return;
    }

    @Override // com.yy.mediaframework.inteligence.framerate.IFrameRateModify
    public void setLastFrameRate(float r2) {
        AdjustFrameRateModify r0 = this.mAjustFRModify;
        if (r0 == null) goto L6;
        r0.setLastFrameRate(r2);
        return;
    }
}
