package com.yy.game.main.moudle.source;

/* JADX INFO: loaded from: classes5.dex */
public final enum SourceFilterType extends Enum<SourceFilterType> {
    private static final /* synthetic */ SourceFilterType[] $VALUES = null;
    public static final SourceFilterType LAST_PLAY = null;
    public static final SourceFilterType PLAY_COUNT = null;
    public static final SourceFilterType SIZE = null;

    private static final /* synthetic */ SourceFilterType[] $values() {
        return new SourceFilterType[]{SIZE, LAST_PLAY, PLAY_COUNT};
    }

    static {
        SIZE = new SourceFilterType("SIZE", 0);
        LAST_PLAY = new SourceFilterType("LAST_PLAY", 1);
        PLAY_COUNT = new SourceFilterType("PLAY_COUNT", 2);
        $VALUES = $values();
    }

    private SourceFilterType(String r1, int r2) {
        super(r1, r2);
    }

    public static SourceFilterType valueOf(String r1) {
        return (SourceFilterType) Enum.valueOf(SourceFilterType.class, r1);
    }

    public static SourceFilterType[] values() {
        return (SourceFilterType[]) $VALUES.clone();
    }
}
