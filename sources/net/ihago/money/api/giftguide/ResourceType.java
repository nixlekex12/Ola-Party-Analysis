package net.ihago.money.api.giftguide;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ResourceType extends Enum<ResourceType> implements WireEnum {
    private static final /* synthetic */ ResourceType[] $VALUES = null;
    public static final ProtoAdapter<ResourceType> ADAPTER = null;
    public static final ResourceType UNRECOGNIZED = null;
    public static final ResourceType kResTypeMp4 = null;
    public static final ResourceType kResTypeNone = null;
    public static final ResourceType kResTypePng = null;
    public static final ResourceType kResTypeSvga = null;
    public static final ResourceType kResTypeTxt = null;
    private final int value;

    static {
        ResourceType r0 = new ResourceType("kResTypeNone", 0, 0);
        kResTypeNone = r0;
        ResourceType r1 = new ResourceType("kResTypeTxt", 1, 1);
        kResTypeTxt = r1;
        ResourceType r3 = new ResourceType("kResTypePng", 2, 2);
        kResTypePng = r3;
        ResourceType r5 = new ResourceType("kResTypeSvga", 3, 3);
        kResTypeSvga = r5;
        ResourceType r7 = new ResourceType("kResTypeMp4", 4, 4);
        kResTypeMp4 = r7;
        ResourceType r9 = new ResourceType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new ResourceType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(ResourceType.class);
    }

    private ResourceType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ResourceType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return kResTypeMp4;
    L16:
        return kResTypeSvga;
    L18:
        return kResTypePng;
    L20:
        return kResTypeTxt;
    L22:
        return kResTypeNone;
    }

    public static ResourceType valueOf(String r1) {
        return (ResourceType) Enum.valueOf(ResourceType.class, r1);
    }

    public static ResourceType[] values() {
        return (ResourceType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
