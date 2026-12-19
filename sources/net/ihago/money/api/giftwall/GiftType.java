package net.ihago.money.api.giftwall;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GiftType extends Enum<GiftType> implements WireEnum {
    private static final /* synthetic */ GiftType[] $VALUES = null;
    public static final ProtoAdapter<GiftType> ADAPTER = null;
    public static final GiftType GiftTypeActivity = null;
    public static final GiftType GiftTypeLucky = null;
    public static final GiftType GiftTypeNone = null;
    public static final GiftType GiftTypeNormal = null;
    public static final GiftType GiftTypePrivilege = null;
    public static final GiftType GiftTypeTurntable = null;
    public static final GiftType UNRECOGNIZED = null;
    private final int value;

    static {
        GiftType r0 = new GiftType("GiftTypeNone", 0, 0);
        GiftTypeNone = r0;
        GiftType r1 = new GiftType("GiftTypeNormal", 1, 1);
        GiftTypeNormal = r1;
        GiftType r3 = new GiftType("GiftTypeLucky", 2, 2);
        GiftTypeLucky = r3;
        GiftType r5 = new GiftType("GiftTypeTurntable", 3, 3);
        GiftTypeTurntable = r5;
        GiftType r7 = new GiftType("GiftTypePrivilege", 4, 4);
        GiftTypePrivilege = r7;
        GiftType r9 = new GiftType("GiftTypeActivity", 5, 5);
        GiftTypeActivity = r9;
        GiftType r11 = new GiftType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new GiftType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(GiftType.class);
    }

    private GiftType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GiftType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return GiftTypeActivity;
    L18:
        return GiftTypePrivilege;
    L20:
        return GiftTypeTurntable;
    L22:
        return GiftTypeLucky;
    L24:
        return GiftTypeNormal;
    L26:
        return GiftTypeNone;
    }

    public static GiftType valueOf(String r1) {
        return (GiftType) Enum.valueOf(GiftType.class, r1);
    }

    public static GiftType[] values() {
        return (GiftType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
