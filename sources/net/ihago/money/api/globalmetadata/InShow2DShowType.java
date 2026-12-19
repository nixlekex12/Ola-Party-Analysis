package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum InShow2DShowType extends Enum<InShow2DShowType> implements WireEnum {
    private static final /* synthetic */ InShow2DShowType[] $VALUES = null;
    public static final ProtoAdapter<InShow2DShowType> ADAPTER = null;
    public static final InShow2DShowType InShow2DShowTypeBigMount = null;
    public static final InShow2DShowType InShow2DShowTypeDynamicInShow = null;
    public static final InShow2DShowType InShow2DShowTypeFullScreenMount = null;
    public static final InShow2DShowType InShow2DShowTypeMount = null;
    public static final InShow2DShowType InShow2DShowTypeNone = null;
    public static final InShow2DShowType InShow2DShowTypeStaticInShow = null;
    public static final InShow2DShowType UNRECOGNIZED = null;
    private final int value;

    static {
        InShow2DShowType r0 = new InShow2DShowType("InShow2DShowTypeNone", 0, 0);
        InShow2DShowTypeNone = r0;
        InShow2DShowType r1 = new InShow2DShowType("InShow2DShowTypeMount", 1, 3);
        InShow2DShowTypeMount = r1;
        InShow2DShowType r3 = new InShow2DShowType("InShow2DShowTypeBigMount", 2, 4);
        InShow2DShowTypeBigMount = r3;
        InShow2DShowType r6 = new InShow2DShowType("InShow2DShowTypeFullScreenMount", 3, 5);
        InShow2DShowTypeFullScreenMount = r6;
        InShow2DShowType r9 = new InShow2DShowType("InShow2DShowTypeDynamicInShow", 4, 6);
        InShow2DShowTypeDynamicInShow = r9;
        InShow2DShowType r11 = new InShow2DShowType("InShow2DShowTypeStaticInShow", 5, 7);
        InShow2DShowTypeStaticInShow = r11;
        InShow2DShowType r13 = new InShow2DShowType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r13;
        $VALUES = new InShow2DShowType[]{r0, r1, r3, r6, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(InShow2DShowType.class);
    }

    private InShow2DShowType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static InShow2DShowType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 3) goto L24;
        if (r1 == 4) goto L22;
        if (r1 == 5) goto L20;
        if (r1 == 6) goto L18;
        if (r1 == 7) goto L16;
        return UNRECOGNIZED;
    L16:
        return InShow2DShowTypeStaticInShow;
    L18:
        return InShow2DShowTypeDynamicInShow;
    L20:
        return InShow2DShowTypeFullScreenMount;
    L22:
        return InShow2DShowTypeBigMount;
    L24:
        return InShow2DShowTypeMount;
    L26:
        return InShow2DShowTypeNone;
    }

    public static InShow2DShowType valueOf(String r1) {
        return (InShow2DShowType) Enum.valueOf(InShow2DShowType.class, r1);
    }

    public static InShow2DShowType[] values() {
        return (InShow2DShowType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
