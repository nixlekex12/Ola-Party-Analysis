package com.yy.hiyo.voice.base.offlinevoice;

/* JADX INFO: loaded from: classes9.dex */
public final enum VoicePlayState extends Enum<VoicePlayState> {
    private static final /* synthetic */ VoicePlayState[] $VALUES = null;
    public static final VoicePlayState COMPLETE = null;
    public static final VoicePlayState ERROR = null;
    public static final VoicePlayState LOADING = null;
    public static final VoicePlayState NONE = null;
    public static final VoicePlayState PAUSE = null;
    public static final VoicePlayState PLAYING = null;
    public static final VoicePlayState STOP = null;

    private static final /* synthetic */ VoicePlayState[] $values() {
        return new VoicePlayState[]{NONE, LOADING, PLAYING, PAUSE, STOP, COMPLETE, ERROR};
    }

    static {
        NONE = new VoicePlayState("NONE", 0);
        LOADING = new VoicePlayState("LOADING", 1);
        PLAYING = new VoicePlayState("PLAYING", 2);
        PAUSE = new VoicePlayState("PAUSE", 3);
        STOP = new VoicePlayState("STOP", 4);
        COMPLETE = new VoicePlayState("COMPLETE", 5);
        ERROR = new VoicePlayState("ERROR", 6);
        $VALUES = $values();
    }

    private VoicePlayState(String r1, int r2) {
        super(r1, r2);
    }

    public static VoicePlayState valueOf(String r1) {
        return (VoicePlayState) Enum.valueOf(VoicePlayState.class, r1);
    }

    public static VoicePlayState[] values() {
        return (VoicePlayState[]) $VALUES.clone();
    }
}
