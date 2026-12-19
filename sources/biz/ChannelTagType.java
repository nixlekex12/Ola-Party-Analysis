package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum ChannelTagType extends Enum<ChannelTagType> implements WireEnum {
    private static final /* synthetic */ ChannelTagType[] $VALUES = null;
    public static final ProtoAdapter<ChannelTagType> ADAPTER = null;
    public static final ChannelTagType CHANNEL_THEME_TYPE_NONE = null;
    public static final ChannelTagType CTT_CHAT = null;
    public static final ChannelTagType CTT_DATE = null;
    public static final ChannelTagType CTT_GAME = null;
    public static final ChannelTagType CTT_MAKEFRIENDS = null;
    public static final ChannelTagType CTT_SING = null;
    public static final ChannelTagType UNRECOGNIZED = null;
    private final int value;

    static {
        ChannelTagType r0 = new ChannelTagType("CHANNEL_THEME_TYPE_NONE", 0, 0);
        CHANNEL_THEME_TYPE_NONE = r0;
        ChannelTagType r1 = new ChannelTagType("CTT_DATE", 1, 1);
        CTT_DATE = r1;
        ChannelTagType r3 = new ChannelTagType("CTT_MAKEFRIENDS", 2, 2);
        CTT_MAKEFRIENDS = r3;
        ChannelTagType r5 = new ChannelTagType("CTT_SING", 3, 3);
        CTT_SING = r5;
        ChannelTagType r7 = new ChannelTagType("CTT_CHAT", 4, 4);
        CTT_CHAT = r7;
        ChannelTagType r9 = new ChannelTagType("CTT_GAME", 5, 5);
        CTT_GAME = r9;
        ChannelTagType r11 = new ChannelTagType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new ChannelTagType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(ChannelTagType.class);
    }

    private ChannelTagType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ChannelTagType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return CTT_GAME;
    L18:
        return CTT_CHAT;
    L20:
        return CTT_SING;
    L22:
        return CTT_MAKEFRIENDS;
    L24:
        return CTT_DATE;
    L26:
        return CHANNEL_THEME_TYPE_NONE;
    }

    public static ChannelTagType valueOf(String r1) {
        return (ChannelTagType) Enum.valueOf(ChannelTagType.class, r1);
    }

    public static ChannelTagType[] values() {
        return (ChannelTagType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
