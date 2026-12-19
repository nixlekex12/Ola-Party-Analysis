package net.ihago.money.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RecType extends Enum<RecType> implements WireEnum {
    private static final /* synthetic */ RecType[] $VALUES = null;
    public static final ProtoAdapter<RecType> ADAPTER = null;
    public static final RecType REC_TYPE_MOST_MEMBER = null;
    public static final RecType REC_TYPE_MOST_SCORE = null;
    public static final RecType REC_TYPE_NONE = null;
    public static final RecType UNRECOGNIZED = null;
    private final int value;

    static {
        RecType r0 = new RecType("REC_TYPE_NONE", 0, 0);
        REC_TYPE_NONE = r0;
        RecType r1 = new RecType("REC_TYPE_MOST_SCORE", 1, 1);
        REC_TYPE_MOST_SCORE = r1;
        RecType r3 = new RecType("REC_TYPE_MOST_MEMBER", 2, 2);
        REC_TYPE_MOST_MEMBER = r3;
        RecType r5 = new RecType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new RecType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(RecType.class);
    }

    private RecType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RecType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return REC_TYPE_MOST_MEMBER;
    L12:
        return REC_TYPE_MOST_SCORE;
    L14:
        return REC_TYPE_NONE;
    }

    public static RecType valueOf(String r1) {
        return (RecType) Enum.valueOf(RecType.class, r1);
    }

    public static RecType[] values() {
        return (RecType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
