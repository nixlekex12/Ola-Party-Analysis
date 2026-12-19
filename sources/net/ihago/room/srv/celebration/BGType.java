package net.ihago.room.srv.celebration;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum BGType extends Enum<BGType> implements WireEnum {
    private static final /* synthetic */ BGType[] $VALUES = null;
    public static final ProtoAdapter<BGType> ADAPTER = null;
    public static final BGType BGTypeCustomized = null;
    public static final BGType BGTypeNone = null;
    public static final BGType BgTypeBirthDay = null;
    public static final BGType BgTypeParty = null;
    public static final BGType BgTypeWedding = null;
    public static final BGType UNRECOGNIZED = null;
    private final int value;

    static {
        BGType r0 = new BGType("BGTypeNone", 0, 0);
        BGTypeNone = r0;
        BGType r1 = new BGType("BgTypeBirthDay", 1, 1);
        BgTypeBirthDay = r1;
        BGType r3 = new BGType("BgTypeWedding", 2, 2);
        BgTypeWedding = r3;
        BGType r5 = new BGType("BgTypeParty", 3, 3);
        BgTypeParty = r5;
        BGType r7 = new BGType("BGTypeCustomized", 4, 9999);
        BGTypeCustomized = r7;
        BGType r9 = new BGType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new BGType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(BGType.class);
    }

    private BGType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BGType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 9999) goto L14;
        return UNRECOGNIZED;
    L14:
        return BGTypeCustomized;
    L16:
        return BgTypeParty;
    L18:
        return BgTypeWedding;
    L20:
        return BgTypeBirthDay;
    L22:
        return BGTypeNone;
    }

    public static BGType valueOf(String r1) {
        return (BGType) Enum.valueOf(BGType.class, r1);
    }

    public static BGType[] values() {
        return (BGType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
