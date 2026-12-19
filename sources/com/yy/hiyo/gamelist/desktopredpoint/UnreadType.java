package com.yy.hiyo.gamelist.desktopredpoint;

/* JADX INFO: loaded from: classes8.dex */
public final enum UnreadType extends Enum<UnreadType> {
    private static final /* synthetic */ UnreadType[] $VALUES = null;
    public static final UnreadType AUTO = null;
    public static final UnreadType FIXED = null;
    public static final UnreadType IM = null;
    public static final UnreadType PUSH = null;
    public static final UnreadType SERVER = null;

    private static final /* synthetic */ UnreadType[] $values() {
        return new UnreadType[]{IM, PUSH, SERVER, AUTO, FIXED};
    }

    static {
        IM = new UnreadType("IM", 0);
        PUSH = new UnreadType("PUSH", 1);
        SERVER = new UnreadType("SERVER", 2);
        AUTO = new UnreadType("AUTO", 3);
        FIXED = new UnreadType("FIXED", 4);
        $VALUES = $values();
    }

    private UnreadType(String r1, int r2) {
        super(r1, r2);
    }

    public static UnreadType valueOf(String r1) {
        return (UnreadType) Enum.valueOf(UnreadType.class, r1);
    }

    public static UnreadType[] values() {
        return (UnreadType[]) $VALUES.clone();
    }
}
