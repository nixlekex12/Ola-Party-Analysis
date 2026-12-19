package com.yy.hiyo.voice.base;

/* JADX INFO: loaded from: classes9.dex */
public final enum MediaConstant$AudioStatus extends Enum<MediaConstant$AudioStatus> {
    private static final /* synthetic */ MediaConstant$AudioStatus[] $VALUES = null;
    public static final MediaConstant$AudioStatus AUDIO_SILENT = null;
    public static final MediaConstant$AudioStatus AUDIO_SOUNDING = null;
    public static final MediaConstant$AudioStatus AUDIO_SPEAKING = null;

    private static final /* synthetic */ MediaConstant$AudioStatus[] $values() {
        return new MediaConstant$AudioStatus[]{AUDIO_SILENT, AUDIO_SPEAKING, AUDIO_SOUNDING};
    }

    static {
        AUDIO_SILENT = new MediaConstant$AudioStatus("AUDIO_SILENT", 0);
        AUDIO_SPEAKING = new MediaConstant$AudioStatus("AUDIO_SPEAKING", 1);
        AUDIO_SOUNDING = new MediaConstant$AudioStatus("AUDIO_SOUNDING", 2);
        $VALUES = $values();
    }

    private MediaConstant$AudioStatus(String r1, int r2) {
        super(r1, r2);
    }

    public static MediaConstant$AudioStatus valueOf(String r1) {
        return (MediaConstant$AudioStatus) Enum.valueOf(MediaConstant$AudioStatus.class, r1);
    }

    public static MediaConstant$AudioStatus[] values() {
        return (MediaConstant$AudioStatus[]) $VALUES.clone();
    }
}
