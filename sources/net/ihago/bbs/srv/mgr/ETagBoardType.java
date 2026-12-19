package net.ihago.bbs.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ETagBoardType extends Enum<ETagBoardType> implements WireEnum {
    private static final /* synthetic */ ETagBoardType[] $VALUES = null;
    public static final ProtoAdapter<ETagBoardType> ADAPTER = null;
    public static final ETagBoardType E_TAG_BOARD_ACTIVE = null;
    public static final ETagBoardType E_TAG_BOARD_INFLUENCE = null;
    public static final ETagBoardType E_TAG_BOARD_NONE = null;
    public static final ETagBoardType UNRECOGNIZED = null;
    private final int value;

    static {
        ETagBoardType r0 = new ETagBoardType("E_TAG_BOARD_NONE", 0, 0);
        E_TAG_BOARD_NONE = r0;
        ETagBoardType r1 = new ETagBoardType("E_TAG_BOARD_INFLUENCE", 1, 1);
        E_TAG_BOARD_INFLUENCE = r1;
        ETagBoardType r3 = new ETagBoardType("E_TAG_BOARD_ACTIVE", 2, 2);
        E_TAG_BOARD_ACTIVE = r3;
        ETagBoardType r5 = new ETagBoardType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ETagBoardType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ETagBoardType.class);
    }

    private ETagBoardType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ETagBoardType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return E_TAG_BOARD_ACTIVE;
    L12:
        return E_TAG_BOARD_INFLUENCE;
    L14:
        return E_TAG_BOARD_NONE;
    }

    public static ETagBoardType valueOf(String r1) {
        return (ETagBoardType) Enum.valueOf(ETagBoardType.class, r1);
    }

    public static ETagBoardType[] values() {
        return (ETagBoardType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
