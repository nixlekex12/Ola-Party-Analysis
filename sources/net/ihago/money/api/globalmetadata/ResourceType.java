package net.ihago.money.api.globalmetadata;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ResourceType extends Enum<ResourceType> implements WireEnum {
    private static final /* synthetic */ ResourceType[] $VALUES = null;
    public static final ProtoAdapter<ResourceType> ADAPTER = null;
    public static final ResourceType ResourceTypeJpg = null;
    public static final ResourceType ResourceTypeMp4 = null;
    public static final ResourceType ResourceTypeNone = null;
    public static final ResourceType ResourceTypePng = null;
    public static final ResourceType ResourceTypeSvga = null;
    public static final ResourceType ResourceTypeWebp = null;
    public static final ResourceType ResourceTypeZip = null;
    public static final ResourceType UNRECOGNIZED = null;
    private final int value;

    static {
        ResourceType r0 = new ResourceType("ResourceTypeNone", 0, 0);
        ResourceTypeNone = r0;
        ResourceType r1 = new ResourceType("ResourceTypeSvga", 1, 1);
        ResourceTypeSvga = r1;
        ResourceType r3 = new ResourceType("ResourceTypePng", 2, 2);
        ResourceTypePng = r3;
        ResourceType r5 = new ResourceType("ResourceTypeJpg", 3, 3);
        ResourceTypeJpg = r5;
        ResourceType r7 = new ResourceType("ResourceTypeWebp", 4, 4);
        ResourceTypeWebp = r7;
        ResourceType r9 = new ResourceType("ResourceTypeMp4", 5, 5);
        ResourceTypeMp4 = r9;
        ResourceType r11 = new ResourceType("ResourceTypeZip", 6, 6);
        ResourceTypeZip = r11;
        ResourceType r13 = new ResourceType("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new ResourceType[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(ResourceType.class);
    }

    private ResourceType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ResourceType fromValue(int r0) {
        switch(r0) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return ResourceTypeZip;
    L8:
        return ResourceTypeMp4;
    L10:
        return ResourceTypeWebp;
    L12:
        return ResourceTypeJpg;
    L14:
        return ResourceTypePng;
    L16:
        return ResourceTypeSvga;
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
