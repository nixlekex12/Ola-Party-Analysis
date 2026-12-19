package com.yy.mediaframework.base;

import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.mediaframework.Constant;
import com.yy.mediaframework.inteligence.common.ResolutionModifyConfig;
import com.yy.mediaframework.utils.YMFLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class YMFCustomVideoUtil {
    private static byte[] SYNC_FLAG;
    public static YMFCustomVideoUtil mInstance;
    private HashMap<String, String> mArgoConfig;
    private int mEncodeId;
    private String mHardEncodeParams;
    public List<NetWorkCfg> mInitQualityConfigs;
    public List<NetWorkCfg> mInitSmoothlyConfigs;
    public List<YMFLowStreamEncoderConfig> mLowStreamConfigs;
    private int mLowStreamInitBitrate;
    private int mLowStreamInitFps;
    private int mLowStreamInitHeight;
    private int mLowStreamInitWidth;
    private String mSoftEncodeParams;
    public int mWeakNetConfigsIntervalSecs;
    private String mWeakNetHardEncodeParams;
    private String mWeakNetSoftEncodeParams;

    public static class NetWorkCfg {
        public int bitrate;
        public int fps;
        public long pixels;

        public NetWorkCfg() {
        }
    }

    static {
        SYNC_FLAG = new byte[1];
    }

    public YMFCustomVideoUtil() {
        this.mLowStreamConfigs = new ArrayList();
        this.mInitQualityConfigs = new ArrayList();
        this.mInitSmoothlyConfigs = new ArrayList();
        this.mEncodeId = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    }

    private void calcCameraCaptureRes(VideoPublisheParam r5) {
        r5.captureFrameRate = 30;
        if (r5.mCameraCaptureStrategy != Constant.CaptureStrategy.PerformanceMode.ordinal()) goto L6;
        r5.captureResolutionWidth = r5.encodeResolutionWidth;
        r5.captureResolutionHeight = r5.encodeResolutionHeight;
        r5.captureFrameRate = r5.encodeFrameRate;
        return;
    L6:
        if (r5.mCameraCaptureStrategy == Constant.CaptureStrategy.AutoMode.ordinal()) goto L8;
    L10:
        int r0 = 720;
        int r1 = 1280;
    L11:
        int r2 = r5.screenOrientation;
        if (r2 != 1) goto L14;
    L17:
        r5.captureResolutionWidth = r1;
        r5.captureResolutionHeight = r0;
        return;
    L14:
        if (r2 == 3) goto L17;
        r5.captureResolutionWidth = r0;
        r5.captureResolutionHeight = r1;
        return;
    L8:
        if ((r5.encodeResolutionWidth * r5.encodeResolutionHeight) > 307200) goto L10;
        r0 = 480;
        r1 = 640;
        goto L11
    }

    private void calcLowStreamParams(VideoPublisheParam r8) {
        int r0 = r8.encodeResolutionWidth;
        int r1 = r8.encodeResolutionHeight;
        if (r0 > r1) goto L5;
    L7:
        YMFLowStreamEncoderConfig r2 = new YMFLowStreamEncoderConfig();
        float r3 = (r8.encodeResolutionWidth * 1.0f) / r8.encodeResolutionHeight;
        r2.mConfigId = 1;
        r2.mEncoderId = 201;
        int r4 = this.mLowStreamInitHeight;
        r2.mEncodeWidth = (((int) (r4 * r3)) + 1) & (-2);
        r2.mEncodeHeight = r4;
    L8:
        r2.mFrameRate = this.mLowStreamInitFps;
        int r5 = this.mLowStreamInitBitrate;
        r2.mCodeRate = r5;
        r2.mMaxCodeRate = r5;
        r2.mMinCodeRate = r5;
        r2.mEncodeParam = "";
        r8.lowStreamConfigs.clear();
        r8.lowStreamConfigs.add(r2);
        return;
    L5:
        if (this.mLowStreamInitWidth <= 0) goto L7;
        float r6 = (r1 * 1.0f) / r0;
        r2 = new YMFLowStreamEncoderConfig();
        r2.mConfigId = 1;
        r2.mEncoderId = 201;
        int r7 = this.mLowStreamInitWidth;
        r2.mEncodeWidth = r7;
        r2.mEncodeHeight = (((int) (r7 * r6)) + 1) & (-2);
        goto L8
    }

    private void calcWeakNetConfigs(VideoPublisheParam r22) {
        if (r22.mDegradationStrategy != Constant.DegradationStrategy.Quality.ordinal()) goto L6;
        List<NetWorkCfg> r2 = this.mInitQualityConfigs;
    L9:
        if (r2 != null) goto L11;
    L53:
        YMFLog.warn(this, "YMFCustomVideoUtil", " calcWeakNetConfigs error list null");
        return;
    L11:
        if (r2.size() == 0) goto L53;
        VideoEncoderType r3 = r22.encodeType;
        int r4 = this.mLowStreamInitFps;
        int r5 = this.mLowStreamInitBitrate;
        r22.weakNetConfigsIntervalSecs = this.mWeakNetConfigsIntervalSecs;
        r22.weakNetConfigs.clear();
        Iterator<NetWorkCfg> r6 = r2.iterator();
        int r11 = r4;
        int r15 = r5;
    L15:
        if (r6.hasNext() == false) goto L47;
        NetWorkCfg r7 = r6.next();
        int r13 = (((int) Math.sqrt((r7.pixels * ((long) r22.encodeResolutionWidth)) / ((long) r22.encodeResolutionHeight))) + 1) & (-2);
        int r8 = r22.encodeResolutionHeight;
        int r9 = r22.encodeResolutionWidth;
        int r14 = (((int) ((r8 / r9) * r13)) + 1) & (-2);
        if (r7.bitrate >= r22.encodeBitrate) goto L47;
        if (r7.pixels >= (((long) r9) * ((long) r8))) goto L47;
        if (r22.mDegradationStrategy != Constant.DegradationStrategy.Quality.ordinal()) goto L32;
        VideoEncoderType r10 = VideoEncoderType.HARD_ENCODER_H265;
        if (r3 != r10) goto L25;
        List<ResolutionModifyConfig> r12 = r22.weakNetConfigs;
        int r16 = r7.bitrate;
        int r17 = r7.fps;
        ResolutionModifyConfig r18 = new ResolutionModifyConfig(r13, r14, r15, r16, r17, r17, r10, this.mWeakNetHardEncodeParams);
    L35:
        r12.add(r18);
    L45:
        r11 = r7.fps;
        r15 = r7.bitrate;
        goto L15
    L25:
        VideoEncoderType r19 = r22.encodeType;
        VideoEncoderType r20 = VideoEncoderType.SOFT_ENCODER_X264;
        if (r19 != r20) goto L28;
    L31:
        List<ResolutionModifyConfig> r21 = r22.weakNetConfigs;
        int r23 = r7.bitrate;
        int r24 = r7.fps;
        ResolutionModifyConfig r25 = new ResolutionModifyConfig(r13, r14, r15, r23, r24, r24, r20, this.mWeakNetSoftEncodeParams);
    L44:
        r21.add(r25);
        goto L45
    L28:
        if (r15 == this.mLowStreamInitBitrate) goto L31;
        List<ResolutionModifyConfig> r26 = r22.weakNetConfigs;
        int r27 = r7.bitrate;
        int r28 = r7.fps;
        ResolutionModifyConfig r29 = new ResolutionModifyConfig(r13, r14, r15, r27, r28, r28, VideoEncoderType.HARD_ENCODER_H264, this.mWeakNetHardEncodeParams);
    L42:
        r26.add(r29);
        goto L45
    L32:
        VideoEncoderType r30 = VideoEncoderType.HARD_ENCODER_H265;
        if (r3 != r30) goto L36;
        r12 = r22.weakNetConfigs;
        r18 = new ResolutionModifyConfig(r13, r14, r15, r7.bitrate, r7.fps, r22.encodeFrameRate, r30, this.mWeakNetHardEncodeParams);
        goto L35
    L36:
        VideoEncoderType r31 = r22.encodeType;
        VideoEncoderType r32 = VideoEncoderType.SOFT_ENCODER_X264;
        if (r31 != r32) goto L39;
    L43:
        r21 = r22.weakNetConfigs;
        r25 = new ResolutionModifyConfig(r13, r14, r15, r7.bitrate, r7.fps, r22.encodeFrameRate, r32, this.mWeakNetSoftEncodeParams);
        goto L44
    L39:
        if (r15 == this.mLowStreamInitBitrate) goto L43;
        r26 = r22.weakNetConfigs;
        r29 = new ResolutionModifyConfig(r13, r14, r15, r7.bitrate, r7.fps, r22.encodeFrameRate, VideoEncoderType.HARD_ENCODER_H264, this.mWeakNetHardEncodeParams);
    L47:
        List<ResolutionModifyConfig> r33 = r22.weakNetConfigs;
        int r34 = r22.encodeResolutionWidth;
        int r35 = r22.encodeResolutionHeight;
        int r110 = r22.encodeBitrate;
        int r36 = r22.encodeFrameRate;
        VideoEncoderType r111 = r22.encodeType;
        if (r111 != VideoEncoderType.SOFT_ENCODER_X264) goto L50;
        String r1 = this.mWeakNetSoftEncodeParams;
    L51:
        r33.add(new ResolutionModifyConfig(r34, r35, r15, r110, r11, r36, r111, r1));
        return;
    L50:
        r1 = this.mWeakNetHardEncodeParams;
        goto L51
    L6:
        if (r22.mDegradationStrategy != Constant.DegradationStrategy.Smoothly.ordinal()) goto L8;
        r2 = this.mInitSmoothlyConfigs;
        goto L9
    L8:
        r2 = null;
        goto L9
    }

    public static YMFCustomVideoUtil getmInstance() {
        if (mInstance != null) goto L15;
        byte[] r0 = SYNC_FLAG;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (mInstance != null) goto L9;
        mInstance = new YMFCustomVideoUtil();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return mInstance;
    }

    public synchronized void getEncodedVideoConfig(VideoPublisheParam r4) {
        monitor-enter(this);
        if (r4 != null) goto L49;
    L45:
        monitor-exit(this);
        return;
    L49:
    L42:
        th = move-exception;
        throw th;
    L5:
        if (r4.mCameraCaptureStrategy == (-1)) goto L45;
        if (r4.mDegradationStrategy == (-1)) goto L45;
        int r1 = r4.codecid;     // Catch: Exception -> L31 Throwable -> L42
        if (r1 != 220) goto L13;
    L16:
        String r2 = this.mHardEncodeParams;     // Catch: Exception -> L31 Throwable -> L42
    L17:
        r4.encoderParam = r2;     // Catch: Exception -> L31 Throwable -> L42
        calcCameraCaptureRes(r4);     // Catch: Exception -> L31 Throwable -> L42
        if (r4.encodeResolutionHeight > this.mLowStreamInitHeight) goto L20;
    L22:
        r4.weakNetConfigs.clear();     // Catch: Exception -> L31 Throwable -> L42
        r4.bEnableLocalDualStreamMode = false;     // Catch: Exception -> L31 Throwable -> L42
        r4.lowStreamConfigs.clear();     // Catch: Exception -> L31 Throwable -> L42
    L24:
        if (r4.encodeResolutionWidth <= 160) goto L28;
        if (r4.encodeResolutionHeight <= 160) goto L28;
    L40:
        monitor-exit(this);
        return;
    L28:
        if (r4.encodeType != VideoEncoderType.HARD_ENCODER_H264) goto L40;
        r4.encodeType = VideoEncoderType.SOFT_ENCODER_X264;     // Catch: Exception -> L31 Throwable -> L42
        r4.encoderParam = "";     // Catch: Exception -> L31 Throwable -> L42
    L20:
        if (r4.encodeResolutionWidth <= this.mLowStreamInitWidth) goto L22;
        calcLowStreamParams(r4);     // Catch: Exception -> L31 Throwable -> L42
        calcWeakNetConfigs(r4);     // Catch: Exception -> L31 Throwable -> L42
        goto L24
    L13:
        if (r1 == 200) goto L16;
        r2 = this.mSoftEncodeParams;     // Catch: Exception -> L31 Throwable -> L42
    L31:
        e = move-exception;
        r4.captureResolutionWidth = 720;     // Catch: Throwable -> L42
        r4.captureResolutionHeight = 1280;     // Catch: Throwable -> L42
        r4.captureFrameRate = r4.encodeFrameRate;     // Catch: Throwable -> L42
        List<ResolutionModifyConfig> r3 = r4.weakNetConfigs;     // Catch: Throwable -> L42
        if (r3 == null) goto L36;
        r3.clear();     // Catch: Throwable -> L42
    L36:
        List<YMFLowStreamEncoderConfig> r5 = r4.lowStreamConfigs;     // Catch: Throwable -> L42
        if (r5 == null) goto L39;
        r5.clear();     // Catch: Throwable -> L42
    L39:
        r4.bEnableLocalDualStreamMode = false;     // Catch: Throwable -> L42
        YMFLog.error(this, "YMFCustomVideoUtil", " getEncodedVideoConfig " + e.toString());     // Catch: Throwable -> L42
        goto L40
    }

    public YMFLowStreamEncoderConfig getLowVideoStreamConfig(int r7, int r8) {
        YMFLowStreamEncoderConfig r0 = new YMFLowStreamEncoderConfig();
        if (r7 <= r8) goto L9;
        if (r7 <= 0) goto L9;
        if (r8 <= 0) goto L9;
        int r5 = this.mLowStreamInitWidth;
        if (r5 <= 0) goto L9;
        r0.mConfigId = 1;
        r0.mEncoderId = 201;
        r0.mEncodeWidth = r5;
        r0.mEncodeHeight = (((int) (r5 * ((r8 * 1.0f) / r7))) + 1) & (-2);
    L12:
        r0.mFrameRate = this.mLowStreamInitFps;
        int r9 = this.mLowStreamInitBitrate;
        r0.mCodeRate = r9;
        r0.mMaxCodeRate = r9;
        r0.mMinCodeRate = r9;
        r0.mEncodeParam = "";
    L13:
        YMFLog.info(null, "YMFCustomVideoUtil", r0.toString());
        return r0;
    L9:
        if (r7 <= 0) goto L13;
        if (r8 <= 0) goto L13;
        float r10 = (r7 * 1.0f) / r8;
        r0.mConfigId = 1;
        r0.mEncoderId = 201;
        int r11 = this.mLowStreamInitHeight;
        r0.mEncodeWidth = (((int) (r11 * r10)) + 1) & (-2);
        r0.mEncodeHeight = r11;
        goto L12
    }

    public synchronized void setCustomVideoConfig(HashMap<String, String> r13) {
        monitor-enter(this);
        this.mArgoConfig = r13;     // Catch: Throwable -> L73 Exception -> L75
        StringBuilder r1 = new StringBuilder();     // Catch: Throwable -> L73 Exception -> L75
        r1.append(" ");     // Catch: Throwable -> L73 Exception -> L75
        HashMap<String, String> r2 = this.mArgoConfig;     // Catch: Throwable -> L73 Exception -> L75
        if (r2 != null) goto L6;
        String r3 = " null";
    L7:
        r1.append(r3);     // Catch: Throwable -> L73 Exception -> L75
        YMFLog.info(this, "YMFCustomVideoUtil", r1.toString());     // Catch: Throwable -> L73 Exception -> L75
        if (r13.get("lowStreamInitWidth") == null) goto L10;
        String r0 = r13.get("lowStreamInitWidth");     // Catch: Throwable -> L73 Exception -> L75
    L11:
        this.mLowStreamInitWidth = Integer.parseInt(r0);     // Catch: Throwable -> L73 Exception -> L75
        if (r13.get("lowStreamInitHeight") == null) goto L14;
        String r4 = r13.get("lowStreamInitHeight");     // Catch: Throwable -> L73 Exception -> L75
    L15:
        this.mLowStreamInitHeight = Integer.parseInt(r4);     // Catch: Throwable -> L73 Exception -> L75
        if (r13.get("lowStreamInitFps") == null) goto L18;
        String r5 = r13.get("lowStreamInitFps");     // Catch: Throwable -> L73 Exception -> L75
    L19:
        this.mLowStreamInitFps = Integer.parseInt(r5);     // Catch: Throwable -> L73 Exception -> L75
        if (r13.get("lowStreamInitBitrate") == null) goto L22;
        String r6 = r13.get("lowStreamInitBitrate");     // Catch: Throwable -> L73 Exception -> L75
    L23:
        this.mLowStreamInitBitrate = Integer.parseInt(r6);     // Catch: Throwable -> L73 Exception -> L75
        if (r13.get("softParam") == null) goto L26;
        String r7 = r13.get("softParam");     // Catch: Throwable -> L73 Exception -> L75
    L27:
        this.mSoftEncodeParams = r7;     // Catch: Throwable -> L73 Exception -> L75
        if (r13.get("hardParam") == null) goto L30;
        String r8 = r13.get("hardParam");     // Catch: Throwable -> L73 Exception -> L75
    L31:
        this.mHardEncodeParams = r8;     // Catch: Throwable -> L73 Exception -> L75
        if (r13.get("encodeId") == null) goto L34;
        String r9 = r13.get("encodeId");     // Catch: Throwable -> L73 Exception -> L75
    L35:
        this.mEncodeId = Integer.parseInt(r9);     // Catch: Throwable -> L73 Exception -> L75
        if (r13.get("weakNetSoftParam") == null) goto L38;
        String r10 = r13.get("weakNetSoftParam");     // Catch: Throwable -> L73 Exception -> L75
    L39:
        this.mWeakNetSoftEncodeParams = r10;     // Catch: Throwable -> L73 Exception -> L75
        if (r13.get("weakNetHardParam") == null) goto L42;
        String r11 = r13.get("weakNetHardParam");     // Catch: Throwable -> L73 Exception -> L75
    L43:
        this.mWeakNetHardEncodeParams = r11;     // Catch: Throwable -> L73 Exception -> L75
        if (r13.get("weakNetConfigsIntervalSecs") == null) goto L46;
        String r12 = r13.get("weakNetConfigsIntervalSecs");     // Catch: Throwable -> L73 Exception -> L75
    L47:
        this.mWeakNetConfigsIntervalSecs = Integer.parseInt(r12);     // Catch: Throwable -> L73 Exception -> L75
        if (r13.get("weakNetQuality") == null) goto L50;
        String r14 = r13.get("weakNetQuality");     // Catch: Throwable -> L73 Exception -> L75
    L51:
        String[] r15 = r14.split(",");     // Catch: Throwable -> L73 Exception -> L75
        if (r15.length <= 0) goto L61;
        this.mInitQualityConfigs.clear();     // Catch: Throwable -> L73 Exception -> L75
        int r16 = r15.length;     // Catch: Throwable -> L73 Exception -> L75
        int r17 = 0;
    L54:
        if (r17 >= r16) goto L61;
        String r18 = r15[r17];     // Catch: Throwable -> L73 Exception -> L75
        String[] r19 = r18.split("[x|@]");     // Catch: Throwable -> L73 Exception -> L75
        if (r19.length != 3) goto L58;
        NetWorkCfg r20 = new NetWorkCfg();     // Catch: Throwable -> L73 Exception -> L75
        r20.pixels = Long.parseLong(r19[0]);     // Catch: Throwable -> L73 Exception -> L75
        r20.fps = Integer.parseInt(r19[1]);     // Catch: Throwable -> L73 Exception -> L75
        r20.bitrate = Integer.parseInt(r19[2]);     // Catch: Throwable -> L73 Exception -> L75
        this.mInitQualityConfigs.add(r20);     // Catch: Throwable -> L73 Exception -> L75
    L59:
        r17 = r17 + 1;     // Catch: Throwable -> L73 Exception -> L75
        goto L54
    L58:
        YMFLog.error(this, "YMFCustomVideoUtil", " weakNetQuality error " + r14 + " in " + r18);     // Catch: Throwable -> L73 Exception -> L75
    L61:
        if (r13.get("weakNetSmoothly") == null) goto L63;
        String r110 = r13.get("weakNetSmoothly");     // Catch: Throwable -> L73 Exception -> L75
    L64:
        String[] r111 = r110.split(",");     // Catch: Throwable -> L73 Exception -> L75
        if (r111.length <= 0) goto L77;
        this.mInitSmoothlyConfigs.clear();     // Catch: Throwable -> L73 Exception -> L75
        int r21 = r111.length;     // Catch: Throwable -> L73 Exception -> L75
        int r22 = 0;
    L67:
        if (r22 >= r21) goto L77;
        String r23 = r111[r22];     // Catch: Throwable -> L73 Exception -> L75
        String[] r24 = r23.split("[x|@]");     // Catch: Throwable -> L73 Exception -> L75
        if (r24.length != 3) goto L71;
        NetWorkCfg r25 = new NetWorkCfg();     // Catch: Throwable -> L73 Exception -> L75
        r25.pixels = Long.parseLong(r24[0]);     // Catch: Throwable -> L73 Exception -> L75
        r25.fps = Integer.parseInt(r24[1]);     // Catch: Throwable -> L73 Exception -> L75
        r25.bitrate = Integer.parseInt(r24[2]);     // Catch: Throwable -> L73 Exception -> L75
        this.mInitSmoothlyConfigs.add(r25);     // Catch: Throwable -> L73 Exception -> L75
    L72:
        r22 = r22 + 1;
        goto L67
    L71:
        YMFLog.error(this, "YMFCustomVideoUtil", " weakNetSmoothly error " + r14 + " in " + r23);     // Catch: Throwable -> L73 Exception -> L75
        goto L72
    L77:
        monitor-exit(this);
        return;
    L63:
        r110 = "103680x10@100000,235520x10@400000,522240x10@800000,921600x10@1200000";
        goto L64
    L50:
        r14 = "103680x5@100000,235520x5@200000,522240x5@300000,921600x5@400000";
        goto L51
    L46:
        r12 = "5";
        goto L47
    L42:
        r11 = "";
        goto L43
    L38:
        r10 = "";
        goto L39
    L34:
        r9 = "200";
        goto L35
    L30:
        r8 = "";
        goto L31
    L26:
        r7 = "";
        goto L27
    L22:
        r6 = "80";
        goto L23
    L18:
        r5 = "5";
        goto L19
    L14:
        r4 = "256";
        goto L15
    L10:
        r0 = "256";
        goto L11
    L6:
        r3 = r2.toString();     // Catch: Throwable -> L73 Exception -> L75
    L75:
        e = move-exception;
        YMFLog.error(this, "YMFCustomVideoUtil", " setCustomVideoConfig " + this.mArgoConfig + " error " + e.toString());     // Catch: Throwable -> L73
    L73:
        th = move-exception;
        throw th;
    }

    public void setEncodedVideoConfig(VideoPublisheParam r3) {
        this.mLowStreamConfigs.clear();
        this.mLowStreamConfigs.addAll(r3.lowStreamConfigs);
        this.mWeakNetConfigsIntervalSecs = r3.weakNetConfigsIntervalSecs;
        this.mEncodeId = r3.codecid;
    }
}
