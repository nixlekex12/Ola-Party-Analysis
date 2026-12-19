package com.yy.audioengine;

/* JADX INFO: loaded from: classes5.dex */
public class SpeechMsgPlayer {
    private ISpeechMsgPlayerNotify mNotify;
    private long mPlayerCtx;

    public static final enum PLAYER_INIT_STATUS extends Enum<PLAYER_INIT_STATUS> {
        private static final /* synthetic */ PLAYER_INIT_STATUS[] $VALUES = null;
        public static final PLAYER_INIT_STATUS ERROR_DECODER_INIT = null;
        public static final PLAYER_INIT_STATUS ERROR_FILE_OPEN = null;
        public static final PLAYER_INIT_STATUS ERROR_HEADER_LENGTH = null;
        public static final PLAYER_INIT_STATUS ERROR_NONE = null;
        public static final PLAYER_INIT_STATUS ERROR_UNKNOWN_CODEC = null;

        static {
            PLAYER_INIT_STATUS r0 = new PLAYER_INIT_STATUS("ERROR_NONE", 0);
            ERROR_NONE = r0;
            PLAYER_INIT_STATUS r1 = new PLAYER_INIT_STATUS("ERROR_FILE_OPEN", 1);
            ERROR_FILE_OPEN = r1;
            PLAYER_INIT_STATUS r3 = new PLAYER_INIT_STATUS("ERROR_HEADER_LENGTH", 2);
            ERROR_HEADER_LENGTH = r3;
            PLAYER_INIT_STATUS r5 = new PLAYER_INIT_STATUS("ERROR_UNKNOWN_CODEC", 3);
            ERROR_UNKNOWN_CODEC = r5;
            PLAYER_INIT_STATUS r7 = new PLAYER_INIT_STATUS("ERROR_DECODER_INIT", 4);
            ERROR_DECODER_INIT = r7;
            $VALUES = new PLAYER_INIT_STATUS[]{r0, r1, r3, r5, r7};
        }

        private PLAYER_INIT_STATUS(String r1, int r2) {
            super(r1, r2);
        }

        public static PLAYER_INIT_STATUS valueOf(String r1) {
            return (PLAYER_INIT_STATUS) Enum.valueOf(PLAYER_INIT_STATUS.class, r1);
        }

        public static PLAYER_INIT_STATUS[] values() {
            return (PLAYER_INIT_STATUS[]) $VALUES.clone();
        }
    }

    SpeechMsgPlayer(String r3) {
        this.mPlayerCtx = nativeCreate(this, r3);
    }

    private native long nativeCreate(Object r1, String r2);

    private native long nativeDestroy(long r1);

    private native long nativeFileTime(long r1);

    private native int nativeInit(long r1);

    private native void nativeStart(long r1);

    private native void nativeStop(long r1);

    private void onAudioPlayErrorEvent() {
        ISpeechMsgPlayerNotify r0 = this.mNotify;
        if (r0 == null) goto L6;
        r0.onAudioPlayError();
        return;
    }

    private void onAudioPlayStatusEvent(long r8, long r10, long r12) {
        ISpeechMsgPlayerNotify r0 = this.mNotify;
        if (r0 == null) goto L6;
        r0.onAudioPlayStatus(r8, r10, r12);
        return;
    }

    private void onFirstStartPlayDataEvent() {
        ISpeechMsgPlayerNotify r0 = this.mNotify;
        if (r0 == null) goto L6;
        r0.onFirstStartPlayData();
        return;
    }

    private void onReachMaxPlayTimeEvent(long r2, long r4) {
        ISpeechMsgPlayerNotify r0 = this.mNotify;
        if (r0 == null) goto L6;
        r0.onReachMaxPlayTime(r2, r4);
        return;
    }

    private void onStopPlayDataEvent(long r2, long r4) {
        ISpeechMsgPlayerNotify r0 = this.mNotify;
        if (r0 == null) goto L6;
        r0.onStopPlayData(r2, r4);
        return;
    }

    public void destroy() {
        this.mPlayerCtx = nativeDestroy(this.mPlayerCtx);
    }

    public long fileTime() {
        return nativeFileTime(this.mPlayerCtx);
    }

    public PLAYER_INIT_STATUS init() {
        nativeInit(this.mPlayerCtx);
        return PLAYER_INIT_STATUS.ERROR_NONE;
    }

    public void start(ISpeechMsgPlayerNotify r3) {
        this.mNotify = r3;
        nativeStart(this.mPlayerCtx);
    }

    public void stop() {
        nativeStop(this.mPlayerCtx);
    }
}
