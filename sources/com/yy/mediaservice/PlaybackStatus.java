package com.yy.mediaservice;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes10.dex */
public final enum PlaybackStatus extends Enum<PlaybackStatus> {
    private static final /* synthetic */ PlaybackStatus[] $VALUES = null;
    public static final PlaybackStatus END = null;
    public static final PlaybackStatus IDLE = null;
    public static final PlaybackStatus LOADING = null;
    public static final PlaybackStatus PLAYING = null;
    public static final PlaybackStatus READY = null;
    public static final PlaybackStatus UNKNOWN = null;

    private static final /* synthetic */ PlaybackStatus[] $values() {
        return new PlaybackStatus[]{UNKNOWN, IDLE, LOADING, READY, PLAYING, END};
    }

    static {
        UNKNOWN = new PlaybackStatus(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0);
        IDLE = new PlaybackStatus("IDLE", 1);
        LOADING = new PlaybackStatus("LOADING", 2);
        READY = new PlaybackStatus("READY", 3);
        PLAYING = new PlaybackStatus("PLAYING", 4);
        END = new PlaybackStatus("END", 5);
        $VALUES = $values();
    }

    private PlaybackStatus(String r1, int r2) {
        super(r1, r2);
    }

    public static PlaybackStatus valueOf(String r1) {
        return (PlaybackStatus) Enum.valueOf(PlaybackStatus.class, r1);
    }

    public static PlaybackStatus[] values() {
        return (PlaybackStatus[]) $VALUES.clone();
    }
}
