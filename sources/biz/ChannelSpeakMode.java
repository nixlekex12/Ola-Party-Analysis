package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum ChannelSpeakMode extends Enum<ChannelSpeakMode> implements WireEnum {
    private static final /* synthetic */ ChannelSpeakMode[] $VALUES = null;
    public static final ProtoAdapter<ChannelSpeakMode> ADAPTER = null;
    public static final ChannelSpeakMode CHANNEL_SPEAK_MODE_NONE = null;
    public static final ChannelSpeakMode CSM_ALL = null;
    public static final ChannelSpeakMode CSM_MASTER_ONLY = null;
    public static final ChannelSpeakMode CSM_MEMBER_ONLY = null;
    public static final ChannelSpeakMode UNRECOGNIZED = null;
    private final int value;

    static {
        ChannelSpeakMode r0 = new ChannelSpeakMode("CHANNEL_SPEAK_MODE_NONE", 0, 0);
        CHANNEL_SPEAK_MODE_NONE = r0;
        ChannelSpeakMode r1 = new ChannelSpeakMode("CSM_ALL", 1, 1);
        CSM_ALL = r1;
        ChannelSpeakMode r3 = new ChannelSpeakMode("CSM_MEMBER_ONLY", 2, 2);
        CSM_MEMBER_ONLY = r3;
        ChannelSpeakMode r5 = new ChannelSpeakMode("CSM_MASTER_ONLY", 3, 3);
        CSM_MASTER_ONLY = r5;
        ChannelSpeakMode r7 = new ChannelSpeakMode("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ChannelSpeakMode[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ChannelSpeakMode.class);
    }

    private ChannelSpeakMode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ChannelSpeakMode fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return CSM_MASTER_ONLY;
    L14:
        return CSM_MEMBER_ONLY;
    L16:
        return CSM_ALL;
    L18:
        return CHANNEL_SPEAK_MODE_NONE;
    }

    public static ChannelSpeakMode valueOf(String r1) {
        return (ChannelSpeakMode) Enum.valueOf(ChannelSpeakMode.class, r1);
    }

    public static ChannelSpeakMode[] values() {
        return (ChannelSpeakMode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
