package net.ihago.room.srv.teamupmatch;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RetCode extends Enum<RetCode> implements WireEnum {
    private static final /* synthetic */ RetCode[] $VALUES = null;
    public static final ProtoAdapter<RetCode> ADAPTER = null;
    public static final RetCode CODE_OK = null;
    public static final RetCode RetCode_AlreadyDismissed = null;
    public static final RetCode RetCode_AlreadyInTeam = null;
    public static final RetCode RetCode_NoSeat = null;
    public static final RetCode RetCode_NotInRoom = null;
    public static final RetCode RetCode_NotInSameRegion = null;
    public static final RetCode RetCode_NotInTeam = null;
    public static final RetCode UNRECOGNIZED = null;
    private final int value;

    static {
        RetCode r0 = new RetCode("CODE_OK", 0, 0);
        CODE_OK = r0;
        RetCode r1 = new RetCode("RetCode_AlreadyInTeam", 1, 4001);
        RetCode_AlreadyInTeam = r1;
        RetCode r3 = new RetCode("RetCode_NotInRoom", 2, 4002);
        RetCode_NotInRoom = r3;
        RetCode r5 = new RetCode("RetCode_NoSeat", 3, 4003);
        RetCode_NoSeat = r5;
        RetCode r7 = new RetCode("RetCode_AlreadyDismissed", 4, 4004);
        RetCode_AlreadyDismissed = r7;
        RetCode r9 = new RetCode("RetCode_NotInTeam", 5, 4005);
        RetCode_NotInTeam = r9;
        RetCode r11 = new RetCode("RetCode_NotInSameRegion", 6, 4006);
        RetCode_NotInSameRegion = r11;
        RetCode r13 = new RetCode("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new RetCode[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(RetCode.class);
    }

    private RetCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RetCode fromValue(int r0) {
        if (r0 == 0) goto L19;
        switch(r0) {
            case 4001: goto L17;
            case 4002: goto L15;
            case 4003: goto L13;
            case 4004: goto L11;
            case 4005: goto L9;
            case 4006: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return RetCode_NotInSameRegion;
    L9:
        return RetCode_NotInTeam;
    L11:
        return RetCode_AlreadyDismissed;
    L13:
        return RetCode_NoSeat;
    L15:
        return RetCode_NotInRoom;
    L17:
        return RetCode_AlreadyInTeam;
    L19:
        return CODE_OK;
    }

    public static RetCode valueOf(String r1) {
        return (RetCode) Enum.valueOf(RetCode.class, r1);
    }

    public static RetCode[] values() {
        return (RetCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
