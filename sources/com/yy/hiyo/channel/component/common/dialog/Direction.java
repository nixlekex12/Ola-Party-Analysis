package com.yy.hiyo.channel.component.common.dialog;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final enum Direction extends Enum<Direction> {
    private static final /* synthetic */ Direction[] $VALUES = null;

    @NotNull
    private static final Direction[] ALL = null;
    public static final Direction BOTTOM = null;

    @NotNull
    public static final a Companion = null;

    @NotNull
    private static final Direction[] HORIZON = null;
    public static final Direction LEFT = null;
    public static final Direction RIGHT = null;
    public static final Direction TOP = null;

    @NotNull
    private static final Direction[] VERTICAL = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final Direction[] a() {
            return Direction.access$getALL$cp();
        }

        @NotNull
        public final Direction[] b() {
            return Direction.access$getVERTICAL$cp();
        }
    }

    private static final /* synthetic */ Direction[] $values() {
        return new Direction[]{LEFT, TOP, RIGHT, BOTTOM};
    }

    static {
        Direction r0 = new Direction("LEFT", 0);
        LEFT = r0;
        Direction r1 = new Direction("TOP", 1);
        TOP = r1;
        Direction r3 = new Direction("RIGHT", 2);
        RIGHT = r3;
        Direction r5 = new Direction("BOTTOM", 3);
        BOTTOM = r5;
        $VALUES = $values();
        Companion = new a(null);
        ALL = new Direction[]{r0, r1, r3, r5};
        VERTICAL = new Direction[]{r1, r5};
        HORIZON = new Direction[]{r0, r3};
    }

    private Direction(String r1, int r2) {
        super(r1, r2);
    }

    public static final /* synthetic */ Direction[] access$getALL$cp() {
        return ALL;
    }

    public static final /* synthetic */ Direction[] access$getHORIZON$cp() {
        return HORIZON;
    }

    public static final /* synthetic */ Direction[] access$getVERTICAL$cp() {
        return VERTICAL;
    }

    public static Direction valueOf(String r1) {
        return (Direction) Enum.valueOf(Direction.class, r1);
    }

    public static Direction[] values() {
        return (Direction[]) $VALUES.clone();
    }
}
