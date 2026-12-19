package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum ChannelType extends Enum<ChannelType> implements WireEnum {
    private static final /* synthetic */ ChannelType[] $VALUES = null;
    public static final ProtoAdapter<ChannelType> ADAPTER = null;
    public static final ChannelType CHANNEL_TYPE_NONE = null;
    public static final ChannelType CT_CHILD = null;
    public static final ChannelType CT_TOP = null;
    public static final ChannelType UNRECOGNIZED = null;
    private final int value;

    static {
        ChannelType r0 = new ChannelType("CHANNEL_TYPE_NONE", 0, 0);
        CHANNEL_TYPE_NONE = r0;
        ChannelType r1 = new ChannelType("CT_TOP", 1, 1);
        CT_TOP = r1;
        ChannelType r3 = new ChannelType("CT_CHILD", 2, 2);
        CT_CHILD = r3;
        ChannelType r5 = new ChannelType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ChannelType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ChannelType.class);
    }

    private ChannelType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ChannelType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return CT_CHILD;
    L12:
        return CT_TOP;
    L14:
        return CHANNEL_TYPE_NONE;
    }

    public static ChannelType valueOf(String r1) {
        return (ChannelType) Enum.valueOf(ChannelType.class, r1);
    }

    public static ChannelType[] values() {
        return (ChannelType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
