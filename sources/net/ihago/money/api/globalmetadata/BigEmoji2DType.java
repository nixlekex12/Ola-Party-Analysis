package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum BigEmoji2DType extends Enum<BigEmoji2DType> implements WireEnum {
    private static final /* synthetic */ BigEmoji2DType[] $VALUES = null;
    public static final ProtoAdapter<BigEmoji2DType> ADAPTER = null;
    public static final BigEmoji2DType BigEmoji2DTypeExclusive = null;
    public static final BigEmoji2DType BigEmoji2DTypeNormal = null;
    public static final BigEmoji2DType UNRECOGNIZED = null;
    private final int value;

    static {
        BigEmoji2DType r0 = new BigEmoji2DType("BigEmoji2DTypeNormal", 0, 0);
        BigEmoji2DTypeNormal = r0;
        BigEmoji2DType r1 = new BigEmoji2DType("BigEmoji2DTypeExclusive", 1, 1);
        BigEmoji2DTypeExclusive = r1;
        BigEmoji2DType r3 = new BigEmoji2DType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new BigEmoji2DType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(BigEmoji2DType.class);
    }

    private BigEmoji2DType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BigEmoji2DType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return BigEmoji2DTypeExclusive;
    L10:
        return BigEmoji2DTypeNormal;
    }

    public static BigEmoji2DType valueOf(String r1) {
        return (BigEmoji2DType) Enum.valueOf(BigEmoji2DType.class, r1);
    }

    public static BigEmoji2DType[] values() {
        return (BigEmoji2DType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
