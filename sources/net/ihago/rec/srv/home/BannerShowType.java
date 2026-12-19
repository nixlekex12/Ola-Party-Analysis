package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum BannerShowType extends Enum<BannerShowType> implements WireEnum {
    private static final /* synthetic */ BannerShowType[] $VALUES = null;
    public static final ProtoAdapter<BannerShowType> ADAPTER = null;
    public static final BannerShowType BannerShowTypeHigh = null;
    public static final BannerShowType BannerShowTypeLow = null;
    public static final BannerShowType BannerShowTypeNone = null;
    public static final BannerShowType BannerShowTypeRectangle = null;
    public static final BannerShowType BannerShowTypeSquare = null;
    public static final BannerShowType UNRECOGNIZED = null;
    private final int value;

    static {
        BannerShowType r0 = new BannerShowType("BannerShowTypeNone", 0, 0);
        BannerShowTypeNone = r0;
        BannerShowType r1 = new BannerShowType("BannerShowTypeHigh", 1, 1);
        BannerShowTypeHigh = r1;
        BannerShowType r3 = new BannerShowType("BannerShowTypeLow", 2, 2);
        BannerShowTypeLow = r3;
        BannerShowType r5 = new BannerShowType("BannerShowTypeSquare", 3, 3);
        BannerShowTypeSquare = r5;
        BannerShowType r7 = new BannerShowType("BannerShowTypeRectangle", 4, 4);
        BannerShowTypeRectangle = r7;
        BannerShowType r9 = new BannerShowType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new BannerShowType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(BannerShowType.class);
    }

    private BannerShowType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BannerShowType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return BannerShowTypeRectangle;
    L16:
        return BannerShowTypeSquare;
    L18:
        return BannerShowTypeLow;
    L20:
        return BannerShowTypeHigh;
    L22:
        return BannerShowTypeNone;
    }

    public static BannerShowType valueOf(String r1) {
        return (BannerShowType) Enum.valueOf(BannerShowType.class, r1);
    }

    public static BannerShowType[] values() {
        return (BannerShowType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
