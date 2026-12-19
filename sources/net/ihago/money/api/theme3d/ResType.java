package net.ihago.money.api.theme3d;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ResType extends Enum<ResType> implements WireEnum {
    private static final /* synthetic */ ResType[] $VALUES = null;
    public static final ProtoAdapter<ResType> ADAPTER = null;
    public static final ResType RES_MP4 = null;
    public static final ResType RES_NONE = null;
    public static final ResType RES_PNG = null;
    public static final ResType RES_ZIP = null;
    public static final ResType UNRECOGNIZED = null;
    private final int value;

    static {
        ResType r0 = new ResType("RES_NONE", 0, 0);
        RES_NONE = r0;
        ResType r1 = new ResType("RES_PNG", 1, 1);
        RES_PNG = r1;
        ResType r3 = new ResType("RES_MP4", 2, 2);
        RES_MP4 = r3;
        ResType r5 = new ResType("RES_ZIP", 3, 3);
        RES_ZIP = r5;
        ResType r7 = new ResType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ResType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ResType.class);
    }

    private ResType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ResType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return RES_ZIP;
    L14:
        return RES_MP4;
    L16:
        return RES_PNG;
    L18:
        return RES_NONE;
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
