package net.ihago.ktv.api.search;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SingerType extends Enum<SingerType> implements WireEnum {
    private static final /* synthetic */ SingerType[] $VALUES = null;
    public static final ProtoAdapter<SingerType> ADAPTER = null;
    public static final SingerType UNRECOGNIZED = null;
    public static final SingerType kSingerTypeAll = null;
    public static final SingerType kSingerTypeBand = null;
    public static final SingerType kSingerTypeFemale = null;
    public static final SingerType kSingerTypeMale = null;
    private final int value;

    static {
        SingerType r0 = new SingerType("kSingerTypeMale", 0, 0);
        kSingerTypeMale = r0;
        SingerType r1 = new SingerType("kSingerTypeFemale", 1, 1);
        kSingerTypeFemale = r1;
        SingerType r3 = new SingerType("kSingerTypeBand", 2, 2);
        kSingerTypeBand = r3;
        SingerType r5 = new SingerType("kSingerTypeAll", 3, 10);
        kSingerTypeAll = r5;
        SingerType r7 = new SingerType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new SingerType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(SingerType.class);
    }

    private SingerType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SingerType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 10) goto L12;
        return UNRECOGNIZED;
    L12:
        return kSingerTypeAll;
    L14:
        return kSingerTypeBand;
    L16:
        return kSingerTypeFemale;
    L18:
        return kSingerTypeMale;
    }

    public static SingerType valueOf(String r1) {
        return (SingerType) Enum.valueOf(SingerType.class, r1);
    }

    public static SingerType[] values() {
        return (SingerType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
