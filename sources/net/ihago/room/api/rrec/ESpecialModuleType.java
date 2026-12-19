package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ESpecialModuleType extends Enum<ESpecialModuleType> implements WireEnum {
    private static final /* synthetic */ ESpecialModuleType[] $VALUES = null;
    public static final ProtoAdapter<ESpecialModuleType> ADAPTER = null;
    public static final ESpecialModuleType Charisma = null;
    public static final ESpecialModuleType FollowNotice = null;
    public static final ESpecialModuleType NoType = null;
    public static final ESpecialModuleType OtherApp = null;
    public static final ESpecialModuleType PlaceHolder = null;
    public static final ESpecialModuleType QuickJoin = null;
    public static final ESpecialModuleType UNRECOGNIZED = null;
    public static final ESpecialModuleType WeMeetDiversion = null;
    private final int value;

    static {
        ESpecialModuleType r0 = new ESpecialModuleType("NoType", 0, 0);
        NoType = r0;
        ESpecialModuleType r1 = new ESpecialModuleType("QuickJoin", 1, 1);
        QuickJoin = r1;
        ESpecialModuleType r3 = new ESpecialModuleType("Charisma", 2, 2);
        Charisma = r3;
        ESpecialModuleType r5 = new ESpecialModuleType("FollowNotice", 3, 3);
        FollowNotice = r5;
        ESpecialModuleType r7 = new ESpecialModuleType("OtherApp", 4, 4);
        OtherApp = r7;
        ESpecialModuleType r9 = new ESpecialModuleType("PlaceHolder", 5, 5);
        PlaceHolder = r9;
        ESpecialModuleType r11 = new ESpecialModuleType("WeMeetDiversion", 6, 6);
        WeMeetDiversion = r11;
        ESpecialModuleType r13 = new ESpecialModuleType("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new ESpecialModuleType[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(ESpecialModuleType.class);
    }

    private ESpecialModuleType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ESpecialModuleType fromValue(int r0) {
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
        return WeMeetDiversion;
    L8:
        return PlaceHolder;
    L10:
        return OtherApp;
    L12:
        return FollowNotice;
    L14:
        return Charisma;
    L16:
        return QuickJoin;
    L18:
        return NoType;
    }

    public static ESpecialModuleType valueOf(String r1) {
        return (ESpecialModuleType) Enum.valueOf(ESpecialModuleType.class, r1);
    }

    public static ESpecialModuleType[] values() {
        return (ESpecialModuleType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
