package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum AcrossRecomType extends Enum<AcrossRecomType> implements WireEnum {
    private static final /* synthetic */ AcrossRecomType[] $VALUES = null;
    public static final AcrossRecomType ACROSS_RECOM_TYPE_CITY = null;
    public static final AcrossRecomType ACROSS_RECOM_TYPE_FOLLOW = null;
    public static final AcrossRecomType ACROSS_RECOM_TYPE_NONE = null;
    public static final AcrossRecomType ACROSS_RECOM_TYPE_PLAY = null;
    public static final ProtoAdapter<AcrossRecomType> ADAPTER = null;
    public static final AcrossRecomType UNRECOGNIZED = null;
    private final int value;

    static {
        AcrossRecomType r0 = new AcrossRecomType("ACROSS_RECOM_TYPE_NONE", 0, 0);
        ACROSS_RECOM_TYPE_NONE = r0;
        AcrossRecomType r1 = new AcrossRecomType("ACROSS_RECOM_TYPE_FOLLOW", 1, 1);
        ACROSS_RECOM_TYPE_FOLLOW = r1;
        AcrossRecomType r3 = new AcrossRecomType("ACROSS_RECOM_TYPE_PLAY", 2, 2);
        ACROSS_RECOM_TYPE_PLAY = r3;
        AcrossRecomType r5 = new AcrossRecomType("ACROSS_RECOM_TYPE_CITY", 3, 3);
        ACROSS_RECOM_TYPE_CITY = r5;
        AcrossRecomType r7 = new AcrossRecomType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new AcrossRecomType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(AcrossRecomType.class);
    }

    private AcrossRecomType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AcrossRecomType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return ACROSS_RECOM_TYPE_CITY;
    L14:
        return ACROSS_RECOM_TYPE_PLAY;
    L16:
        return ACROSS_RECOM_TYPE_FOLLOW;
    L18:
        return ACROSS_RECOM_TYPE_NONE;
    }

    public static AcrossRecomType valueOf(String r1) {
        return (AcrossRecomType) Enum.valueOf(AcrossRecomType.class, r1);
    }

    public static AcrossRecomType[] values() {
        return (AcrossRecomType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
