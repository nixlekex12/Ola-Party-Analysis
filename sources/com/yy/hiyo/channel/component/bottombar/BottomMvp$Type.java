package com.yy.hiyo.channel.component.bottombar;

/* JADX INFO: loaded from: classes6.dex */
public final enum BottomMvp$Type extends Enum<BottomMvp$Type> {
    private static final /* synthetic */ BottomMvp$Type[] $VALUES = null;
    public static final BottomMvp$Type CLOSE = null;
    public static final BottomMvp$Type HIDE = null;
    public static final BottomMvp$Type NORMAL = null;
    public static final BottomMvp$Type PLAY = null;

    private static final /* synthetic */ BottomMvp$Type[] $values() {
        return new BottomMvp$Type[]{NORMAL, PLAY, CLOSE, HIDE};
    }

    static {
        NORMAL = new BottomMvp$Type("NORMAL", 0);
        PLAY = new BottomMvp$Type("PLAY", 1);
        CLOSE = new BottomMvp$Type("CLOSE", 2);
        HIDE = new BottomMvp$Type("HIDE", 3);
        $VALUES = $values();
    }

    private BottomMvp$Type(String r1, int r2) {
        super(r1, r2);
    }

    public static BottomMvp$Type valueOf(String r1) {
        return (BottomMvp$Type) Enum.valueOf(BottomMvp$Type.class, r1);
    }

    public static BottomMvp$Type[] values() {
        return (BottomMvp$Type[]) $VALUES.clone();
    }
}
