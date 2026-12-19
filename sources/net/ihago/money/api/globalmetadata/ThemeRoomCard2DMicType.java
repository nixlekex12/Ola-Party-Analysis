package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ThemeRoomCard2DMicType extends Enum<ThemeRoomCard2DMicType> implements WireEnum {
    private static final /* synthetic */ ThemeRoomCard2DMicType[] $VALUES = null;
    public static final ProtoAdapter<ThemeRoomCard2DMicType> ADAPTER = null;
    public static final ThemeRoomCard2DMicType ThemeRoomCard2DMicTypeNone = null;
    public static final ThemeRoomCard2DMicType ThemeRoomCard2DMicTypeNormal = null;
    public static final ThemeRoomCard2DMicType ThemeRoomCard2DMicTypeRock = null;
    public static final ThemeRoomCard2DMicType UNRECOGNIZED = null;
    private final int value;

    static {
        ThemeRoomCard2DMicType r0 = new ThemeRoomCard2DMicType("ThemeRoomCard2DMicTypeNone", 0, 0);
        ThemeRoomCard2DMicTypeNone = r0;
        ThemeRoomCard2DMicType r1 = new ThemeRoomCard2DMicType("ThemeRoomCard2DMicTypeNormal", 1, 1);
        ThemeRoomCard2DMicTypeNormal = r1;
        ThemeRoomCard2DMicType r3 = new ThemeRoomCard2DMicType("ThemeRoomCard2DMicTypeRock", 2, 2);
        ThemeRoomCard2DMicTypeRock = r3;
        ThemeRoomCard2DMicType r5 = new ThemeRoomCard2DMicType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ThemeRoomCard2DMicType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ThemeRoomCard2DMicType.class);
    }

    private ThemeRoomCard2DMicType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ThemeRoomCard2DMicType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return ThemeRoomCard2DMicTypeRock;
    L12:
        return ThemeRoomCard2DMicTypeNormal;
    L14:
        return ThemeRoomCard2DMicTypeNone;
    }

    public static ThemeRoomCard2DMicType valueOf(String r1) {
        return (ThemeRoomCard2DMicType) Enum.valueOf(ThemeRoomCard2DMicType.class, r1);
    }

    public static ThemeRoomCard2DMicType[] values() {
        return (ThemeRoomCard2DMicType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
