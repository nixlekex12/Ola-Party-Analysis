package com.yy.hiyo.bbs.widget.ticker.strategy;

/* JADX INFO: loaded from: classes6.dex */
public final enum Direction extends Enum<Direction> {
    private static final /* synthetic */ Direction[] $VALUES = null;
    public static final Direction SCROLL_DOWN = null;
    public static final Direction SCROLL_LEFT = null;
    public static final Direction SCROLL_RIGHT = null;
    public static final Direction SCROLL_UP = null;
    private final int orientation;
    private final int value;

    private static final /* synthetic */ Direction[] $values() {
        return new Direction[]{SCROLL_UP, SCROLL_DOWN, SCROLL_LEFT, SCROLL_RIGHT};
    }

    static {
        SCROLL_UP = new Direction("SCROLL_UP", 0, -1, 1);
        SCROLL_DOWN = new Direction("SCROLL_DOWN", 1, 1, 1);
        SCROLL_LEFT = new Direction("SCROLL_LEFT", 2, -1, 0);
        SCROLL_RIGHT = new Direction("SCROLL_RIGHT", 3, 1, 0);
        $VALUES = $values();
    }

    private Direction(String r1, int r2, int r3, int r4) {
        super(r1, r2);
        this.value = r3;
        this.orientation = r4;
    }

    public static Direction valueOf(String r1) {
        return (Direction) Enum.valueOf(Direction.class, r1);
    }

    public static Direction[] values() {
        return (Direction[]) $VALUES.clone();
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final int getValue() {
        return this.value;
    }
}
