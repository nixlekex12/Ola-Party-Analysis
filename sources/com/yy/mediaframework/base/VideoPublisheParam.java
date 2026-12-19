package com.yy.mediaframework.base;

import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.mediaframework.UploadStreamStateParams;
import com.yy.mediaframework.inteligence.common.ResolutionModifyConfig;
import com.yy.mediaframework.stat.YMFLiveStatisticManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class VideoPublisheParam {
    public boolean bCustomCfg;
    public boolean bCustomVideoCfg;
    public boolean bEnableLocalDualStreamMode;
    public int bFrameNum;
    public boolean bIsSVCEncode;
    public boolean bLowLatency;
    public boolean bWebSdkCompatibility;
    public int captureFrameRate;
    public int captureResolutionHeight;
    public int captureResolutionWidth;

    @Deprecated
    public int codecid;
    public int enableAutoPreset;
    public int encodeBitrate;
    public int encodeFrameRate;

    @Deprecated
    public int encodeMaxBitrate;

    @Deprecated
    public int encodeMinBitrate;
    public int encodeResolutionHeight;
    public int encodeResolutionWidth;
    public VideoEncoderType encodeType;
    public String encoderParam;
    public float h264h265CodeRateRatio;
    public List<YMFLowStreamEncoderConfig> lowStreamConfigs;
    public int mCameraCaptureStrategy;
    public int mDegradationStrategy;
    public int screenOrientation;
    public List<ResolutionModifyConfig> weakNetConfigs;
    public int weakNetConfigsIntervalSecs;

    public VideoPublisheParam() {
        this.lowStreamConfigs = new ArrayList();
        this.weakNetConfigs = new ArrayList();
        this.bIsSVCEncode = false;
        this.bLowLatency = false;
        this.bWebSdkCompatibility = false;
        this.bEnableLocalDualStreamMode = false;
        this.screenOrientation = 0;
        this.mDegradationStrategy = -1;
        this.mCameraCaptureStrategy = -1;
    }

    private boolean checkWeakNetCfgParam(ResolutionModifyConfig r6, boolean r7) {
        boolean r0 = true;
        if (r7 == false) goto L5;
    L19:
        VideoEncoderType r3 = r6.videoEncoderType;
        if (r3 != VideoEncoderType.HARD_ENCODER_H265) goto L22;
    L25:
        float r2 = r6.maxCodeRate;
        float r4 = this.h264h265CodeRateRatio;
        r6.maxCodeRate = (int) (r2 * (r4 + 1.0f));
        r6.minCodeRate = (int) (r6.minCodeRate * (r4 + 1.0f));
    L26:
        if (r7 == false) goto L28;
        VideoEncoderType r8 = VideoEncoderType.SOFT_ENCODER_X264;
    L18:
        r6.videoEncoderType = r8;
    L30:
        return r0;
    L28:
        r6.encoderParams = "";
        goto L30
    L22:
        if (r3 == VideoEncoderType.SOFT_ENCODER_H265) goto L25;
        r0 = false;
        goto L26
    L5:
        if (UploadStreamStateParams.mDisableHardEncoder.get() == true) goto L19;
        if (this.enableAutoPreset != 1) goto L31;
        r8 = YYCodecRankReflector.Instance().getEncoderType();
        if (r8 == VideoEncoderType.DEFAULT) goto L32;
        int r5 = compareVideoEncoderType(r6.videoEncoderType, r8);
        if (r5 <= 0) goto L15;
        float r9 = r6.maxCodeRate;
        float r10 = this.h264h265CodeRateRatio;
        r6.maxCodeRate = (int) (r9 * (r10 + 1.0f));
        float r11 = r6.minCodeRate * (r10 + 1.0f);
    L14:
        r6.minCodeRate = (int) r11;
        goto L18
    L15:
        if (r5 >= 0) goto L17;
        float r12 = r6.maxCodeRate;
        float r13 = this.h264h265CodeRateRatio;
        r6.maxCodeRate = (int) (r12 * (1.0f - r13));
        r11 = r6.minCodeRate * (1.0f - r13);
        goto L14
    L17:
        r0 = false;
        goto L18
    L32:
        return false;
    L31:
        return false;
    }

    private int compareVideoEncoderType(VideoEncoderType r3, VideoEncoderType r4) {
        VideoEncoderType r0 = VideoEncoderType.HARD_ENCODER_H265;
        if (r3 == r0) goto L7;
        if (r3 == VideoEncoderType.SOFT_ENCODER_H265) goto L7;
    L12:
        if (r3 != VideoEncoderType.HARD_ENCODER_H264) goto L14;
    L15:
        if (r4 != r0) goto L17;
        return -1;
    L17:
        if (r4 == VideoEncoderType.SOFT_ENCODER_H265) goto L26;
        return 0;
    L26:
        return -1;
    L14:
        if (r3 == VideoEncoderType.SOFT_ENCODER_X264) goto L15;
        return 0;
    L7:
        if (r4 != VideoEncoderType.HARD_ENCODER_H264) goto L9;
        return 1;
    L9:
        if (r4 != VideoEncoderType.SOFT_ENCODER_X264) goto L12;
        return 1;
    }

    private boolean isSVCEncode(String r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.length() != 0) goto L6;
        return false;
    L6:
        return r3.replace(" ", "").contains("annexg=1");
    }

    public boolean checkAndSet(VideoPublisheParam r15) {
        this.captureFrameRate = r15.captureFrameRate;
        this.captureResolutionWidth = r15.captureResolutionWidth;
        this.captureResolutionHeight = r15.captureResolutionHeight;
        this.bFrameNum = r15.bFrameNum;
        this.encoderParam = r15.encoderParam;
        this.encodeFrameRate = r15.encodeFrameRate;
        this.encodeBitrate = r15.encodeBitrate;
        this.encodeResolutionWidth = r15.encodeResolutionWidth;
        this.encodeResolutionHeight = r15.encodeResolutionHeight;
        this.h264h265CodeRateRatio = r15.h264h265CodeRateRatio;
        this.enableAutoPreset = r15.enableAutoPreset;
        this.encodeType = r15.encodeType;
        this.codecid = r15.codecid;
        this.encodeMaxBitrate = r15.encodeMaxBitrate;
        this.encodeMinBitrate = r15.encodeMinBitrate;
        this.bCustomCfg = r15.bCustomCfg;
        this.bCustomVideoCfg = r15.bCustomVideoCfg;
        boolean r0 = isSVCEncode(r15.encoderParam);
        this.bIsSVCEncode = r0;
        if (r0 == false) goto L5;
    L33:
        VideoEncoderType r6 = r15.encodeType;
        if (r6 != VideoEncoderType.HARD_ENCODER_H265) goto L36;
    L37:
        float r7 = this.encodeBitrate;
        float r8 = this.h264h265CodeRateRatio;
        this.encodeBitrate = (int) (r7 * (r8 + 1.0f));
        this.encodeMaxBitrate = (int) (this.encodeMaxBitrate * (r8 + 1.0f));
        this.encodeMinBitrate = (int) (this.encodeMinBitrate * (r8 + 1.0f));
    L38:
        this.encodeType = VideoEncoderType.SOFT_ENCODER_X264;
        this.codecid = 201;
        if (r0 == false) goto L41;
        String r9 = r15.encoderParam;
    L42:
        this.encoderParam = r9;
        boolean r10 = true;
    L43:
        this.weakNetConfigsIntervalSecs = r15.weakNetConfigsIntervalSecs;
        this.weakNetConfigs.clear();
        List<ResolutionModifyConfig> r11 = r15.weakNetConfigs;
        if (r11 != null) goto L46;
    L54:
        this.weakNetConfigs = new ArrayList();
    L55:
        List<YMFLowStreamEncoderConfig> r1 = r15.lowStreamConfigs;
        if (r1 != null) goto L58;
    L72:
        this.bLowLatency = r15.bLowLatency;
        this.bWebSdkCompatibility = r15.bWebSdkCompatibility;
        this.bEnableLocalDualStreamMode = r15.bEnableLocalDualStreamMode;
        this.screenOrientation = r15.screenOrientation;
        this.mDegradationStrategy = r15.mDegradationStrategy;
        this.mCameraCaptureStrategy = r15.mCameraCaptureStrategy;
        YMFLiveStatisticManager.getInstance().setDesiredParam(0, r15.encodeResolutionWidth, r15.encodeResolutionHeight, r15.encodeBitrate / 1000, r15.encodeFrameRate);
        return r10;
    L58:
        if (r1.size() <= 0) goto L72;
        this.lowStreamConfigs.clear();
        int r2 = 0;
    L61:
        if (r2 >= r15.lowStreamConfigs.size()) goto L71;
        YMFLowStreamEncoderConfig r3 = r15.lowStreamConfigs.get(r2);
        if (UploadStreamStateParams.mDisableHardEncoder.get() == false) goto L70;
        int r12 = r3.mEncoderId;
        if (r12 != 220) goto L67;
    L68:
        float r13 = r3.mCodeRate;
        float r14 = this.h264h265CodeRateRatio;
        r3.mCodeRate = (int) (r13 * (r14 + 1.0f));
        r3.mMaxCodeRate = (int) (r3.mMaxCodeRate * (r14 + 1.0f));
        r3.mMinCodeRate = (int) (r3.mMinCodeRate * (r14 + 1.0f));
    L69:
        r3.mEncoderId = 201;
        goto L70
    L67:
        if (r12 != 221) goto L69;
    L70:
        this.lowStreamConfigs.add(new YMFLowStreamEncoderConfig(r3));
        r2 = r2 + 1;
        goto L61
    L71:
        YMFLiveStatisticManager.getInstance().setDesiredParam(1, r15.lowStreamConfigs.get(0).mEncodeWidth, r15.lowStreamConfigs.get(0).mEncodeHeight, r15.lowStreamConfigs.get(0).mCodeRate / 1000, r15.lowStreamConfigs.get(0).mFrameRate);
        goto L72
    L46:
        if (r11.size() <= 0) goto L54;
        int r16 = 0;
    L49:
        if (r16 >= r15.weakNetConfigs.size()) goto L55;
        ResolutionModifyConfig r17 = r15.weakNetConfigs.get(r16);
        if (checkWeakNetCfgParam(r17, r0) == false) goto L53;
        r10 = true;
    L53:
        this.weakNetConfigs.add(r17);
        r16 = r16 + 1;
        goto L49
    L41:
        r9 = "";
        goto L42
    L36:
        if (r6 != VideoEncoderType.SOFT_ENCODER_H265) goto L38;
    L5:
        if (UploadStreamStateParams.mDisableHardEncoder.get() == true) goto L33;
        if (this.enableAutoPreset != 1) goto L32;
        VideoEncoderType r18 = YYCodecRankReflector.Instance().getEncoderType();
        if (r18 == VideoEncoderType.DEFAULT) goto L32;
        int r19 = compareVideoEncoderType(r15.encodeType, r18);
        if (r19 <= 0) goto L15;
        float r20 = this.encodeBitrate;
        float r21 = this.h264h265CodeRateRatio;
        this.encodeBitrate = (int) (r20 * (r21 + 1.0f));
        this.encodeMaxBitrate = (int) (this.encodeMaxBitrate * (r21 + 1.0f));
        float r22 = this.encodeMinBitrate;
        float r23 = r21 + 1.0f;
    L14:
        this.encodeMinBitrate = (int) (r22 * r23);
        r10 = true;
    L18:
        this.encodeType = r18;
        if (r18 != VideoEncoderType.HARD_ENCODER_H264) goto L23;
        int r24 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    L21:
        this.codecid = r24;
        goto L43
    L23:
        if (r18 != VideoEncoderType.SOFT_ENCODER_X264) goto L26;
        this.codecid = 201;
        goto L43
    L26:
        if (r18 != VideoEncoderType.HARD_ENCODER_H265) goto L29;
    L27:
        this.codecid = 220;
        goto L43
    L29:
        if (r18 == VideoEncoderType.SOFT_ENCODER_H265) goto L27;
        r24 = r15.codecid;
        goto L21
    L15:
        if (r19 >= 0) goto L17;
        float r25 = this.encodeBitrate;
        float r26 = this.h264h265CodeRateRatio;
        this.encodeBitrate = (int) (r25 * (1.0f - r26));
        this.encodeMaxBitrate = (int) (this.encodeMaxBitrate * (1.0f - r26));
        r22 = this.encodeMinBitrate;
        r23 = 1.0f - r26;
        goto L14
    L17:
        r10 = false;
    L32:
        r10 = false;
        goto L43
    }

    public String toString() {
        String r0 = "previewCfg:" + this.captureResolutionWidth + "x" + this.captureResolutionHeight + "@" + this.captureFrameRate + "fps,encodeCfg:" + this.encodeResolutionWidth + "x" + this.encodeResolutionHeight + "@" + this.encodeFrameRate + "fps:" + this.encodeBitrate + "bps,min:" + this.encodeMinBitrate + "-max:" + this.encodeMaxBitrate + "," + this.encodeType + ",param:" + this.encoderParam + ",bFrameNum:" + this.bFrameNum + ",enableAutoPreset:" + this.enableAutoPreset + ",h264h265CodeRateRatio:" + this.h264h265CodeRateRatio + ",lowDelatency:" + this.bLowLatency + ",svc:" + this.bIsSVCEncode + ",web:" + this.bWebSdkCompatibility + ".. bCustomCfg:" + this.bCustomCfg + ",bCustomVideoCfg:" + this.bCustomVideoCfg + ",bWebSdkCompatibility:" + this.bWebSdkCompatibility + ",orientation:" + this.screenOrientation + ",dualStreamMode:" + this.bEnableLocalDualStreamMode + ",degradation:" + this.mDegradationStrategy + ",capture:" + this.mCameraCaptureStrategy + " .. weaknetCfg:";
        List<ResolutionModifyConfig> r3 = this.weakNetConfigs;
        if (r3 != null) goto L5;
    L11:
        r0 = r0 + "null";
    L12:
        String r1 = r0 + ",lowStream:";
        List<YMFLowStreamEncoderConfig> r2 = this.lowStreamConfigs;
        if (r2 == null) goto L22;
        if (r2.size() == 0) goto L22;
        Iterator<YMFLowStreamEncoderConfig> r4 = this.lowStreamConfigs.iterator();
    L19:
        if (r4.hasNext() == false) goto L25;
        r1 = r1 + "[" + r4.next().toString() + "]";
        goto L19
    L25:
        return r1;
    L22:
        return r1 + "null";
    L5:
        if (r3.size() == 0) goto L11;
        Iterator<ResolutionModifyConfig> r5 = this.weakNetConfigs.iterator();
    L9:
        if (r5.hasNext() == false) goto L12;
        ResolutionModifyConfig r7 = r5.next();
        r0 = r0 + "[" + r7.width + "x" + r7.height + "@" + r7.minFrameRate + "-" + r7.maxFrameRate + "：" + r7.minCodeRate + "-" + r7.maxCodeRate + "]";
        goto L9
    }
}
