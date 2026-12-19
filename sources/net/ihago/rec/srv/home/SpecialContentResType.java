package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SpecialContentResType extends Enum<SpecialContentResType> implements WireEnum {
    private static final /* synthetic */ SpecialContentResType[] $VALUES = null;
    public static final ProtoAdapter<SpecialContentResType> ADAPTER = null;
    public static final SpecialContentResType GetHomeChannels = null;
    public static final SpecialContentResType ResTypeNone = null;
    public static final SpecialContentResType UNRECOGNIZED = null;
    private final int value;

    static {
        SpecialContentResType r0 = new SpecialContentResType("ResTypeNone", 0, 0);
        ResTypeNone = r0;
        SpecialContentResType r1 = new SpecialContentResType("GetHomeChannels", 1, 1);
        GetHomeChannels = r1;
        SpecialContentResType r3 = new SpecialContentResType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new SpecialContentResType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(SpecialContentResType.class);
    }

    private SpecialContentResType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SpecialContentResType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return GetHomeChannels;
    L10:
        return ResTypeNone;
    }

    public static SpecialContentResType valueOf(String r1) {
        return (SpecialContentResType) Enum.valueOf(SpecialContentResType.class, r1);
    }

    public static SpecialContentResType[] values() {
        return (SpecialContentResType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
