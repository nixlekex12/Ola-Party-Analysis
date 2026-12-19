package com.yy.hiyo.channel.component.contribution.rolling.strategy;

/* JADX INFO: loaded from: classes6.dex */
public final enum Direction extends Enum<Direction> {
    private static final /* synthetic */ Direction[] $VALUES = null;
    public static final Direction SCROLL_DOWN = null;
    public static final Direction SCROLL_UP = null;
    private final int value;

    private static final /* synthetic */ Direction[] $values() {
        return new Direction[]{SCROLL_UP, SCROLL_DOWN};
    }

    static {
        SCROLL_UP = new Direction("SCROLL_UP", 0, -1);
        SCROLL_DOWN = new Direction("SCROLL_DOWN", 1, 1);
        $VALUES = $values();
    }

    private Direction(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Direction valueOf(String r1) {
        return (Direction) Enum.valueOf(Direction.class, r1);
    }

    public static Direction[] values() {
        return (Direction[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
