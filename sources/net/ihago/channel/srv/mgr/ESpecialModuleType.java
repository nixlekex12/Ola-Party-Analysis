package net.ihago.channel.srv.mgr;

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
        ESpecialModuleType r11 = new ESpecialModuleType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new ESpecialModuleType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(ESpecialModuleType.class);
    }

    private ESpecialModuleType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ESpecialModuleType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return PlaceHolder;
    L18:
        return OtherApp;
    L20:
        return FollowNotice;
    L22:
        return Charisma;
    L24:
        return QuickJoin;
    L26:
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
