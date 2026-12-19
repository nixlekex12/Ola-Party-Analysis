package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum DeepLinkParamSexType extends Enum<DeepLinkParamSexType> implements WireEnum {
    private static final /* synthetic */ DeepLinkParamSexType[] $VALUES = null;
    public static final ProtoAdapter<DeepLinkParamSexType> ADAPTER = null;
    public static final DeepLinkParamSexType DEEP_LINK_SEX_TYPE_FEMALE = null;
    public static final DeepLinkParamSexType DEEP_LINK_SEX_TYPE_MALE = null;
    public static final DeepLinkParamSexType DEEP_LINK_SEX_TYPE_UNSPECIFIED = null;
    public static final DeepLinkParamSexType UNRECOGNIZED = null;
    private final int value;

    static {
        DeepLinkParamSexType r0 = new DeepLinkParamSexType("DEEP_LINK_SEX_TYPE_UNSPECIFIED", 0, 0);
        DEEP_LINK_SEX_TYPE_UNSPECIFIED = r0;
        DeepLinkParamSexType r1 = new DeepLinkParamSexType("DEEP_LINK_SEX_TYPE_MALE", 1, 1);
        DEEP_LINK_SEX_TYPE_MALE = r1;
        DeepLinkParamSexType r3 = new DeepLinkParamSexType("DEEP_LINK_SEX_TYPE_FEMALE", 2, 2);
        DEEP_LINK_SEX_TYPE_FEMALE = r3;
        DeepLinkParamSexType r5 = new DeepLinkParamSexType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new DeepLinkParamSexType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(DeepLinkParamSexType.class);
    }

    private DeepLinkParamSexType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static DeepLinkParamSexType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return DEEP_LINK_SEX_TYPE_FEMALE;
    L12:
        return DEEP_LINK_SEX_TYPE_MALE;
    L14:
        return DEEP_LINK_SEX_TYPE_UNSPECIFIED;
    }

    public static DeepLinkParamSexType valueOf(String r1) {
        return (DeepLinkParamSexType) Enum.valueOf(DeepLinkParamSexType.class, r1);
    }

    public static DeepLinkParamSexType[] values() {
        return (DeepLinkParamSexType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
