package com.yy.hiyo.cactivity.base;

/* JADX INFO: loaded from: classes6.dex */
public final enum ActItemSource extends Enum<ActItemSource> {
    private static final /* synthetic */ ActItemSource[] $VALUES = null;
    public static final ActItemSource Discover = null;
    public static final ActItemSource RoomList = null;
    private final int value;

    private static final /* synthetic */ ActItemSource[] $values() {
        return new ActItemSource[]{RoomList, Discover};
    }

    static {
        RoomList = new ActItemSource("RoomList", 0, 1);
        Discover = new ActItemSource("Discover", 1, 2);
        $VALUES = $values();
    }

    private ActItemSource(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ActItemSource valueOf(String r1) {
        return (ActItemSource) Enum.valueOf(ActItemSource.class, r1);
    }

    public static ActItemSource[] values() {
        return (ActItemSource[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
