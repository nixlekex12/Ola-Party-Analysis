package net.ihago.money.api.matchpoint;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EPointStatus extends Enum<EPointStatus> implements WireEnum {
    private static final /* synthetic */ EPointStatus[] $VALUES = null;
    public static final ProtoAdapter<EPointStatus> ADAPTER = null;
    public static final EPointStatus EPointStatus_Defend = null;
    public static final EPointStatus EPointStatus_End_Defend = null;
    public static final EPointStatus EPointStatus_End_Defend_By_Limit = null;
    public static final EPointStatus EPointStatus_End_Overtake = null;
    public static final EPointStatus EPointStatus_End_Overtake_By_Limit = null;
    public static final EPointStatus EPointStatus_End_Overtake_By_Random = null;
    public static final EPointStatus EPointStatus_Finish_Defend = null;
    public static final EPointStatus EPointStatus_Finish_Overtake = null;
    public static final EPointStatus EPointStatus_None = null;
    public static final EPointStatus EPointStatus_Overtake = null;
    public static final EPointStatus EPointStatus_Trigger_Room_Spoil = null;
    public static final EPointStatus EPointStatus_Trigger_Spoil = null;
    public static final EPointStatus UNRECOGNIZED = null;
    private final int value;

    static {
        EPointStatus r0 = new EPointStatus("EPointStatus_None", 0, 0);
        EPointStatus_None = r0;
        EPointStatus r1 = new EPointStatus("EPointStatus_Overtake", 1, 11);
        EPointStatus_Overtake = r1;
        EPointStatus r3 = new EPointStatus("EPointStatus_Finish_Overtake", 2, 12);
        EPointStatus_Finish_Overtake = r3;
        EPointStatus r6 = new EPointStatus("EPointStatus_End_Overtake", 3, 13);
        EPointStatus_End_Overtake = r6;
        EPointStatus r9 = new EPointStatus("EPointStatus_End_Overtake_By_Random", 4, 14);
        EPointStatus_End_Overtake_By_Random = r9;
        EPointStatus r12 = new EPointStatus("EPointStatus_End_Overtake_By_Limit", 5, 15);
        EPointStatus_End_Overtake_By_Limit = r12;
        EPointStatus r13 = new EPointStatus("EPointStatus_Defend", 6, 21);
        EPointStatus_Defend = r13;
        EPointStatus r10 = new EPointStatus("EPointStatus_Finish_Defend", 7, 22);
        EPointStatus_Finish_Defend = r10;
        EPointStatus r7 = new EPointStatus("EPointStatus_End_Defend", 8, 23);
        EPointStatus_End_Defend = r7;
        EPointStatus r4 = new EPointStatus("EPointStatus_End_Defend_By_Limit", 9, 24);
        EPointStatus_End_Defend_By_Limit = r4;
        EPointStatus r2 = new EPointStatus("EPointStatus_Trigger_Spoil", 10, 30);
        EPointStatus_Trigger_Spoil = r2;
        EPointStatus r11 = new EPointStatus("EPointStatus_Trigger_Room_Spoil", 11, 40);
        EPointStatus_Trigger_Room_Spoil = r11;
        EPointStatus r14 = new EPointStatus("UNRECOGNIZED", 12, -1);
        UNRECOGNIZED = r14;
        $VALUES = new EPointStatus[]{r0, r1, r3, r6, r9, r12, r13, r10, r7, r4, r2, r11, r14};
        ADAPTER = ProtoAdapter.newEnumAdapter(EPointStatus.class);
    }

    private EPointStatus(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EPointStatus fromValue(int r1) {
        if (r1 == 0) goto L34;
        if (r1 == 30) goto L32;
        if (r1 == 40) goto L30;
        switch(r1) {
            case 11: goto L28;
            case 12: goto L26;
            case 13: goto L24;
            case 14: goto L22;
            case 15: goto L20;
            default: goto L8;
        };
    L8:
        switch(r1) {
            case 21: goto L18;
            case 22: goto L16;
            case 23: goto L14;
            case 24: goto L12;
            default: goto L10;
        };
    L10:
        return UNRECOGNIZED;
    L12:
        return EPointStatus_End_Defend_By_Limit;
    L14:
        return EPointStatus_End_Defend;
    L16:
        return EPointStatus_Finish_Defend;
    L18:
        return EPointStatus_Defend;
    L20:
        return EPointStatus_End_Overtake_By_Limit;
    L22:
        return EPointStatus_End_Overtake_By_Random;
    L24:
        return EPointStatus_End_Overtake;
    L26:
        return EPointStatus_Finish_Overtake;
    L28:
        return EPointStatus_Overtake;
    L30:
        return EPointStatus_Trigger_Room_Spoil;
    L32:
        return EPointStatus_Trigger_Spoil;
    L34:
        return EPointStatus_None;
    }

    public static EPointStatus valueOf(String r1) {
        return (EPointStatus) Enum.valueOf(EPointStatus.class, r1);
    }

    public static EPointStatus[] values() {
        return (EPointStatus[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
