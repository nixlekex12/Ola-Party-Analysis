package net.ihago.inform.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ERoomOprType extends Enum<ERoomOprType> implements WireEnum {
    private static final /* synthetic */ ERoomOprType[] $VALUES = null;
    public static final ProtoAdapter<ERoomOprType> ADAPTER = null;
    public static final ERoomOprType E_ROOM_OPR_TYPE_BAN = null;
    public static final ERoomOprType E_ROOM_OPR_TYPE_CLEAR_COVER = null;
    public static final ERoomOprType E_ROOM_OPR_TYPE_CLEAR_NAME = null;
    public static final ERoomOprType E_ROOM_OPR_TYPE_NONE = null;
    public static final ERoomOprType E_ROOM_OPR_TYPE_RESTORE_NAME = null;
    public static final ERoomOprType E_ROOM_OPR_TYPE_UNBAN = null;
    public static final ERoomOprType E_ROOM_OPR_TYPE_UN_RECOMMEND = null;
    public static final ERoomOprType UNRECOGNIZED = null;
    private final int value;

    static {
        ERoomOprType r0 = new ERoomOprType("E_ROOM_OPR_TYPE_NONE", 0, 0);
        E_ROOM_OPR_TYPE_NONE = r0;
        ERoomOprType r1 = new ERoomOprType("E_ROOM_OPR_TYPE_UN_RECOMMEND", 1, 1);
        E_ROOM_OPR_TYPE_UN_RECOMMEND = r1;
        ERoomOprType r3 = new ERoomOprType("E_ROOM_OPR_TYPE_BAN", 2, 2);
        E_ROOM_OPR_TYPE_BAN = r3;
        ERoomOprType r5 = new ERoomOprType("E_ROOM_OPR_TYPE_UNBAN", 3, 3);
        E_ROOM_OPR_TYPE_UNBAN = r5;
        ERoomOprType r7 = new ERoomOprType("E_ROOM_OPR_TYPE_CLEAR_NAME", 4, 4);
        E_ROOM_OPR_TYPE_CLEAR_NAME = r7;
        ERoomOprType r9 = new ERoomOprType("E_ROOM_OPR_TYPE_RESTORE_NAME", 5, 5);
        E_ROOM_OPR_TYPE_RESTORE_NAME = r9;
        ERoomOprType r11 = new ERoomOprType("E_ROOM_OPR_TYPE_CLEAR_COVER", 6, 6);
        E_ROOM_OPR_TYPE_CLEAR_COVER = r11;
        ERoomOprType r13 = new ERoomOprType("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new ERoomOprType[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(ERoomOprType.class);
    }

    private ERoomOprType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ERoomOprType fromValue(int r0) {
        switch(r0) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return E_ROOM_OPR_TYPE_CLEAR_COVER;
    L8:
        return E_ROOM_OPR_TYPE_RESTORE_NAME;
    L10:
        return E_ROOM_OPR_TYPE_CLEAR_NAME;
    L12:
        return E_ROOM_OPR_TYPE_UNBAN;
    L14:
        return E_ROOM_OPR_TYPE_BAN;
    L16:
        return E_ROOM_OPR_TYPE_UN_RECOMMEND;
    L18:
        return E_ROOM_OPR_TYPE_NONE;
    }

    public static ERoomOprType valueOf(String r1) {
        return (ERoomOprType) Enum.valueOf(ERoomOprType.class, r1);
    }

    public static ERoomOprType[] values() {
        return (ERoomOprType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
