package net.ihago.act.api.goldcoingame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum BannerType extends Enum<BannerType> implements WireEnum {
    private static final /* synthetic */ BannerType[] $VALUES = null;
    public static final ProtoAdapter<BannerType> ADAPTER = null;
    public static final BannerType DynamicGif = null;
    public static final BannerType DynamicVideo = null;
    public static final BannerType Head = null;
    public static final BannerType Static = null;
    public static final BannerType UNRECOGNIZED = null;
    private final int value;

    static {
        BannerType r0 = new BannerType("Head", 0, 0);
        Head = r0;
        BannerType r1 = new BannerType("Static", 1, 1);
        Static = r1;
        BannerType r3 = new BannerType("DynamicGif", 2, 2);
        DynamicGif = r3;
        BannerType r5 = new BannerType("DynamicVideo", 3, 3);
        DynamicVideo = r5;
        BannerType r7 = new BannerType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new BannerType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(BannerType.class);
    }

    private BannerType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static BannerType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return DynamicVideo;
    L14:
        return DynamicGif;
    L16:
        return Static;
    L18:
        return Head;
    }

    public static BannerType valueOf(String r1) {
        return (BannerType) Enum.valueOf(BannerType.class, r1);
    }

    public static BannerType[] values() {
        return (BannerType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
