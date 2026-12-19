package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum ChannelLockEnterMode extends Enum<ChannelLockEnterMode> implements WireEnum {
    private static final /* synthetic */ ChannelLockEnterMode[] $VALUES = null;
    public static final ProtoAdapter<ChannelLockEnterMode> ADAPTER = null;
    public static final ChannelLockEnterMode CHANNEL_LOKE_ENTER_MODE_NONE = null;
    public static final ChannelLockEnterMode CLEM_ALL_PASSWORD = null;
    public static final ChannelLockEnterMode CLEM_ONLY_GUEST_PASSWORD = null;
    public static final ChannelLockEnterMode UNRECOGNIZED = null;
    private final int value;

    static {
        ChannelLockEnterMode r0 = new ChannelLockEnterMode("CHANNEL_LOKE_ENTER_MODE_NONE", 0, 0);
        CHANNEL_LOKE_ENTER_MODE_NONE = r0;
        ChannelLockEnterMode r1 = new ChannelLockEnterMode("CLEM_ALL_PASSWORD", 1, 1);
        CLEM_ALL_PASSWORD = r1;
        ChannelLockEnterMode r3 = new ChannelLockEnterMode("CLEM_ONLY_GUEST_PASSWORD", 2, 2);
        CLEM_ONLY_GUEST_PASSWORD = r3;
        ChannelLockEnterMode r5 = new ChannelLockEnterMode("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ChannelLockEnterMode[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ChannelLockEnterMode.class);
    }

    private ChannelLockEnterMode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ChannelLockEnterMode fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return CLEM_ONLY_GUEST_PASSWORD;
    L12:
        return CLEM_ALL_PASSWORD;
    L14:
        return CHANNEL_LOKE_ENTER_MODE_NONE;
    }

    public static ChannelLockEnterMode valueOf(String r1) {
        return (ChannelLockEnterMode) Enum.valueOf(ChannelLockEnterMode.class, r1);
    }

    public static ChannelLockEnterMode[] values() {
        return (ChannelLockEnterMode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
