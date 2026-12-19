package com.yy.game.gamemodule.simplegame;

/* JADX INFO: loaded from: classes5.dex */
public final enum SimpleGameType extends Enum<SimpleGameType> {
    private static final /* synthetic */ SimpleGameType[] $VALUES = null;
    public static final SimpleGameType INDIE = null;
    public static final SimpleGameType SAMESCREEN = null;
    public static final SimpleGameType SINGLE = null;

    static {
        SimpleGameType r0 = new SimpleGameType("SINGLE", 0);
        SINGLE = r0;
        SimpleGameType r1 = new SimpleGameType("SAMESCREEN", 1);
        SAMESCREEN = r1;
        SimpleGameType r3 = new SimpleGameType("INDIE", 2);
        INDIE = r3;
        $VALUES = new SimpleGameType[]{r0, r1, r3};
    }

    private SimpleGameType(String r1, int r2) {
        super(r1, r2);
    }

    public static SimpleGameType valueOf(String r1) {
        return (SimpleGameType) Enum.valueOf(SimpleGameType.class, r1);
    }

    public static SimpleGameType[] values() {
        return (SimpleGameType[]) $VALUES.clone();
    }
}
