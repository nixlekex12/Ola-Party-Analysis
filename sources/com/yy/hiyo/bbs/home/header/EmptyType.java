package com.yy.hiyo.bbs.home.header;

/* JADX INFO: loaded from: classes6.dex */
public final enum EmptyType extends Enum<EmptyType> {
    private static final /* synthetic */ EmptyType[] $VALUES = null;
    public static final EmptyType NONE = null;
    public static final EmptyType NO_FOLLOW = null;
    public static final EmptyType NO_POST = null;

    private static final /* synthetic */ EmptyType[] $values() {
        return new EmptyType[]{NONE, NO_FOLLOW, NO_POST};
    }

    static {
        NONE = new EmptyType("NONE", 0);
        NO_FOLLOW = new EmptyType("NO_FOLLOW", 1);
        NO_POST = new EmptyType("NO_POST", 2);
        $VALUES = $values();
    }

    private EmptyType(String r1, int r2) {
        super(r1, r2);
    }

    public static EmptyType valueOf(String r1) {
        return (EmptyType) Enum.valueOf(EmptyType.class, r1);
    }

    public static EmptyType[] values() {
        return (EmptyType[]) $VALUES.clone();
    }
}
