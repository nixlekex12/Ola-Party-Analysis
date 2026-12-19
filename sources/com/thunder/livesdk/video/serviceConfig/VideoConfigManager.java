package com.thunder.livesdk.video.serviceConfig;

import com.thunder.livesdk.ThunderPublishVideoConfig;
import com.thunder.livesdk.f;
import com.thunder.livesdk.helper.ThunderNative;
import com.thunder.livesdk.log.ThunderLog;
import com.yy.mediaframework.CameraPreviewConfig;
import com.yy.mediaframework.YYVideoCodec;
import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.base.VideoEncoderType;
import com.yy.mediaframework.inteligence.common.ResolutionModifyConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class VideoConfigManager {
    private int mCurMultiLianMaiUsers;
    private VideoLiveConfig mCurrentConfig;
    private int mCurrentVideoLevel;
    public boolean mDisableHardDecode;
    public boolean mDisableHardEncode;
    private boolean mPreviewShareCtx;
    private boolean mUseClear;
    private HashMap<Integer, VideoLiveConfig> mVideoConfigsList;

    /* JADX INFO: renamed from: com.thunder.livesdk.video.serviceConfig.VideoConfigManager$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class SingletonHolder {
        private static final VideoConfigManager INSTANCE = null;

        static {
            INSTANCE = new VideoConfigManager(null);
        }

        private SingletonHolder() {
        }

        static /* synthetic */ VideoConfigManager access$100() {
            return INSTANCE;
        }
    }

    private VideoConfigManager() {
        this.mCurrentVideoLevel = -1;
        this.mPreviewShareCtx = true;
        this.mVideoConfigsList = new HashMap();
        this.mCurMultiLianMaiUsers = 0;
    }

    /* synthetic */ VideoConfigManager(AnonymousClass1 r1) {
        this();
    }

    private VideoEncoderType convertEncodeIdToType(int r2) {
        if (r2 != 200) goto L7;
        return VideoEncoderType.HARD_ENCODER_H264;
    L7:
        if (r2 != 201) goto L11;
        return VideoEncoderType.SOFT_ENCODER_X264;
    L11:
        if (r2 != 220) goto L15;
        return VideoEncoderType.HARD_ENCODER_H265;
    L15:
        if (r2 != 221) goto L19;
        return VideoEncoderType.SOFT_ENCODER_H265;
    L19:
        return VideoEncoderType.SOFT_ENCODER_X264;
    }

    private int convertPlayType(int r2) {
        if (r2 == 0) goto L13;
        if (r2 != 1) goto L6;
        return 1;
    L6:
        if (r2 != 2) goto L8;
        return 5;
    L8:
        if (r2 != 3) goto L18;
        return 7;
    L18:
        return r2;
    L13:
        return 0;
    }

    public static int getAppCpuSupportMode() {
        return ThunderNative.getAppCpuSupportMode();
    }

    private VideoLiveConfig getVideoLiveConfigByPlayType(int r2) {
        monitor-enter(this);
        VideoLiveConfig r3 = this.mVideoConfigsList.get(Integer.valueOf(r2));     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public static VideoConfigManager instance() {
        return SingletonHolder.access$100();
    }

    public boolean checkLowDelayByType(int r3) {
        if (r3 != 1) goto L5;
    L11:
        return true;
    L5:
        if (r3 == 3) goto L11;
        if (r3 == 7) goto L11;
        return false;
    }

    public boolean checkMultiLianMaiModeByType(int r2) {
        if (r2 != 7) goto L6;
        return true;
    L6:
        return false;
    }

    public void disableHardDecode(Boolean r2) {
        this.mDisableHardDecode = r2.booleanValue();
        if (ThunderLog.isInfoValid() == false) goto L6;
        ThunderLog.info("cfg_VideoConfigManage", "disableHardDecode " + this.mDisableHardEncode);
        return;
    }

    public void disableHardEncode(Boolean r2) {
        this.mDisableHardEncode = r2.booleanValue();
        if (ThunderLog.isInfoValid() == false) goto L6;
        ThunderLog.info("cfg_VideoConfigManage", "disableHardEncode " + this.mDisableHardEncode);
        return;
    }

    public boolean getAbroadNetWorkStrategy() {
        if (ThunderNative.getAbroadNetWorkStrategy() != 0) goto L5;
        return false;
    L5:
        return true;
    }

    public CameraPreviewConfig getCameraPreviewConfigByType(int r9, int r10) {
        CameraPreviewConfig r0 = new CameraPreviewConfig();
        VideoLiveConfig r1 = getVideoLiveConfigByPlayType(r9);
        if (r1 != null) goto L6;
        ThunderLog.error("cfg_VideoConfigManage", " getCameraPreviewConfigByType failed, return default!");
        return r0;
    L6:
        int r3 = 0;
    L8:
        if (r3 >= r1.resolutions.size()) goto L31;
        VideoLiveConfig.ResolutionInfo r4 = r1.resolutions.get(r3);
        int r5 = r4.key;
        if (r5 == r10) goto L17;
        if (r10 != (-1)) goto L16;
        if (r4.isDefault == 1) goto L17;
    L16:
        r3 = r3 + 1;
    L17:
        int r6 = r4.previewFrameRate;
        if (r6 > 0) goto L21;
        r6 = r0.mCaptureFrameRate;
    L21:
        r0.mCaptureFrameRate = r6;
        int r7 = r4.previewWidth;
        if (r7 > 0) goto L25;
        r7 = r0.mCaptureResolutionWidth;
    L25:
        r0.mCaptureResolutionWidth = r7;
        int r8 = r4.previewHeight;
        if (r8 > 0) goto L29;
        r8 = r0.mCaptureResolutionHeight;
    L29:
        r0.mCaptureResolutionHeight = r8;
        this.mCurrentConfig = r1;
        this.mCurrentVideoLevel = r5;
    L31:
        if (ThunderLog.isInfoValid() == false) goto L33;
        ThunderLog.info("cfg_VideoConfigManage", "getCameraPreviewConfigByType playtype:" + r9 + " mode:" + r10 + "->" + r0.toString());
    L33:
        return r0;
    }

    public int getCurrentBeautifyLevel() {
        return ThunderNative.getBeautifyLevel();
    }

    public int getCurrentIntervalSecs() {
        VideoLiveConfig r0 = this.mCurrentConfig;
        if (r0 != null) goto L7;
        return 10;
    L7:
        return r0.intervalSecs;
    }

    public List<ResolutionModifyConfig> getCurrentModifyConfig() {
        ArrayList r2 = null;
        if (this.mCurrentConfig != null) goto L5;
        return null;
    L5:
        int r3 = 0;
    L7:
        if (r3 >= this.mCurrentConfig.resolutions.size()) goto L15;
        VideoLiveConfig.ResolutionInfo r4 = this.mCurrentConfig.resolutions.get(r3);
        if (r4.key != this.mCurrentVideoLevel) goto L14;
        r2 = new ArrayList(r4.modifyConfig.size());
        int r5 = 0;
    L12:
        if (r5 >= r4.modifyConfig.size()) goto L14;
        VideoLiveConfig.ModifyInfo r6 = r4.modifyConfig.get(r5);
        r2.add(new ResolutionModifyConfig(r6.width, r6.height, r6.minCodeRate * 1000, r6.maxCodeRate * 1000, r6.minFrameRate, r6.maxFrameRate, convertEncodeIdToType(r6.encode_id), r6.encode_param));
        r5 = r5 + 1;
    L14:
        r3 = r3 + 1;
        goto L7
    L15:
        return r2;
    }

    public f getCurrentPublishInfo() {
        f r0 = new f();
        VideoLiveConfig r1 = this.mCurrentConfig;
        if (r1 != null) goto L5;
        return r0;
    L5:
        r0.h = r1.playType;
        r0.g = this.mCurrentVideoLevel;
        int r2 = 0;
    L7:
        if (r2 >= this.mCurrentConfig.resolutions.size()) goto L24;
        VideoLiveConfig.ResolutionInfo r3 = this.mCurrentConfig.resolutions.get(r2);
        if (r3.key == this.mCurrentVideoLevel) goto L10;
        r2 = r2 + 1;
        goto L7
    L10:
        int r4 = r3.encode_id;
        if (r4 != 200) goto L16;
        if (this.mDisableHardEncode == true) goto L16;
        r0.f = true;
    L21:
        r0.e = 1;
    L22:
        r0.b = r3.currate;
        r0.a = r3.frameRate;
        r0.d = r3.height;
        r0.c = r3.width;
    L16:
        if (r4 == 220) goto L18;
    L20:
        r0.f = false;
        goto L21
    L18:
        if (this.mDisableHardEncode == true) goto L20;
        r0.f = true;
        r0.e = 2;
    L24:
        return r0;
    }

    public ThunderPublishVideoConfig getCurrentVideoConfig() {
        ThunderPublishVideoConfig r0 = new ThunderPublishVideoConfig();
        VideoLiveConfig r1 = this.mCurrentConfig;
        if (r1 != null) goto L5;
        return r0;
    L5:
        r0.playType = r1.playType;
        r0.mode = this.mCurrentVideoLevel;
        int r2 = 0;
    L7:
        if (r2 >= this.mCurrentConfig.resolutions.size()) goto L24;
        VideoLiveConfig.ResolutionInfo r3 = this.mCurrentConfig.resolutions.get(r2);
        if (r3.key == this.mCurrentVideoLevel) goto L10;
        r2 = r2 + 1;
        goto L7
    L10:
        int r4 = r3.encode_id;
        if (r4 != 200) goto L16;
        if (this.mDisableHardEncode == true) goto L16;
        r0.hardwareEncoder = true;
    L21:
        r0.encodeType = 1;
    L22:
        r0.encodeBitrate = r3.currate;
        r0.encodeFrameRate = r3.frameRate;
        r0.encodeResolutionHeight = r3.height;
        r0.encodeResolutionWidth = r3.width;
    L16:
        if (r4 == 220) goto L18;
    L20:
        r0.hardwareEncoder = false;
        goto L21
    L18:
        if (this.mDisableHardEncode == true) goto L20;
        r0.hardwareEncoder = true;
        r0.encodeType = 2;
    L24:
        return r0;
    }

    public int getCurrentVideoLevel() {
        return this.mCurrentVideoLevel;
    }

    public VideoLiveConfig getCurrentVideoLiveConfig() {
        return this.mCurrentConfig;
    }

    public int getDefaultPublishVideoMode(int r7) {
        VideoLiveConfig r8 = getVideoLiveConfigByPlayType(r7);
        int r1 = -1;
        if (r8 != null) goto L6;
        ThunderLog.warn("cfg_VideoConfigManage", " getDefaultPublishVideoMode configs == null ");
        return -1;
    L6:
        int r2 = 0;
    L8:
        if (r2 >= r8.resolutions.size()) goto L14;
        VideoLiveConfig.ResolutionInfo r3 = r8.resolutions.get(r2);
        if (r3.isDefault == 1) goto L11;
        r2 = r2 + 1;
        goto L8
    L11:
        r1 = r3.key;
    L14:
        if (ThunderLog.isInfoValid() == false) goto L16;
        ThunderLog.info("cfg_VideoConfigManage", " getDefaultPublishVideoMode mode " + r1);
    L16:
        return r1;
    }

    public HashMap<Integer, String> getModeListByPlayType(int r9) {
        HashMap<Integer, String> r0 = new HashMap();
        VideoLiveConfig r1 = getVideoLiveConfigByPlayType(r9);
        if (r1 != null) goto L6;
        ThunderLog.error("cfg_VideoConfigManage", "getModeListByPlayType  config null");
        r0.put(Integer.valueOf(r9), String.valueOf(2));
        return r0;
    L6:
        int r3 = 0;
        String r4 = "";
    L8:
        if (r3 >= r1.resolutions.size()) goto L11;
        VideoLiveConfig.ResolutionInfo r5 = r1.resolutions.get(r3);
        r0.put(Integer.valueOf(r5.key), r5.description);
        r4 = r4 + r5.key + ":" + r5.description;
        r3 = r3 + 1;
        goto L8
    L11:
        if (ThunderLog.isInfoValid() == false) goto L13;
        ThunderLog.info("cfg_VideoConfigManage", "getModeListByPlayType " + r9 + " :" + r4);
    L13:
        return r0;
    }

    public int getPlayViewTypeFromStream(int r6) {
        int r2 = 0;
        if (this.mDisableHardDecode == false) goto L9;
        if (ThunderLog.isInfoValid() == false) goto L7;
        ThunderLog.info("cfg_VideoConfigManage", " getPlayViewTypeFromStream soft decoder ");
    L7:
        return 0;
    L9:
        if (r6 != 2) goto L17;
        int r4 = ThunderNative.getH265SupportMode();
        if (r4 != 2) goto L14;
    L20:
        r2 = 1;
    L25:
        if (ThunderLog.isInfoValid() == false) goto L27;
        ThunderLog.info("cfg_VideoConfigManage", " getPlayViewTypeFromStream decodeType :" + r2 + " streamType " + r6);
    L27:
        return r2;
    L14:
        if (ThunderLog.isInfoValid() == false) goto L25;
        String r0 = " getPlayViewTypeFromStream  h265 mode " + r4;
    L16:
        ThunderLog.info("cfg_VideoConfigManage", r0);
        goto L25
    L17:
        if (r6 != 1) goto L25;
        int r1 = ThunderNative.getH264SupportMode();
        if (r1 == 1) goto L20;
        if (ThunderLog.isInfoValid() == false) goto L25;
        r0 = " getPlayViewTypeFromStream  h264 mode " + r1;
        goto L16
    }

    public boolean getPreviewShareCtxSupport() {
        return this.mPreviewShareCtx;
    }

    public ThunderPublishVideoConfig getRemoteVideoConfig(int r10, int r11) {
        ThunderPublishVideoConfig r0 = new ThunderPublishVideoConfig();
        r0.playType = r10;
        r0.mode = r11;
        r0.encodeBitrate = 1200;
        r0.encodeFrameRate = 24;
        r0.encodeResolutionWidth = 544;
        r0.encodeResolutionHeight = 960;
        VideoLiveConfig r1 = getVideoLiveConfigByPlayType(r10);
        if (r1 != null) goto L6;
        return r0;
    L6:
        if (r10 == 7) goto L8;
    L31:
        int r12 = 0;
    L33:
        if (r12 >= r1.resolutions.size()) goto L54;
        VideoLiveConfig.ResolutionInfo r2 = r1.resolutions.get(r12);
        if (r2.key == r11) goto L42;
        if (r11 != (-1)) goto L41;
        if (r2.isDefault == 1) goto L42;
    L41:
        r12 = r12 + 1;
    L42:
        int r13 = r2.encode_id;
        if (r13 == 200) goto L45;
    L47:
        if (r13 == 220) goto L49;
    L51:
        r0.hardwareEncoder = false;
    L52:
        r0.encodeType = 1;
    L53:
        r0.encodeBitrate = r2.currate;
        r0.encodeMaxBitrate = r2.maxrate;
        r0.encodeFrameRate = r2.frameRate;
        r0.encodeResolutionHeight = r2.height;
        int r14 = r2.width;
    L29:
        r0.encodeResolutionWidth = r14;
        goto L54
    L49:
        if (this.mDisableHardEncode == true) goto L51;
        r0.hardwareEncoder = true;
        r0.encodeType = 2;
        goto L53
    L45:
        if (this.mDisableHardEncode == true) goto L47;
        r0.hardwareEncoder = true;
    L54:
        return r0;
    L8:
        if (this.mCurMultiLianMaiUsers == 0) goto L31;
        int r15 = 0;
    L12:
        if (r15 >= r1.resolutions.size()) goto L54;
        VideoLiveConfig.ResolutionInfo r16 = r1.resolutions.get(r15);
        int r3 = r16.minUsers;
        int r8 = this.mCurMultiLianMaiUsers;
        if (r3 > r8) goto L30;
        if (r16.maxUsers < r8) goto L30;
        int r17 = r16.encode_id;
        if (r17 == 200) goto L20;
    L22:
        if (r17 == 220) goto L24;
    L26:
        r0.hardwareEncoder = false;
    L27:
        r0.encodeType = 1;
    L28:
        r0.encodeBitrate = r16.currate;
        r0.encodeMaxBitrate = r16.maxrate;
        r0.encodeFrameRate = r16.frameRate;
        r0.encodeResolutionHeight = r16.height;
        r14 = r16.width;
        goto L29
    L24:
        if (this.mDisableHardEncode == true) goto L26;
        r0.hardwareEncoder = true;
        r0.encodeType = 2;
        goto L28
    L20:
        if (this.mDisableHardEncode == true) goto L22;
        r0.hardwareEncoder = true;
    L30:
        r15 = r15 + 1;
        goto L12
    }

    public boolean getUseClear() {
        return this.mUseClear;
    }

    public VideoEncoderConfig getVideoEncodeConfigByType(int r8, int r9) {
        VideoEncoderConfig r0 = new VideoEncoderConfig();
        VideoLiveConfig r1 = getVideoLiveConfigByPlayType(r8);
        if (r1 != null) goto L6;
        ThunderLog.warn("cfg_VideoConfigManage", " getVideoEncodeConfigByType failed, return default!");
        return r0;
    L6:
        int r4 = 0;
        if (r8 != 7) goto L36;
        if (this.mCurMultiLianMaiUsers == 0) goto L36;
    L12:
        if (r4 >= r1.resolutions.size()) goto L61;
        VideoLiveConfig.ResolutionInfo r3 = r1.resolutions.get(r4);
        int r5 = this.mCurMultiLianMaiUsers;
        if (r5 < r3.minUsers) goto L34;
        if (r5 > r3.maxUsers) goto L34;
        int r6 = r3.width;
        if (r6 > 0) goto L21;
        r6 = r0.mEncodeWidth;
    L21:
        r0.mEncodeWidth = r6;
        int r7 = r3.height;
        if (r7 > 0) goto L25;
        r7 = r0.mEncodeHeight;
    L25:
        r0.mEncodeHeight = r7;
        int r10 = r3.currate;
        if (r10 <= 0) goto L28;
        int r11 = r10 * 1000;
    L29:
        r0.mBitRate = r11;
        r0.mEncodeType = convertEncodeIdToType(r3.encode_id);
        r0.mEncodeParameter = r3.encode_param;
        r0.mMaxBitRate = r3.maxrate * 1000;
        int r12 = r3.frameRate;
        if (r12 > 0) goto L33;
    L32:
        r12 = r0.mFrameRate;
    L33:
        r0.mFrameRate = r12;
        this.mCurrentConfig = r1;
        this.mCurrentVideoLevel = r3.key;
        goto L61
    L28:
        r11 = r0.mBitRate;
    L34:
        r4 = r4 + 1;
    L61:
        if (this.mDisableHardEncode == false) goto L69;
        VideoEncoderType r2 = r0.mEncodeType;
        if (r2 != VideoEncoderType.HARD_ENCODER_H264) goto L66;
    L64:
        r0.mEncodeType = VideoEncoderType.SOFT_ENCODER_X264;
        r0.mEncodeParameter = "";
        goto L69
    L66:
        if (r2 == VideoEncoderType.HARD_ENCODER_H265) goto L64;
    L69:
        if (ThunderLog.isInfoValid() == false) goto L71;
        ThunderLog.info("cfg_VideoConfigManage", "getVideoEncodeConfigByType :" + r8 + " mode:" + r9 + "->" + r0.toString());
    L71:
        return r0;
    L36:
        if (r4 >= r1.resolutions.size()) goto L61;
        r3 = r1.resolutions.get(r4);
        if (r3.key == r9) goto L45;
        if (r9 != (-1)) goto L44;
        if (r3.isDefault == 1) goto L45;
    L44:
        r4 = r4 + 1;
    L45:
        int r13 = r3.width;
        if (r13 > 0) goto L49;
        r13 = r0.mEncodeWidth;
    L49:
        r0.mEncodeWidth = r13;
        int r14 = r3.height;
        if (r14 > 0) goto L53;
        r14 = r0.mEncodeHeight;
    L53:
        r0.mEncodeHeight = r14;
        int r15 = r3.currate;
        if (r15 <= 0) goto L56;
        int r16 = r15 * 1000;
    L57:
        r0.mBitRate = r16;
        r0.mEncodeType = convertEncodeIdToType(r3.encode_id);
        r0.mEncodeParameter = r3.encode_param;
        r0.mMaxBitRate = r3.maxrate * 1000;
        r12 = r3.frameRate;
        if (r12 <= 0) goto L32;
    L56:
        r16 = r0.mBitRate;
        goto L57
    }

    public void notifyBlackCodecConfig(String r5) {
        if (r5.isEmpty() == false) goto L5;
        return;
    L5:
        String[] r6 = r5.split(",");
        int r0 = 0;
    L7:
        if (r0 >= r6.length) goto L15;
        if (r6[r0].equalsIgnoreCase(YYVideoCodec.getH264EncodeName()) == false) goto L12;
    L10:
        this.mDisableHardEncode = true;
    L14:
        r0 = r0 + 1;
        goto L7
    L12:
        if (r6[r0].equalsIgnoreCase(YYVideoCodec.getH265EncodeName()) == false) goto L14;
    }

    public void notifyVideoConfig(HashMap<Integer, VideoLiveConfig> r2) {
        if (r2.isEmpty() == false) goto L5;
        return;
    L5:
        monitor-enter(this);
        this.mVideoConfigsList.clear();     // Catch: Throwable -> L9
        this.mVideoConfigsList.putAll(r2);     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void resetCurrentVideoLiveConfig() {
        this.mCurrentConfig = null;
    }

    public void updateCurLianMaiUsers(int r1) {
        this.mCurMultiLianMaiUsers = r1;
    }
}
