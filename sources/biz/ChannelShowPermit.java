package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum ChannelShowPermit extends Enum<ChannelShowPermit> implements WireEnum {
    private static final /* synthetic */ ChannelShowPermit[] $VALUES = null;
    public static final ProtoAdapter<ChannelShowPermit> ADAPTER = null;
    public static final ChannelShowPermit CHANNEL_SHOW_PERMIT_NONE = null;
    public static final ChannelShowPermit CSP_ALL = null;
    public static final ChannelShowPermit CSP_CHANNEL_SHOW_NOT_ARROW = null;
    public static final ChannelShowPermit CSP_MASTER_AND_OWNER = null;
    public static final ChannelShowPermit UNRECOGNIZED = null;
    private final int value;

    static {
        ChannelShowPermit r0 = new ChannelShowPermit("CHANNEL_SHOW_PERMIT_NONE", 0, 0);
        CHANNEL_SHOW_PERMIT_NONE = r0;
        ChannelShowPermit r1 = new ChannelShowPermit("CSP_ALL", 1, 1);
        CSP_ALL = r1;
        ChannelShowPermit r3 = new ChannelShowPermit("CSP_MASTER_AND_OWNER", 2, 5);
        CSP_MASTER_AND_OWNER = r3;
        ChannelShowPermit r5 = new ChannelShowPermit("CSP_CHANNEL_SHOW_NOT_ARROW", 3, 100);
        CSP_CHANNEL_SHOW_NOT_ARROW = r5;
        ChannelShowPermit r8 = new ChannelShowPermit("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r8;
        $VALUES = new ChannelShowPermit[]{r0, r1, r3, r5, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(ChannelShowPermit.class);
    }

    private ChannelShowPermit(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ChannelShowPermit fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 5) goto L14;
        if (r1 == 100) goto L12;
        return UNRECOGNIZED;
    L12:
        return CSP_CHANNEL_SHOW_NOT_ARROW;
    L14:
        return CSP_MASTER_AND_OWNER;
    L16:
        return CSP_ALL;
    L18:
        return CHANNEL_SHOW_PERMIT_NONE;
    }

    public static ChannelShowPermit valueOf(String r1) {
        return (ChannelShowPermit) Enum.valueOf(ChannelShowPermit.class, r1);
    }

    public static ChannelShowPermit[] values() {
        return (ChannelShowPermit[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
