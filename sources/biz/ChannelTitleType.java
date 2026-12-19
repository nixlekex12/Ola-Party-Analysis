package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum ChannelTitleType extends Enum<ChannelTitleType> implements WireEnum {
    private static final /* synthetic */ ChannelTitleType[] $VALUES = null;
    public static final ProtoAdapter<ChannelTitleType> ADAPTER = null;
    public static final ChannelTitleType CHANNEL_TITLE_TYPE_NONE = null;
    public static final ChannelTitleType CTT_HIGH = null;
    public static final ChannelTitleType CTT_LOW = null;
    public static final ChannelTitleType CTT_MID = null;
    public static final ChannelTitleType UNRECOGNIZED = null;
    private final int value;

    static {
        ChannelTitleType r0 = new ChannelTitleType("CHANNEL_TITLE_TYPE_NONE", 0, 0);
        CHANNEL_TITLE_TYPE_NONE = r0;
        ChannelTitleType r1 = new ChannelTitleType("CTT_HIGH", 1, 1);
        CTT_HIGH = r1;
        ChannelTitleType r3 = new ChannelTitleType("CTT_MID", 2, 2);
        CTT_MID = r3;
        ChannelTitleType r5 = new ChannelTitleType("CTT_LOW", 3, 3);
        CTT_LOW = r5;
        ChannelTitleType r7 = new ChannelTitleType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ChannelTitleType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ChannelTitleType.class);
    }

    private ChannelTitleType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ChannelTitleType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return CTT_LOW;
    L14:
        return CTT_MID;
    L16:
        return CTT_HIGH;
    L18:
        return CHANNEL_TITLE_TYPE_NONE;
    }

    public static ChannelTitleType valueOf(String r1) {
        return (ChannelTitleType) Enum.valueOf(ChannelTitleType.class, r1);
    }

    public static ChannelTitleType[] values() {
        return (ChannelTitleType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
