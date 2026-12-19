package com.yy.mediaframework.encoder;

import com.huawei.hms.framework.common.ContainerUtils;
import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.base.VideoEncoderType;
import com.yy.mediaframework.utils.YMFLog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class HardEncoderFrameRateAdaptor {
    private String mConfigStr;
    private boolean mEnableSyncFps;
    private int mFrameCount;
    private long mLastCountTime;
    private List<Integer> mLastFps;
    private int mModifiedEncFps;
    private long mNewTurnTime;
    private int mSampleEncFpsDiff;
    private long mStatInterval;
    private int mSyncFpsInterval;

    public HardEncoderFrameRateAdaptor() {
        this.mEnableSyncFps = true;
        this.mSampleEncFpsDiff = 3;
        this.mSyncFpsInterval = 15;
        this.mStatInterval = 5;
        this.mLastFps = new ArrayList();
        this.mConfigStr = null;
        this.mModifiedEncFps = 0;
    }

    private boolean checkSyncFps(VideoEncoderConfig r15) {
        this.mFrameCount++;
        long r2 = System.currentTimeMillis();
        if (this.mNewTurnTime != 0) goto L7;
        this.mNewTurnTime = r2;
        this.mLastCountTime = r2;
    L5:
        this.mLastFps.clear();
        return false;
    L7:
        long r4 = r2 - this.mLastCountTime;
        if (r4 < (this.mStatInterval * 1000)) goto L14;
        this.mLastFps.add(Integer.valueOf((int) (this.mFrameCount / (r4 / 1000.0f))));
        if (this.mLastFps.size() <= 100) goto L12;
        this.mLastFps.remove(0);
    L12:
        this.mLastCountTime = r2;
        this.mFrameCount = 0;
    L14:
        if ((r2 - this.mNewTurnTime) >= (this.mSyncFpsInterval * 1000)) goto L16;
        return false;
    L16:
        int r8 = this.mFrameCount;
        if (r8 != 0) goto L19;
    L21:
        this.mNewTurnTime = r2;
        if (this.mLastFps.isEmpty() == false) goto L24;
        return false;
    L24:
        int r3 = this.mLastFps.size();
        int r5 = 0;
        int r6 = 0;
        int r9 = 0;
        int r10 = 0;
    L25:
        if (r5 >= r3) goto L32;
        int r11 = this.mLastFps.get(r5).intValue();
        if (r5 <= 0) goto L31;
        if (Math.abs(r11 - r10) <= 3) goto L31;
        r9 = r9 + 1;
    L31:
        r6 = r6 + r11;
        r5 = r5 + 1;
        r10 = r11;
        goto L25
    L32:
        int r7 = r6 / r3;
        int r12 = r15.mFrameRate;
        if (r9 > (r3 / 2)) goto L41;
        if (r7 <= 7) goto L41;
        int r13 = this.mSampleEncFpsDiff;
        if (r7 >= (r12 - r13)) goto L38;
    L39:
        YMFLog.info(this, "[Encoder ]", "checkSyncFps, sample len:" + r3 + ", vibratCount:" + r9 + ", sync camera fps:" + r7 + ", old enc fps:" + r12);
        this.mModifiedEncFps = r7;
        r15.mFrameRate = r7;
        this.mLastCountTime = 0;
        this.mFrameCount = 0;
        this.mNewTurnTime = 0;
        return true;
    L38:
        if (r7 > (r13 + r12)) goto L39;
    L41:
        YMFLog.info(this, "[Encoder ]", "checkSyncFps, sample len:" + r3 + ", vibratCount:" + r9 + ", camera fps:" + r7 + ", enc fps:" + r12);
        goto L5
    L19:
        if (r4 <= 0) goto L21;
        this.mLastFps.add(Integer.valueOf((int) (r8 / (r4 / 1000.0f))));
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

    public boolean checkFrameRate(VideoEncoderConfig r3) {
        updateSyncFpsParam(r3.mEncodeParameter);
        if (this.mEnableSyncFps == false) goto L10;
        VideoEncoderType r0 = r3.mEncodeType;
        if (r0 == VideoEncoderType.HARD_ENCODER_H264) goto L9;
        if (r0 == VideoEncoderType.HARD_ENCODER_H265) goto L9;
        return false;
    L9:
        return checkSyncFps(r3);
    L10:
        return false;
    }
}
