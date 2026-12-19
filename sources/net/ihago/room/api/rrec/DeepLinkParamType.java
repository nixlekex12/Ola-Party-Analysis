package net.ihago.room.api.rrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum DeepLinkParamType extends Enum<DeepLinkParamType> implements WireEnum {
    private static final /* synthetic */ DeepLinkParamType[] $VALUES = null;
    public static final ProtoAdapter<DeepLinkParamType> ADAPTER = null;
    public static final DeepLinkParamType DEEP_LINK_ENTER_ROOM = null;
    public static final DeepLinkParamType DEEP_LINK_TAB_LIST = null;
    public static final DeepLinkParamType DEEP_LINK_UNSPECIFIED = null;
    public static final DeepLinkParamType UNRECOGNIZED = null;
    private final int value;

    static {
        DeepLinkParamType r0 = new DeepLinkParamType("DEEP_LINK_UNSPECIFIED", 0, 0);
        DEEP_LINK_UNSPECIFIED = r0;
        DeepLinkParamType r1 = new DeepLinkParamType("DEEP_LINK_ENTER_ROOM", 1, 1);
        DEEP_LINK_ENTER_ROOM = r1;
        DeepLinkParamType r3 = new DeepLinkParamType("DEEP_LINK_TAB_LIST", 2, 2);
        DEEP_LINK_TAB_LIST = r3;
        DeepLinkParamType r5 = new DeepLinkParamType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new DeepLinkParamType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(DeepLinkParamType.class);
    }

    private DeepLinkParamType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static DeepLinkParamType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return DEEP_LINK_TAB_LIST;
    L12:
        return DEEP_LINK_ENTER_ROOM;
    L14:
        return DEEP_LINK_UNSPECIFIED;
    }

    public static DeepLinkParamType valueOf(String r1) {
        return (DeepLinkParamType) Enum.valueOf(DeepLinkParamType.class, r1);
    }

    public static DeepLinkParamType[] values() {
        return (DeepLinkParamType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
