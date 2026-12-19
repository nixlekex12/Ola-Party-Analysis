package kmm.com.hummer.im.model.chat.roaming;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final enum Direction extends Enum<Direction> {
    private static final /* synthetic */ Direction[] $VALUES = null;
    public static final Direction NEW = null;
    public static final Direction OLD = null;

    private static final /* synthetic */ Direction[] $values() {
        return new Direction[]{OLD, NEW};
    }

    static {
        OLD = new Direction("OLD", 0);
        NEW = new Direction("NEW", 1);
        $VALUES = $values();
    }

    private Direction(String r1, int r2) {
        super(r1, r2);
    }

    public static Direction valueOf(String r1) {
        return (Direction) Enum.valueOf(Direction.class, r1);
    }

    public static Direction[] values() {
        return (Direction[]) $VALUES.clone();
    }
}
