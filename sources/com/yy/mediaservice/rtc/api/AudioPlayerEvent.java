package com.yy.mediaservice.rtc.api;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes10.dex */
public final enum AudioPlayerEvent extends Enum<AudioPlayerEvent> {
    private static final /* synthetic */ AudioPlayerEvent[] $VALUES = null;
    public static final AudioPlayerEvent END = null;
    public static final AudioPlayerEvent ERROR = null;
    public static final AudioPlayerEvent OPEN = null;
    public static final AudioPlayerEvent PAUSE = null;
    public static final AudioPlayerEvent PLAY = null;
    public static final AudioPlayerEvent RESUME = null;
    public static final AudioPlayerEvent SEEK_COMPLETE = null;
    public static final AudioPlayerEvent STOP = null;
    public static final AudioPlayerEvent UNKNOWN = null;

    private static final /* synthetic */ AudioPlayerEvent[] $values() {
        return new AudioPlayerEvent[]{OPEN, PLAY, STOP, PAUSE, RESUME, END, SEEK_COMPLETE, ERROR, UNKNOWN};
    }

    static {
        OPEN = new AudioPlayerEvent("OPEN", 0);
        PLAY = new AudioPlayerEvent("PLAY", 1);
        STOP = new AudioPlayerEvent("STOP", 2);
        PAUSE = new AudioPlayerEvent("PAUSE", 3);
        RESUME = new AudioPlayerEvent("RESUME", 4);
        END = new AudioPlayerEvent("END", 5);
        SEEK_COMPLETE = new AudioPlayerEvent("SEEK_COMPLETE", 6);
        ERROR = new AudioPlayerEvent("ERROR", 7);
        UNKNOWN = new AudioPlayerEvent(GrsBaseInfo.CountryCodeSource.UNKNOWN, 8);
        $VALUES = $values();
    }

    private AudioPlayerEvent(String r1, int r2) {
        super(r1, r2);
    }

    public static AudioPlayerEvent valueOf(String r1) {
        return (AudioPlayerEvent) Enum.valueOf(AudioPlayerEvent.class, r1);
    }

    public static AudioPlayerEvent[] values() {
        return (AudioPlayerEvent[]) $VALUES.clone();
    }
}
