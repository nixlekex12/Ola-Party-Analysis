package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum ResType extends Enum<ResType> implements WireEnum {
    private static final /* synthetic */ ResType[] $VALUES = null;
    public static final ProtoAdapter<ResType> ADAPTER = null;
    public static final ResType RES_TYPE_NONE = null;
    public static final ResType RES_TYPE_PNG = null;
    public static final ResType RES_TYPE_SVGA = null;
    public static final ResType UNRECOGNIZED = null;
    private final int value;

    static {
        ResType r0 = new ResType("RES_TYPE_NONE", 0, 0);
        RES_TYPE_NONE = r0;
        ResType r1 = new ResType("RES_TYPE_PNG", 1, 1);
        RES_TYPE_PNG = r1;
        ResType r3 = new ResType("RES_TYPE_SVGA", 2, 100);
        RES_TYPE_SVGA = r3;
        ResType r5 = new ResType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ResType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ResType.class);
    }

    private ResType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ResType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 100) goto L10;
        return UNRECOGNIZED;
    L10:
        return RES_TYPE_SVGA;
    L12:
        return RES_TYPE_PNG;
    L14:
        return RES_TYPE_NONE;
    }

    public static ResType valueOf(String r1) {
        return (ResType) Enum.valueOf(ResType.class, r1);
    }

    public static ResType[] values() {
        return (ResType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
