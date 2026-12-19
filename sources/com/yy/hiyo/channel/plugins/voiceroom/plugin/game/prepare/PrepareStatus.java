package com.yy.hiyo.channel.plugins.voiceroom.plugin.game.prepare;

/* JADX INFO: loaded from: classes7.dex */
public final enum PrepareStatus extends Enum<PrepareStatus> {
    private static final /* synthetic */ PrepareStatus[] $VALUES = null;
    public static final PrepareStatus FAIL = null;
    public static final PrepareStatus GAMING = null;
    public static final PrepareStatus LOADING = null;
    public static final PrepareStatus PREPARE = null;
    public static final PrepareStatus UN_SUPPORT = null;

    static {
        PrepareStatus r0 = new PrepareStatus("PREPARE", 0);
        PREPARE = r0;
        PrepareStatus r1 = new PrepareStatus("LOADING", 1);
        LOADING = r1;
        PrepareStatus r3 = new PrepareStatus("FAIL", 2);
        FAIL = r3;
        PrepareStatus r5 = new PrepareStatus("UN_SUPPORT", 3);
        UN_SUPPORT = r5;
        PrepareStatus r7 = new PrepareStatus("GAMING", 4);
        GAMING = r7;
        $VALUES = new PrepareStatus[]{r0, r1, r3, r5, r7};
    }

    private PrepareStatus(String r1, int r2) {
        super(r1, r2);
    }

    public static PrepareStatus valueOf(String r1) {
        return (PrepareStatus) Enum.valueOf(PrepareStatus.class, r1);
    }

    public static PrepareStatus[] values() {
        return (PrepareStatus[]) $VALUES.clone();
    }
}
