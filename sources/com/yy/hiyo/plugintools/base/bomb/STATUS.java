package com.yy.hiyo.plugintools.base.bomb;

/* JADX INFO: loaded from: classes9.dex */
public final enum STATUS extends Enum<STATUS> {
    private static final /* synthetic */ STATUS[] $VALUES = null;
    public static final STATUS END = null;
    public static final STATUS FIRST_SEAT = null;
    public static final STATUS NONE = null;
    public static final STATUS PLAYING = null;
    public static final STATUS RESULT = null;
    public static final STATUS START = null;
    private final int value;

    private static final /* synthetic */ STATUS[] $values() {
        return new STATUS[]{NONE, START, PLAYING, FIRST_SEAT, RESULT, END};
    }

    static {
        NONE = new STATUS("NONE", 0, 0);
        START = new STATUS("START", 1, 1);
        PLAYING = new STATUS("PLAYING", 2, 2);
        FIRST_SEAT = new STATUS("FIRST_SEAT", 3, 5);
        RESULT = new STATUS("RESULT", 4, 3);
        END = new STATUS("END", 5, 4);
        $VALUES = $values();
    }

    private STATUS(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static STATUS valueOf(String r1) {
        return (STATUS) Enum.valueOf(STATUS.class, r1);
    }

    public static STATUS[] values() {
        return (STATUS[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
