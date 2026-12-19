package com.yy.mediaservice;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final enum PlaybackQuality extends Enum<PlaybackQuality> {
    private static final /* synthetic */ PlaybackQuality[] $VALUES = null;
    public static final PlaybackQuality AUTO = null;
    public static final PlaybackQuality HD = null;
    public static final PlaybackQuality SD = null;

    @NotNull
    private final String des;

    private static final /* synthetic */ PlaybackQuality[] $values() {
        return new PlaybackQuality[]{SD, HD, AUTO};
    }

    static {
        SD = new PlaybackQuality("SD", 0, "sd");
        HD = new PlaybackQuality("HD", 1, "hd");
        AUTO = new PlaybackQuality("AUTO", 2, "auto");
        $VALUES = $values();
    }

    private PlaybackQuality(String r1, int r2, String r3) {
        super(r1, r2);
        this.des = r3;
    }

    public static PlaybackQuality valueOf(String r1) {
        return (PlaybackQuality) Enum.valueOf(PlaybackQuality.class, r1);
    }

    public static PlaybackQuality[] values() {
        return (PlaybackQuality[]) $VALUES.clone();
    }

    @NotNull
    public final String getDes() {
        return this.des;
    }
}
