package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum ChannelMasterPalyBgmMode extends Enum<ChannelMasterPalyBgmMode> implements WireEnum {
    private static final /* synthetic */ ChannelMasterPalyBgmMode[] $VALUES = null;
    public static final ProtoAdapter<ChannelMasterPalyBgmMode> ADAPTER = null;
    public static final ChannelMasterPalyBgmMode CMPB_DISABLE = null;
    public static final ChannelMasterPalyBgmMode CMPB_ENABLE = null;
    public static final ChannelMasterPalyBgmMode UNRECOGNIZED = null;
    private final int value;

    static {
        ChannelMasterPalyBgmMode r0 = new ChannelMasterPalyBgmMode("CMPB_ENABLE", 0, 0);
        CMPB_ENABLE = r0;
        ChannelMasterPalyBgmMode r1 = new ChannelMasterPalyBgmMode("CMPB_DISABLE", 1, 1);
        CMPB_DISABLE = r1;
        ChannelMasterPalyBgmMode r3 = new ChannelMasterPalyBgmMode("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ChannelMasterPalyBgmMode[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ChannelMasterPalyBgmMode.class);
    }

    private ChannelMasterPalyBgmMode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ChannelMasterPalyBgmMode fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return CMPB_DISABLE;
    L10:
        return CMPB_ENABLE;
    }

    public static ChannelMasterPalyBgmMode valueOf(String r1) {
        return (ChannelMasterPalyBgmMode) Enum.valueOf(ChannelMasterPalyBgmMode.class, r1);
    }

    public static ChannelMasterPalyBgmMode[] values() {
        return (ChannelMasterPalyBgmMode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
