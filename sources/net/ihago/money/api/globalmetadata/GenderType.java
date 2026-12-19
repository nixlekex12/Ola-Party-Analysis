package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum GenderType extends Enum<GenderType> implements WireEnum {
    private static final /* synthetic */ GenderType[] $VALUES = null;
    public static final ProtoAdapter<GenderType> ADAPTER = null;
    public static final GenderType GenderTypeAll = null;
    public static final GenderType GenderTypeFemale = null;
    public static final GenderType GenderTypeMale = null;
    public static final GenderType GenderTypeNone = null;
    public static final GenderType UNRECOGNIZED = null;
    private final int value;

    static {
        GenderType r0 = new GenderType("GenderTypeNone", 0, 0);
        GenderTypeNone = r0;
        GenderType r1 = new GenderType("GenderTypeMale", 1, 1);
        GenderTypeMale = r1;
        GenderType r3 = new GenderType("GenderTypeFemale", 2, 2);
        GenderTypeFemale = r3;
        GenderType r5 = new GenderType("GenderTypeAll", 3, 3);
        GenderTypeAll = r5;
        GenderType r7 = new GenderType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new GenderType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(GenderType.class);
    }

    private GenderType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GenderType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return GenderTypeAll;
    L14:
        return GenderTypeFemale;
    L16:
        return GenderTypeMale;
    L18:
        return GenderTypeNone;
    }

    public static GenderType valueOf(String r1) {
        return (GenderType) Enum.valueOf(GenderType.class, r1);
    }

    public static GenderType[] values() {
        return (GenderType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
