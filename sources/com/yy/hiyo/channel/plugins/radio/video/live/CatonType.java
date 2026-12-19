package com.yy.hiyo.channel.plugins.radio.video.live;

/* JADX INFO: loaded from: classes7.dex */
public final enum CatonType extends Enum<CatonType> {
    private static final /* synthetic */ CatonType[] $VALUES = null;
    public static final CatonType NETWORK = null;
    public static final CatonType ROBOT = null;

    private static final /* synthetic */ CatonType[] $values() {
        return new CatonType[]{ROBOT, NETWORK};
    }

    static {
        ROBOT = new CatonType("ROBOT", 0);
        NETWORK = new CatonType("NETWORK", 1);
        $VALUES = $values();
    }

    private CatonType(String r1, int r2) {
        super(r1, r2);
    }

    public static CatonType valueOf(String r1) {
        return (CatonType) Enum.valueOf(CatonType.class, r1);
    }

    public static CatonType[] values() {
        return (CatonType[]) $VALUES.clone();
    }
}
