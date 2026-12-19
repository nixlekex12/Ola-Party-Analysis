package net.ihago.room.api.bigemoji;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ETabType extends Enum<ETabType> implements WireEnum {
    private static final /* synthetic */ ETabType[] $VALUES = null;
    public static final ProtoAdapter<ETabType> ADAPTER = null;
    public static final ETabType ETabAD = null;
    public static final ETabType ETabAct = null;
    public static final ETabType ETabFree = null;
    public static final ETabType ETabInteract = null;
    public static final ETabType ETabNoble = null;
    public static final ETabType ETabTheme = null;
    public static final ETabType ETabTypeNone = null;
    public static final ETabType ETabVIP = null;
    public static final ETabType UNRECOGNIZED = null;
    private final int value;

    static {
        ETabType r0 = new ETabType("ETabTypeNone", 0, 0);
        ETabTypeNone = r0;
        ETabType r1 = new ETabType("ETabFree", 1, 1);
        ETabFree = r1;
        ETabType r3 = new ETabType("ETabVIP", 2, 2);
        ETabVIP = r3;
        ETabType r5 = new ETabType("ETabNoble", 3, 3);
        ETabNoble = r5;
        ETabType r7 = new ETabType("ETabAct", 4, 4);
        ETabAct = r7;
        ETabType r9 = new ETabType("ETabTheme", 5, 5);
        ETabTheme = r9;
        ETabType r11 = new ETabType("ETabInteract", 6, 6);
        ETabInteract = r11;
        ETabType r13 = new ETabType("ETabAD", 7, 7);
        ETabAD = r13;
        ETabType r15 = new ETabType("UNRECOGNIZED", 8, -1);
        UNRECOGNIZED = r15;
        $VALUES = new ETabType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
        ADAPTER = ProtoAdapter.newEnumAdapter(ETabType.class);
    }

    private ETabType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ETabType fromValue(int r0) {
        switch(r0) {
            case 0: goto L20;
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return ETabAD;
    L8:
        return ETabInteract;
    L10:
        return ETabTheme;
    L12:
        return ETabAct;
    L14:
        return ETabNoble;
    L16:
        return ETabVIP;
    L18:
        return ETabFree;
    L20:
        return ETabTypeNone;
    }

    public static ETabType valueOf(String r1) {
        return (ETabType) Enum.valueOf(ETabType.class, r1);
    }

    public static ETabType[] values() {
        return (ETabType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
