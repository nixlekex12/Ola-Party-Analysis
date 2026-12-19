package net.ihago.money.api.inshow;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum InshowType extends Enum<InshowType> implements WireEnum {
    private static final /* synthetic */ InshowType[] $VALUES = null;
    public static final ProtoAdapter<InshowType> ADAPTER = null;
    public static final InshowType CHARM1 = null;
    public static final InshowType CHARM2 = null;
    public static final InshowType CHARM3 = null;
    public static final InshowType CHARM4 = null;
    public static final InshowType DAILY = null;
    public static final InshowType DAREN = null;
    public static final InshowType FAMILY = null;
    public static final InshowType NONE = null;
    public static final InshowType PRIVILEGE = null;
    public static final InshowType RAMADAN1 = null;
    public static final InshowType RAMADAN2 = null;
    public static final InshowType RAMADAN3 = null;
    public static final InshowType UNRECOGNIZED = null;
    private final int value;

    static {
        InshowType r0 = new InshowType("NONE", 0, 0);
        NONE = r0;
        InshowType r1 = new InshowType("DAILY", 1, 1);
        DAILY = r1;
        InshowType r3 = new InshowType("FAMILY", 2, 2);
        FAMILY = r3;
        InshowType r5 = new InshowType("PRIVILEGE", 3, 3);
        PRIVILEGE = r5;
        InshowType r7 = new InshowType("CHARM1", 4, 4);
        CHARM1 = r7;
        InshowType r9 = new InshowType("CHARM2", 5, 5);
        CHARM2 = r9;
        InshowType r11 = new InshowType("CHARM3", 6, 6);
        CHARM3 = r11;
        InshowType r13 = new InshowType("CHARM4", 7, 7);
        CHARM4 = r13;
        InshowType r15 = new InshowType("DAREN", 8, 8);
        DAREN = r15;
        InshowType r14 = new InshowType("RAMADAN1", 9, 9);
        RAMADAN1 = r14;
        InshowType r12 = new InshowType("RAMADAN2", 10, 10);
        RAMADAN2 = r12;
        InshowType r10 = new InshowType("RAMADAN3", 11, 11);
        RAMADAN3 = r10;
        InshowType r8 = new InshowType("UNRECOGNIZED", 12, -1);
        UNRECOGNIZED = r8;
        $VALUES = new InshowType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(InshowType.class);
    }

    private InshowType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static InshowType fromValue(int r0) {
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
        return FAMILY;
    L26:
        return DAILY;
    L28:
        return NONE;
    }

    public static InshowType valueOf(String r1) {
        return (InshowType) Enum.valueOf(InshowType.class, r1);
    }

    public static InshowType[] values() {
        return (InshowType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
