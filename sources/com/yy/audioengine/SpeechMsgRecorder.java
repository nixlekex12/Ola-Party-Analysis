package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public class SpeechMsgRecorder {
    private ISpeechMsgRecorderNotify mNotify;
    private long mRecorderCtx;

    public static final enum RECORDER_INIT_STATUS extends Enum<RECORDER_INIT_STATUS> {
        private static final /* synthetic */ RECORDER_INIT_STATUS[] $VALUES = null;
        public static final RECORDER_INIT_STATUS ERROR_ENCODER_INIT = null;
        public static final RECORDER_INIT_STATUS ERROR_FILE_OPEN_FAIL = null;
        public static final RECORDER_INIT_STATUS ERROR_NONE = null;
        public static final RECORDER_INIT_STATUS ERROR_UNKNOWN_CODEC = null;

        static {
            RECORDER_INIT_STATUS r0 = new RECORDER_INIT_STATUS("ERROR_NONE", 0);
            ERROR_NONE = r0;
            RECORDER_INIT_STATUS r1 = new RECORDER_INIT_STATUS("ERROR_UNKNOWN_CODEC", 1);
            ERROR_UNKNOWN_CODEC = r1;
            RECORDER_INIT_STATUS r3 = new RECORDER_INIT_STATUS("ERROR_ENCODER_INIT", 2);
            ERROR_ENCODER_INIT = r3;
            RECORDER_INIT_STATUS r5 = new RECORDER_INIT_STATUS("ERROR_FILE_OPEN_FAIL", 3);
            ERROR_FILE_OPEN_FAIL = r5;
            $VALUES = new RECORDER_INIT_STATUS[]{r0, r1, r3, r5};
        }

        private RECORDER_INIT_STATUS(String r1, int r2) {
            super(r1, r2);
        }

        public static RECORDER_INIT_STATUS valueOf(String r1) {
            return (RECORDER_INIT_STATUS) Enum.valueOf(RECORDER_INIT_STATUS.class, r1);
        }

        public static RECORDER_INIT_STATUS[] values() {
            return (RECORDER_INIT_STATUS[]) $VALUES.clone();
        }
    }

    public static final enum SpeechMsgCodecType extends Enum<SpeechMsgCodecType> {
        private static final /* synthetic */ SpeechMsgCodecType[] $VALUES = null;
        public static final SpeechMsgCodecType SpeechMsgCodecEaacPlus = null;
        public static final SpeechMsgCodecType SpeechMsgCodecLcAAC = null;
        public static final SpeechMsgCodecType SpeechMsgCodecSilk = null;
        public static final SpeechMsgCodecType SpeechMsgCodecSpeex = null;
        public static final SpeechMsgCodecType SpeechMsgCodecWav = null;

        static {
            SpeechMsgCodecType r0 = new SpeechMsgCodecType("SpeechMsgCodecSilk", 0);
            SpeechMsgCodecSilk = r0;
            SpeechMsgCodecType r1 = new SpeechMsgCodecType("SpeechMsgCodecSpeex", 1);
            SpeechMsgCodecSpeex = r1;
            SpeechMsgCodecType r3 = new SpeechMsgCodecType("SpeechMsgCodecEaacPlus", 2);
            SpeechMsgCodecEaacPlus = r3;
            SpeechMsgCodecType r5 = new SpeechMsgCodecType("SpeechMsgCodecLcAAC", 3);
            SpeechMsgCodecLcAAC = r5;
            SpeechMsgCodecType r7 = new SpeechMsgCodecType("SpeechMsgCodecWav", 4);
            SpeechMsgCodecWav = r7;
            $VALUES = new SpeechMsgCodecType[]{r0, r1, r3, r5, r7};
        }

        private SpeechMsgCodecType(String r1, int r2) {
            super(r1, r2);
        }

        public static SpeechMsgCodecType valueOf(String r1) {
            return (SpeechMsgCodecType) Enum.valueOf(SpeechMsgCodecType.class, r1);
        }

        public static SpeechMsgCodecType[] values() {
            return (SpeechMsgCodecType[]) $VALUES.clone();
        }
    }

    SpeechMsgRecorder(String r8, int r9, SpeechMsgCodecType r10, long r11) {
        this.mRecorderCtx = nativeCreate(this, r8, r9, r10.ordinal(), r11);
    }

    private native long nativeCreate(Object r1, String r2, int r3, int r4, long r5);

    private native long nativeDestroy(long r1);

    private native void nativeEnableCompressor(long r1, boolean r3);

    private native void nativeEnableEqualizerEx(long r1, boolean r3);

    private native void nativeEnableLimiter(long r1, boolean r3);

    private native void nativeEnableReverbEx(long r1, boolean r3);

    private native void nativeEnableReverbFv3(long r1, boolean r3);

    private native long nativeInit(long r1);

    private native void nativePause(long r1);

    private native void nativeResume(long r1);

    private native void nativeSeek(long r1, long r3);

    private native void nativeSetCompressorParam(long r1, int[] r3);

    private native void nativeSetEqGains(long r1, float[] r3);

    private native void nativeSetLimiterParam(long r1, float[] r3);

    private native void nativeSetReverbFv3Param(long r1, float[] r3);

    private native void nativeSetReverbParamEx(long r1, float[] r3);

    private native void nativeSetVolume(long r1, long r3);

    private native void nativeStart(long r1);

    private native void nativeStartAudioPreview(long r1);

    private native void nativeStop(long r1);

    private native void nativeStopAudioPreview(long r1);

    private void onAudioRecordErrorEvent(int r2) {
        if (this.mNotify == null) goto L6;
        Constant.AudioDeviceErrorType r3 = Constant.AudioDeviceErrorType.values()[r2];
        this.mNotify.onAudioRecordError(r3);
        return;
    }

    private void onAudioVolumeVisualEvent(long r2, long r4) {
        ISpeechMsgRecorderNotify r0 = this.mNotify;
        if (r0 == null) goto L6;
        r0.onAudioVolumeVisual(r2, r4);
        return;
    }

    private void onGetFirstRecordDataEvent() {
        ISpeechMsgRecorderNotify r0 = this.mNotify;
        if (r0 == null) goto L6;
        r0.onGetFirstRecordData();
        return;
    }

    private void onReachMaxDurationEvent(long r2, long r4) {
        ISpeechMsgRecorderNotify r0 = this.mNotify;
        if (r0 == null) goto L6;
        r0.onReachMaxDuration(r2, r4);
        return;
    }

    private void onStopRecordDataEvent(long r2, long r4) {
        ISpeechMsgRecorderNotify r0 = this.mNotify;
        if (r0 == null) goto L6;
        r0.onStopRecordData(r2, r4);
        return;
    }

    public void destroy() {
        this.mRecorderCtx = nativeDestroy(this.mRecorderCtx);
    }

    public void enableCompressor(boolean r3) {
        nativeEnableCompressor(this.mRecorderCtx, r3);
    }

    public void enableEqualizer(boolean r3) {
        nativeEnableEqualizerEx(this.mRecorderCtx, r3);
    }

    public void enableLimiter(boolean r3) {
        nativeEnableLimiter(this.mRecorderCtx, r3);
    }

    public void enableReverbEx(boolean r3) {
        nativeEnableReverbEx(this.mRecorderCtx, r3);
    }

    public void enableReverbFv3(boolean r3) {
        nativeEnableReverbFv3(this.mRecorderCtx, r3);
    }

    public RECORDER_INIT_STATUS init() {
        nativeInit(this.mRecorderCtx);
        return RECORDER_INIT_STATUS.ERROR_NONE;
    }

    public void pause() {
        nativePause(this.mRecorderCtx);
    }

    public void resume() {
        nativeResume(this.mRecorderCtx);
    }

    public void seek(long r3) {
        nativeSeek(this.mRecorderCtx, r3);
    }

    public void setCompressorParam(int[] r3) {
        nativeSetCompressorParam(this.mRecorderCtx, r3);
    }

    public void setEqGains(float[] r3) {
        nativeSetEqGains(this.mRecorderCtx, r3);
    }

    public void setLimiterParam(float[] r3) {
        nativeSetLimiterParam(this.mRecorderCtx, r3);
    }

    public void setReverbFv3Param(float[] r3) {
        nativeSetReverbFv3Param(this.mRecorderCtx, r3);
    }

    public void setReverbParamEx(float[] r3) {
        nativeSetReverbParamEx(this.mRecorderCtx, r3);
    }

    public void setVolume(long r3) {
        nativeSetVolume(this.mRecorderCtx, r3);
    }

    public void start(ISpeechMsgRecorderNotify r3) {
        this.mNotify = r3;
        nativeStart(this.mRecorderCtx);
    }

    public void startAudioPreview() {
        nativeStartAudioPreview(this.mRecorderCtx);
    }

    public void stop() {
        nativeStop(this.mRecorderCtx);
    }

    public void stopAudioPreview() {
        nativeStopAudioPreview(this.mRecorderCtx);
    }
}
