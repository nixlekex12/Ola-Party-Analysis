package net.ihago.ymicro.srv.fmgrowup;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum DataBoardType extends Enum<DataBoardType> implements WireEnum {
    private static final /* synthetic */ DataBoardType[] $VALUES = null;
    public static final ProtoAdapter<DataBoardType> ADAPTER = null;
    public static final DataBoardType DATA_ACT_CNT = null;
    public static final DataBoardType DATA_CHAN_CNT = null;
    public static final DataBoardType DATA_INVITATION_CNT = null;
    public static final DataBoardType DATA_INVITATION_SENDER_CNT = null;
    public static final DataBoardType DATA_JOIN_CNT = null;
    public static final DataBoardType DATA_LEAVE_CNT = null;
    public static final DataBoardType DATA_NONE = null;
    public static final DataBoardType DATA_ROOM_PER_CAPITA_TIME = null;
    public static final DataBoardType DATA_ROOM_TIME = null;
    public static final DataBoardType DATA_ROOM_USER_CONT = null;
    public static final DataBoardType DATA_SENDER_CNT = null;
    public static final DataBoardType DATA_SENDMSG_CNT = null;
    public static final DataBoardType UNRECOGNIZED = null;
    private final int value;

    static {
        DataBoardType r0 = new DataBoardType("DATA_NONE", 0, 0);
        DATA_NONE = r0;
        DataBoardType r1 = new DataBoardType("DATA_JOIN_CNT", 1, 1);
        DATA_JOIN_CNT = r1;
        DataBoardType r3 = new DataBoardType("DATA_LEAVE_CNT", 2, 2);
        DATA_LEAVE_CNT = r3;
        DataBoardType r5 = new DataBoardType("DATA_CHAN_CNT", 3, 3);
        DATA_CHAN_CNT = r5;
        DataBoardType r7 = new DataBoardType("DATA_ACT_CNT", 4, 4);
        DATA_ACT_CNT = r7;
        DataBoardType r9 = new DataBoardType("DATA_SENDER_CNT", 5, 5);
        DATA_SENDER_CNT = r9;
        DataBoardType r11 = new DataBoardType("DATA_SENDMSG_CNT", 6, 6);
        DATA_SENDMSG_CNT = r11;
        DataBoardType r13 = new DataBoardType("DATA_INVITATION_SENDER_CNT", 7, 7);
        DATA_INVITATION_SENDER_CNT = r13;
        DataBoardType r15 = new DataBoardType("DATA_INVITATION_CNT", 8, 8);
        DATA_INVITATION_CNT = r15;
        DataBoardType r14 = new DataBoardType("DATA_ROOM_TIME", 9, 9);
        DATA_ROOM_TIME = r14;
        DataBoardType r12 = new DataBoardType("DATA_ROOM_USER_CONT", 10, 10);
        DATA_ROOM_USER_CONT = r12;
        DataBoardType r10 = new DataBoardType("DATA_ROOM_PER_CAPITA_TIME", 11, 11);
        DATA_ROOM_PER_CAPITA_TIME = r10;
        DataBoardType r8 = new DataBoardType("UNRECOGNIZED", 12, -1);
        UNRECOGNIZED = r8;
        $VALUES = new DataBoardType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(DataBoardType.class);
    }

    private DataBoardType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static DataBoardType fromValue(int r0) {
        switch(r0) {
            case 0: goto L28;
            case 1: goto L26;
            case 2: goto L24;
            case 3: goto L22;
            case 4: goto L20;
            case 5: goto L18;
            case 6: goto L16;
            case 7: goto L14;
            case 8: goto L12;
            case 9: goto L10;
            case 10: goto L8;
            case 11: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return DATA_ROOM_PER_CAPITA_TIME;
    L8:
        return DATA_ROOM_USER_CONT;
    L10:
        return DATA_ROOM_TIME;
    L12:
        return DATA_INVITATION_CNT;
    L14:
        return DATA_INVITATION_SENDER_CNT;
    L16:
        return DATA_SENDMSG_CNT;
    L18:
        return DATA_SENDER_CNT;
    L20:
        return DATA_ACT_CNT;
    L22:
        return DATA_CHAN_CNT;
    L24:
        return DATA_LEAVE_CNT;
    L26:
        return DATA_JOIN_CNT;
    L28:
        return DATA_NONE;
    }

    public static DataBoardType valueOf(String r1) {
        return (DataBoardType) Enum.valueOf(DataBoardType.class, r1);
    }

    public static DataBoardType[] values() {
        return (DataBoardType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
