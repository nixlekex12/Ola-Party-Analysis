package net.ihago.money.api.micwave;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EResourceType extends Enum<EResourceType> implements WireEnum {
    private static final /* synthetic */ EResourceType[] $VALUES = null;
    public static final ProtoAdapter<EResourceType> ADAPTER = null;
    public static final EResourceType RESOURCE_MP4 = null;
    public static final EResourceType RESOURCE_NONE = null;
    public static final EResourceType RESOURCE_PNG = null;
    public static final EResourceType RESOURCE_SVGA = null;
    public static final EResourceType RESOURCE_WEBP = null;
    public static final EResourceType UNRECOGNIZED = null;
    private final int value;

    static {
        EResourceType r0 = new EResourceType("RESOURCE_NONE", 0, 0);
        RESOURCE_NONE = r0;
        EResourceType r1 = new EResourceType("RESOURCE_MP4", 1, 1);
        RESOURCE_MP4 = r1;
        EResourceType r3 = new EResourceType("RESOURCE_SVGA", 2, 2);
        RESOURCE_SVGA = r3;
        EResourceType r5 = new EResourceType("RESOURCE_WEBP", 3, 3);
        RESOURCE_WEBP = r5;
        EResourceType r7 = new EResourceType("RESOURCE_PNG", 4, 4);
        RESOURCE_PNG = r7;
        EResourceType r9 = new EResourceType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new EResourceType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(EResourceType.class);
    }

    private EResourceType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EResourceType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return RESOURCE_PNG;
    L16:
        return RESOURCE_WEBP;
    L18:
        return RESOURCE_SVGA;
    L20:
        return RESOURCE_MP4;
    L22:
        return RESOURCE_NONE;
    }

    public static EResourceType valueOf(String r1) {
        return (EResourceType) Enum.valueOf(EResourceType.class, r1);
    }

    public static EResourceType[] values() {
        return (EResourceType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
