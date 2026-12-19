package com.yy.hiyo.plugintools.throwthunder.data;

/* JADX INFO: loaded from: classes9.dex */
public final enum ThunderGameStatus extends Enum<ThunderGameStatus> {
    private static final /* synthetic */ ThunderGameStatus[] $VALUES = null;
    public static final ThunderGameStatus NONE = null;
    public static final ThunderGameStatus OVER = null;
    public static final ThunderGameStatus PLAYING = null;
    public static final ThunderGameStatus READY = null;
    public static final ThunderGameStatus SHOW_RESULT = null;
    private final int value;

    private static final /* synthetic */ ThunderGameStatus[] $values() {
        return new ThunderGameStatus[]{NONE, READY, PLAYING, SHOW_RESULT, OVER};
    }

    static {
        NONE = new ThunderGameStatus("NONE", 0, 0);
        READY = new ThunderGameStatus("READY", 1, 1);
        PLAYING = new ThunderGameStatus("PLAYING", 2, 2);
        SHOW_RESULT = new ThunderGameStatus("SHOW_RESULT", 3, 3);
        OVER = new ThunderGameStatus("OVER", 4, 4);
        $VALUES = $values();
    }

    private ThunderGameStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ThunderGameStatus valueOf(String r1) {
        return (ThunderGameStatus) Enum.valueOf(ThunderGameStatus.class, r1);
    }

    public static ThunderGameStatus[] values() {
        return (ThunderGameStatus[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
