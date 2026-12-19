package net.ihago.medal.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Position extends Enum<Position> implements WireEnum {
    private static final /* synthetic */ Position[] $VALUES = null;
    public static final ProtoAdapter<Position> ADAPTER = null;
    public static final Position POSITION_DEFAULT = null;
    public static final Position POSITION_ONE = null;
    public static final Position POSITION_THREE = null;
    public static final Position POSITION_TWO = null;
    public static final Position UNRECOGNIZED = null;
    private final int value;

    static {
        Position r0 = new Position("POSITION_DEFAULT", 0, 0);
        POSITION_DEFAULT = r0;
        Position r1 = new Position("POSITION_ONE", 1, 1);
        POSITION_ONE = r1;
        Position r3 = new Position("POSITION_TWO", 2, 2);
        POSITION_TWO = r3;
        Position r5 = new Position("POSITION_THREE", 3, 3);
        POSITION_THREE = r5;
        Position r7 = new Position("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new Position[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(Position.class);
    }

    private Position(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Position fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return POSITION_THREE;
    L14:
        return POSITION_TWO;
    L16:
        return POSITION_ONE;
    L18:
        return POSITION_DEFAULT;
    }

    public static Position valueOf(String r1) {
        return (Position) Enum.valueOf(Position.class, r1);
    }

    public static Position[] values() {
        return (Position[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
