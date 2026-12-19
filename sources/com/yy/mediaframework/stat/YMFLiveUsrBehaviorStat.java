package com.yy.mediaframework.stat;

import com.yy.mediaframework.base.VideoEncoderType;
import com.yy.mediaframework.base.VideoPublisheParam;
import com.yy.mediaframework.utils.YMFLog;

/* JADX INFO: loaded from: classes9.dex */
public class YMFLiveUsrBehaviorStat {
    private static YMFLiveUsrBehaviorStat mInstance;
    public IYMFBehaviorEventListener mBehaviorListener;
    private String tag;

    /* JADX INFO: renamed from: com.yy.mediaframework.stat.YMFLiveUsrBehaviorStat$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$yy$mediaframework$base$VideoEncoderType = null;

        static {
            int[] r0 = new int[VideoEncoderType.values().length];
            $SwitchMap$com$yy$mediaframework$base$VideoEncoderType = r0;
            r0[VideoEncoderType.SOFT_ENCODER_X264.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L16:
            $SwitchMap$com$yy$mediaframework$base$VideoEncoderType[VideoEncoderType.HARD_ENCODER_H264.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L20:
            $SwitchMap$com$yy$mediaframework$base$VideoEncoderType[VideoEncoderType.SOFT_ENCODER_H265.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L26:
            $SwitchMap$com$yy$mediaframework$base$VideoEncoderType[VideoEncoderType.HARD_ENCODER_H265.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L18:
            $SwitchMap$com$yy$mediaframework$base$VideoEncoderType[VideoEncoderType.DEFAULT.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L22:
            $SwitchMap$com$yy$mediaframework$base$VideoEncoderType[VideoEncoderType.ERROR.ordinal()] = 6;     // Catch: NoSuchFieldError -> L15
            return;
        }
    }

    private interface UsrBehaviorStatInfoKey {
    }

    public YMFLiveUsrBehaviorStat() {
        this.tag = "YMFLive";
    }

    public static YMFLiveUsrBehaviorStat getInstance() {
        if (mInstance != null) goto L6;
        mInstance = new YMFLiveUsrBehaviorStat();
    L6:
        return mInstance;
    }

    public String convertTypeToString(VideoEncoderType r2) {
        switch(AnonymousClass1.$SwitchMap$com$yy$mediaframework$base$VideoEncoderType[r2.ordinal()]) {
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return "6";
    L6:
        return "5";
    L8:
        return "4";
    L10:
        return "3";
    L12:
        return "2";
    L14:
        return "1";
    L16:
        return "0";
    }

    public void notifyCallApi(String r3) {
        YMFLog.info(this, "[Procedur]", "upload usrBehavior notifyCallApi, apiNameAndConfig:" + r3);
    }

    public void notifyCameraCaptureState(boolean r3) {
        YMFLog.info(this, "[CCapture]", "upload usrBehavior notifyCameraCaptureState:" + r3);
    }

    public void notifyCaptureState(int r4, boolean r5) {
        YMFLog.info(this, "[Procedur]", "upload usrBehavior notifyVideoCaptureState, captureType:" + r4 + "state:" + r5);
        if (this.mBehaviorListener == null) goto L10;
        StringBuilder r0 = new StringBuilder();
        r0.append("captureType:");
        r0.append(r4);
        r0.append(",state:");
        if (r5 == false) goto L7;
        String r6 = "1";
    L8:
        r0.append(r6);
        this.mBehaviorListener.onBehaviorEvent(this.tag, "captureState", r0.toString(), 1);
        return;
    L7:
        r6 = "0";
        goto L8
    }

    public void notifyEncodeState(int r4, boolean r5) {
        YMFLog.info(this, "[Procedur]", "upload usrBehavior notifyEncodeState, encodeType:" + r4 + " state:" + r5);
        if (this.mBehaviorListener == null) goto L10;
        StringBuilder r0 = new StringBuilder();
        r0.append("encodeType:");
        r0.append(r4);
        r0.append(",state:");
        if (r5 == false) goto L7;
        String r6 = "1";
    L8:
        r0.append(r6);
        this.mBehaviorListener.onBehaviorEvent(this.tag, "encodeState", r0.toString(), 1);
        return;
    L7:
        r6 = "0";
        goto L8
    }

    public void notifyFirstFrameEncode(long r4) {
        YMFLog.info(this, "[Encoder ]", "upload usrBehavior notifyFirstFrameEncode, pts:" + r4);
        if (this.mBehaviorListener == null) goto L6;
        this.mBehaviorListener.onBehaviorEvent(this.tag, "firstFrameEncode", "pts:" + r4 + ",systemTime:" + System.currentTimeMillis(), 1);
        return;
    }

    public void notifyFirstFrameRendered() {
        YMFLog.info(this, "[Encoder ]", "upload usrBehavior notifyFirstFrameRendered");
        if (this.mBehaviorListener == null) goto L6;
        this.mBehaviorListener.onBehaviorEvent(this.tag, "firstFrameRendered", "systemTime:" + System.currentTimeMillis(), 1);
        return;
    }

    public void notifyGlManagerCheck(String r3) {
        YMFLog.info(this, "[Procedur]", "upload usrBehavior notifyGlManagerStateCheck, stack:" + r3);
    }

    public void notifyLiveException(String r5) {
        YMFLog.info(this, "[Procedur]", "upload usrBehavior notifyLiveException:" + r5);
        IYMFBehaviorEventListener r0 = this.mBehaviorListener;
        if (r0 == null) goto L6;
        r0.onBehaviorEvent(this.tag, "liveException", r5, 1);
        return;
    }

    public void notifyLowDelayFlagChange(boolean r4, boolean r5) {
        YMFLog.info(this, "[Encoder ]", "upload usrBehavior notifyLowDelayFlagChange, oldFlag:" + r4 + " newFlag:" + r5);
        if (this.mBehaviorListener == null) goto L6;
        this.mBehaviorListener.onBehaviorEvent(this.tag, "lowDelayFlagChange", "oldFlag:" + r4 + ",newFlag:" + r5, 1);
        return;
    }

    public void notifyPauseVideoCapture(boolean r5) {
        YMFLog.info(this, "[Procedur]", "upload usrBehavior notifyPauseVideoCapture, bPauseCapture:" + r5);
        IYMFBehaviorEventListener r0 = this.mBehaviorListener;
        if (r0 == null) goto L9;
        if (r5 == false) goto L6;
        String r6 = "1";
    L7:
        r0.onBehaviorEvent(this.tag, "pauseVideoCapture", r6, 1);
        return;
    L6:
        r6 = "0";
        goto L7
    }

    public void notifyPreviewState(boolean r4, int r5) {
        YMFLog.info(this, "[Procedur]", "upload usrBehavior notifyPreviewState, state:" + r4 + " renderMode" + r5);
        if (this.mBehaviorListener == null) goto L10;
        StringBuilder r0 = new StringBuilder();
        r0.append("state:");
        if (r4 == false) goto L7;
        String r6 = "1";
    L8:
        r0.append(r6);
        r0.append(",renderMode:");
        r0.append(r5);
        this.mBehaviorListener.onBehaviorEvent(this.tag, "previewState", r0.toString(), 1);
        return;
    L7:
        r6 = "0";
        goto L8
    }

    public void notifyPreviewViewOnSurfaceState(boolean r3, int r4, int r5) {
        YMFLog.info(this, "[Procedur]", "upload usrBehavior notifyPreviewViewOnSurfaceState:" + r3 + " width:" + r4 + " height:" + r5);
        if (this.mBehaviorListener == null) goto L10;
        StringBuilder r0 = new StringBuilder();
        r0.append("state:");
        if (r3 == false) goto L7;
        String r6 = "1";
    L8:
        r0.append(r6);
        r0.append(",width:");
        r0.append(r4);
        r0.append(",height:");
        r0.append(r5);
        this.mBehaviorListener.onBehaviorEvent(this.tag, "viewDisplayState", r0.toString(), 1);
        return;
    L7:
        r6 = "0";
        goto L8
    }

    public void notifySetGPUImageBeautyFilter(boolean r3) {
        YMFLog.info(this, "[Procedur]", "upload usrBehavior notifySetGPUImageBeautyFilter, filter == null:" + r3);
    }

    public void notifySetVideoMirrorMode(int r3) {
        YMFLog.info(this, "[Procedur]", "upload usrBehavior notifySetVideoMirrorMode, mode:" + r3);
    }

    public void notifySetWaterMark(boolean r3, int r4, int r5) {
        YMFLog.info(this, "[Procedur]", "upload usrBehavior notifySetWaterMark, bitmap == null:" + r3 + " offsetX:" + r4 + " offsetY:" + r5);
    }

    public void notifySwitchCamera(boolean r3) {
        YMFLog.info(this, "[Procedur]", "upload usrBehavior notifySwitchCamera:" + r3);
    }

    public void notifyUpdatePublisherConfig(VideoPublisheParam r3) {
        YMFLog.info(this, "[Procedur]", "upload usrBehavior notifyUpdatePublisherConfig, config:" + r3.toString());
    }

    public void notifyVideoEncoderState(VideoEncoderType r3, boolean r4) {
        YMFLog.info(this, "[Encoder ]", "upload usrBehavior notifyVideoEncoderState, type:" + convertTypeToString(r3) + " state:" + r4);
    }

    public void notifyVideoEncodingState(boolean r5) {
        YMFLog.info(this, "[Encoder ]", "upload usrBehavior notifyVideoEncodingState:" + r5);
        IYMFBehaviorEventListener r0 = this.mBehaviorListener;
        if (r0 == null) goto L9;
        if (r5 == false) goto L6;
        String r6 = "1";
    L7:
        r0.onBehaviorEvent(this.tag, "encodingState", r6, 1);
        return;
    L6:
        r6 = "0";
        goto L7
    }

    public void notifyVideoGlManagerState(int r3, boolean r4) {
        YMFLog.info(this, "[Procedur]", "upload usrBehavior notifyVideoGlManagerState, type:" + r3 + " state:" + r4);
    }

    public void notifyVideoPreviewViewState(boolean r5) {
        YMFLog.info(this, "[Preview ]", "upload usrBehavior notifyVideoPreviewViewState:" + r5);
        IYMFBehaviorEventListener r0 = this.mBehaviorListener;
        if (r0 == null) goto L9;
        if (r5 == false) goto L6;
        String r6 = "1";
    L7:
        r0.onBehaviorEvent(this.tag, "viewState", r6, 1);
        return;
    L6:
        r6 = "0";
        goto L7
    }

    public void setYMFBehaviorEventListener(IYMFBehaviorEventListener r1) {
        this.mBehaviorListener = r1;
    }
}
