package com.yy.mediaservice;

/* JADX INFO: loaded from: classes10.dex */
public final enum PlayerStatus extends Enum<PlayerStatus> {
    private static final /* synthetic */ PlayerStatus[] $VALUES = null;
    public static final PlayerStatus INITIALED = null;
    public static final PlayerStatus PLAYED = null;
    public static final PlayerStatus RELEASED = null;
    public static final PlayerStatus STARTED = null;
    public static final PlayerStatus STOPPED = null;

    private static final /* synthetic */ PlayerStatus[] $values() {
        return new PlayerStatus[]{INITIALED, STARTED, PLAYED, STOPPED, RELEASED};
    }

    static {
        INITIALED = new PlayerStatus("INITIALED", 0);
        STARTED = new PlayerStatus("STARTED", 1);
        PLAYED = new PlayerStatus("PLAYED", 2);
        STOPPED = new PlayerStatus("STOPPED", 3);
        RELEASED = new PlayerStatus("RELEASED", 4);
        $VALUES = $values();
    }

    private PlayerStatus(String r1, int r2) {
        super(r1, r2);
    }

    public static PlayerStatus valueOf(String r1) {
        return (PlayerStatus) Enum.valueOf(PlayerStatus.class, r1);
    }

    public static PlayerStatus[] values() {
        return (PlayerStatus[]) $VALUES.clone();
    }
}
