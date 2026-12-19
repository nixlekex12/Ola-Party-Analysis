package net.ihago.money.api.inshow;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ResourceType extends Enum<ResourceType> implements WireEnum {
    private static final /* synthetic */ ResourceType[] $VALUES = null;
    public static final ProtoAdapter<ResourceType> ADAPTER = null;
    public static final ResourceType ResourceTypeMP4 = null;
    public static final ResourceType ResourceTypeNone = null;
    public static final ResourceType ResourceTypePng = null;
    public static final ResourceType ResourceTypeSVGA = null;
    public static final ResourceType ResourceTypeWebp = null;
    public static final ResourceType UNRECOGNIZED = null;
    private final int value;

    static {
        ResourceType r0 = new ResourceType("ResourceTypeNone", 0, 0);
        ResourceTypeNone = r0;
        ResourceType r1 = new ResourceType("ResourceTypeMP4", 1, 1);
        ResourceTypeMP4 = r1;
        ResourceType r3 = new ResourceType("ResourceTypeSVGA", 2, 2);
        ResourceTypeSVGA = r3;
        ResourceType r5 = new ResourceType("ResourceTypeWebp", 3, 3);
        ResourceTypeWebp = r5;
        ResourceType r7 = new ResourceType("ResourceTypePng", 4, 4);
        ResourceTypePng = r7;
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
        return ResourceTypePng;
    L16:
        return ResourceTypeWebp;
    L18:
        return ResourceTypeSVGA;
    L20:
        return ResourceTypeMP4;
    L22:
        return ResourceTypeNone;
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
