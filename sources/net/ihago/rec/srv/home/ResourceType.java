package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ResourceType extends Enum<ResourceType> implements WireEnum {
    private static final /* synthetic */ ResourceType[] $VALUES = null;
    public static final ProtoAdapter<ResourceType> ADAPTER = null;
    public static final ResourceType ResourceTypeImg = null;
    public static final ResourceType ResourceTypeNone = null;
    public static final ResourceType ResourceTypeSvga = null;
    public static final ResourceType ResourceTypeVideo = null;
    public static final ResourceType UNRECOGNIZED = null;
    private final int value;

    static {
        ResourceType r0 = new ResourceType("ResourceTypeNone", 0, 0);
        ResourceTypeNone = r0;
        ResourceType r1 = new ResourceType("ResourceTypeImg", 1, 1);
        ResourceTypeImg = r1;
        ResourceType r3 = new ResourceType("ResourceTypeSvga", 2, 2);
        ResourceTypeSvga = r3;
        ResourceType r5 = new ResourceType("ResourceTypeVideo", 3, 3);
        ResourceTypeVideo = r5;
        ResourceType r7 = new ResourceType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ResourceType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ResourceType.class);
    }

    private ResourceType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ResourceType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return ResourceTypeVideo;
    L14:
        return ResourceTypeSvga;
    L16:
        return ResourceTypeImg;
    L18:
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
