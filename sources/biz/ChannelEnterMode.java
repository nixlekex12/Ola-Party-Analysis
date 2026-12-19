package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum ChannelEnterMode extends Enum<ChannelEnterMode> implements WireEnum {
    private static final /* synthetic */ ChannelEnterMode[] $VALUES = null;
    public static final ProtoAdapter<ChannelEnterMode> ADAPTER = null;
    public static final ChannelEnterMode CEM_FREE = null;
    public static final ChannelEnterMode CEM_MEMBER = null;
    public static final ChannelEnterMode CEM_MEMBER_FANS = null;
    public static final ChannelEnterMode CEM_PASSWORD = null;
    public static final ChannelEnterMode CHANNEL_ENTER_MODE_NONE = null;
    public static final ChannelEnterMode UNRECOGNIZED = null;
    private final int value;

    static {
        ChannelEnterMode r0 = new ChannelEnterMode("CHANNEL_ENTER_MODE_NONE", 0, 0);
        CHANNEL_ENTER_MODE_NONE = r0;
        ChannelEnterMode r1 = new ChannelEnterMode("CEM_FREE", 1, 1);
        CEM_FREE = r1;
        ChannelEnterMode r3 = new ChannelEnterMode("CEM_PASSWORD", 2, 2);
        CEM_PASSWORD = r3;
        ChannelEnterMode r5 = new ChannelEnterMode("CEM_MEMBER", 3, 3);
        CEM_MEMBER = r5;
        ChannelEnterMode r7 = new ChannelEnterMode("CEM_MEMBER_FANS", 4, 4);
        CEM_MEMBER_FANS = r7;
        ChannelEnterMode r9 = new ChannelEnterMode("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new ChannelEnterMode[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(ChannelEnterMode.class);
    }

    private ChannelEnterMode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ChannelEnterMode fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return CEM_MEMBER_FANS;
    L16:
        return CEM_MEMBER;
    L18:
        return CEM_PASSWORD;
    L20:
        return CEM_FREE;
    L22:
        return CHANNEL_ENTER_MODE_NONE;
    }

    public static ChannelEnterMode valueOf(String r1) {
        return (ChannelEnterMode) Enum.valueOf(ChannelEnterMode.class, r1);
    }

    public static ChannelEnterMode[] values() {
        return (ChannelEnterMode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
