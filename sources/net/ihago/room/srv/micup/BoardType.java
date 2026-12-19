package net.ihago.room.srv.micup;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum BoardType extends Enum<BoardType> implements WireEnum {
    private static final /* synthetic */ BoardType[] $VALUES = null;
    public static final ProtoAdapter<BoardType> ADAPTER = null;
    public static final BoardType DayBoard = null;
    public static final BoardType UNRECOGNIZED = null;
    public static final BoardType WeekBoard = null;
    private final int value;

    static {
        BoardType r0 = new BoardType("DayBoard", 0, 0);
        DayBoard = r0;
        BoardType r1 = new BoardType("WeekBoard", 1, 1);
        WeekBoard = r1;
        BoardType r3 = new BoardType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new BoardType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(BoardType.class);
    }

    private BoardType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BoardType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return WeekBoard;
    L10:
        return DayBoard;
    }

    public static BoardType valueOf(String r1) {
        return (BoardType) Enum.valueOf(BoardType.class, r1);
    }

    public static BoardType[] values() {
        return (BoardType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
