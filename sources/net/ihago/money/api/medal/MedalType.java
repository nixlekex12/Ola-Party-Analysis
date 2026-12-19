package net.ihago.money.api.medal;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MedalType extends Enum<MedalType> implements WireEnum {
    private static final /* synthetic */ MedalType[] $VALUES = null;
    public static final ProtoAdapter<MedalType> ADAPTER = null;
    public static final MedalType CHARM1 = null;
    public static final MedalType CHARM2 = null;
    public static final MedalType CHARM3 = null;
    public static final MedalType CHARM4 = null;
    public static final MedalType DAILY_TASK = null;
    public static final MedalType DAREN = null;
    public static final MedalType FAMILYPK = null;
    public static final MedalType NONE = null;
    public static final MedalType PRIVILEGE = null;
    public static final MedalType RAMADAN1 = null;
    public static final MedalType RAMADAN2 = null;
    public static final MedalType RAMADAN3 = null;
    public static final MedalType UNRECOGNIZED = null;
    private final int value;

    static {
        MedalType r0 = new MedalType("NONE", 0, 0);
        NONE = r0;
        MedalType r1 = new MedalType("DAILY_TASK", 1, 1);
        DAILY_TASK = r1;
        MedalType r3 = new MedalType("FAMILYPK", 2, 2);
        FAMILYPK = r3;
        MedalType r5 = new MedalType("PRIVILEGE", 3, 3);
        PRIVILEGE = r5;
        MedalType r7 = new MedalType("CHARM1", 4, 4);
        CHARM1 = r7;
        MedalType r9 = new MedalType("CHARM2", 5, 5);
        CHARM2 = r9;
        MedalType r11 = new MedalType("CHARM3", 6, 6);
        CHARM3 = r11;
        MedalType r13 = new MedalType("CHARM4", 7, 7);
        CHARM4 = r13;
        MedalType r15 = new MedalType("DAREN", 8, 8);
        DAREN = r15;
        MedalType r14 = new MedalType("RAMADAN1", 9, 9);
        RAMADAN1 = r14;
        MedalType r12 = new MedalType("RAMADAN2", 10, 10);
        RAMADAN2 = r12;
        MedalType r10 = new MedalType("RAMADAN3", 11, 11);
        RAMADAN3 = r10;
        MedalType r8 = new MedalType("UNRECOGNIZED", 12, -1);
        UNRECOGNIZED = r8;
        $VALUES = new MedalType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(MedalType.class);
    }

    private MedalType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MedalType fromValue(int r0) {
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
        return RAMADAN3;
    L8:
        return RAMADAN2;
    L10:
        return RAMADAN1;
    L12:
        return DAREN;
    L14:
        return CHARM4;
    L16:
        return CHARM3;
    L18:
        return CHARM2;
    L20:
        return CHARM1;
    L22:
        return PRIVILEGE;
    L24:
        return FAMILYPK;
    L26:
        return DAILY_TASK;
    L28:
        return NONE;
    }

    public static MedalType valueOf(String r1) {
        return (MedalType) Enum.valueOf(MedalType.class, r1);
    }

    public static MedalType[] values() {
        return (MedalType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
