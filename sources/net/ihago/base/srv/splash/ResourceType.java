package net.ihago.base.srv.splash;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ResourceType extends Enum<ResourceType> implements WireEnum {
    private static final /* synthetic */ ResourceType[] $VALUES = null;
    public static final ProtoAdapter<ResourceType> ADAPTER = null;
    public static final ResourceType SplashSourceTypeAdvertise = null;
    public static final ResourceType SplashSourceTypeGIf = null;
    public static final ResourceType SplashSourceTypeNone = null;
    public static final ResourceType SplashSourceTypePic = null;
    public static final ResourceType SplashSourceTypeSvga = null;
    public static final ResourceType SplashSourceTypeVideo = null;
    public static final ResourceType UNRECOGNIZED = null;
    private final int value;

    static {
        ResourceType r0 = new ResourceType("SplashSourceTypeNone", 0, 0);
        SplashSourceTypeNone = r0;
        ResourceType r1 = new ResourceType("SplashSourceTypePic", 1, 1);
        SplashSourceTypePic = r1;
        ResourceType r3 = new ResourceType("SplashSourceTypeGIf", 2, 2);
        SplashSourceTypeGIf = r3;
        ResourceType r5 = new ResourceType("SplashSourceTypeSvga", 3, 3);
        SplashSourceTypeSvga = r5;
        ResourceType r7 = new ResourceType("SplashSourceTypeVideo", 4, 4);
        SplashSourceTypeVideo = r7;
        ResourceType r9 = new ResourceType("SplashSourceTypeAdvertise", 5, 5);
        SplashSourceTypeAdvertise = r9;
        ResourceType r11 = new ResourceType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new ResourceType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(ResourceType.class);
    }

    private ResourceType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ResourceType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return SplashSourceTypeAdvertise;
    L18:
        return SplashSourceTypeVideo;
    L20:
        return SplashSourceTypeSvga;
    L22:
        return SplashSourceTypeGIf;
    L24:
        return SplashSourceTypePic;
    L26:
        return SplashSourceTypeNone;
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
