package net.ihago.money.api.medal;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ResourceType extends Enum<ResourceType> implements WireEnum {
    private static final /* synthetic */ ResourceType[] $VALUES = null;
    public static final ProtoAdapter<ResourceType> ADAPTER = null;
    public static final ResourceType ResourceTypeNone = null;
    public static final ResourceType ResourceTypePng = null;
    public static final ResourceType ResourceTypeSVGA = null;
    public static final ResourceType UNRECOGNIZED = null;
    private final int value;

    static {
        ResourceType r0 = new ResourceType("ResourceTypeNone", 0, 0);
        ResourceTypeNone = r0;
        ResourceType r1 = new ResourceType("ResourceTypePng", 1, 1);
        ResourceTypePng = r1;
        ResourceType r3 = new ResourceType("ResourceTypeSVGA", 2, 2);
        ResourceTypeSVGA = r3;
        ResourceType r5 = new ResourceType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ResourceType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ResourceType.class);
    }

    private ResourceType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ResourceType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return ResourceTypeSVGA;
    L12:
        return ResourceTypePng;
    L14:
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
