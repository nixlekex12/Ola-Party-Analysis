package com.yy.hiyo.channel.component.bottombar;

/* JADX INFO: loaded from: classes6.dex */
public final enum BottomMvp$MicType extends Enum<BottomMvp$MicType> {
    private static final /* synthetic */ BottomMvp$MicType[] $VALUES = null;
    public static final BottomMvp$MicType DOWN = null;
    public static final BottomMvp$MicType FULL = null;
    public static final BottomMvp$MicType UP = null;

    private static final /* synthetic */ BottomMvp$MicType[] $values() {
        return new BottomMvp$MicType[]{FULL, UP, DOWN};
    }

    static {
        FULL = new BottomMvp$MicType("FULL", 0);
        UP = new BottomMvp$MicType("UP", 1);
        DOWN = new BottomMvp$MicType("DOWN", 2);
        $VALUES = $values();
    }

    private BottomMvp$MicType(String r1, int r2) {
        super(r1, r2);
    }

    public static BottomMvp$MicType valueOf(String r1) {
        return (BottomMvp$MicType) Enum.valueOf(BottomMvp$MicType.class, r1);
    }

    public static BottomMvp$MicType[] values() {
        return (BottomMvp$MicType[]) $VALUES.clone();
    }
}
