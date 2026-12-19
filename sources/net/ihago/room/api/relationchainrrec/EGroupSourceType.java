package net.ihago.room.api.relationchainrrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EGroupSourceType extends Enum<EGroupSourceType> implements WireEnum {
    private static final /* synthetic */ EGroupSourceType[] $VALUES = null;
    public static final ProtoAdapter<EGroupSourceType> ADAPTER = null;
    public static final EGroupSourceType EGGT_DISCOVERPEOPLE = null;
    public static final EGroupSourceType EGGT_NONE = null;
    public static final EGroupSourceType UNRECOGNIZED = null;
    private final int value;

    static {
        EGroupSourceType r0 = new EGroupSourceType("EGGT_NONE", 0, 0);
        EGGT_NONE = r0;
        EGroupSourceType r1 = new EGroupSourceType("EGGT_DISCOVERPEOPLE", 1, 1);
        EGGT_DISCOVERPEOPLE = r1;
        EGroupSourceType r3 = new EGroupSourceType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new EGroupSourceType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(EGroupSourceType.class);
    }

    private EGroupSourceType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EGroupSourceType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return EGGT_DISCOVERPEOPLE;
    L10:
        return EGGT_NONE;
    }

    public static EGroupSourceType valueOf(String r1) {
        return (EGroupSourceType) Enum.valueOf(EGroupSourceType.class, r1);
    }

    public static EGroupSourceType[] values() {
        return (EGroupSourceType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
