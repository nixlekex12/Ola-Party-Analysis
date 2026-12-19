package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum ChannelJoinMode extends Enum<ChannelJoinMode> implements WireEnum {
    private static final /* synthetic */ ChannelJoinMode[] $VALUES = null;
    public static final ProtoAdapter<ChannelJoinMode> ADAPTER = null;
    public static final ChannelJoinMode CHANNEL_JOIN_MODE_NONE = null;
    public static final ChannelJoinMode CJM_APPROVE = null;
    public static final ChannelJoinMode CJM_FREE = null;
    public static final ChannelJoinMode UNRECOGNIZED = null;
    private final int value;

    static {
        ChannelJoinMode r0 = new ChannelJoinMode("CHANNEL_JOIN_MODE_NONE", 0, 0);
        CHANNEL_JOIN_MODE_NONE = r0;
        ChannelJoinMode r1 = new ChannelJoinMode("CJM_FREE", 1, 1);
        CJM_FREE = r1;
        ChannelJoinMode r3 = new ChannelJoinMode("CJM_APPROVE", 2, 2);
        CJM_APPROVE = r3;
        ChannelJoinMode r5 = new ChannelJoinMode("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ChannelJoinMode[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ChannelJoinMode.class);
    }

    private ChannelJoinMode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ChannelJoinMode fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return CJM_APPROVE;
    L12:
        return CJM_FREE;
    L14:
        return CHANNEL_JOIN_MODE_NONE;
    }

    public static ChannelJoinMode valueOf(String r1) {
        return (ChannelJoinMode) Enum.valueOf(ChannelJoinMode.class, r1);
    }

    public static ChannelJoinMode[] values() {
        return (ChannelJoinMode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
