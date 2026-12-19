package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum ChannelVoiceMode extends Enum<ChannelVoiceMode> implements WireEnum {
    private static final /* synthetic */ ChannelVoiceMode[] $VALUES = null;
    public static final ProtoAdapter<ChannelVoiceMode> ADAPTER = null;
    public static final ChannelVoiceMode CHANNEL_VOICE_MODE_NONE = null;
    public static final ChannelVoiceMode CVM_ALLOW = null;
    public static final ChannelVoiceMode CVM_DISABLE = null;
    public static final ChannelVoiceMode UNRECOGNIZED = null;
    private final int value;

    static {
        ChannelVoiceMode r0 = new ChannelVoiceMode("CHANNEL_VOICE_MODE_NONE", 0, 0);
        CHANNEL_VOICE_MODE_NONE = r0;
        ChannelVoiceMode r1 = new ChannelVoiceMode("CVM_ALLOW", 1, 1);
        CVM_ALLOW = r1;
        ChannelVoiceMode r3 = new ChannelVoiceMode("CVM_DISABLE", 2, 2);
        CVM_DISABLE = r3;
        ChannelVoiceMode r5 = new ChannelVoiceMode("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ChannelVoiceMode[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ChannelVoiceMode.class);
    }

    private ChannelVoiceMode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ChannelVoiceMode fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return CVM_DISABLE;
    L12:
        return CVM_ALLOW;
    L14:
        return CHANNEL_VOICE_MODE_NONE;
    }

    public static ChannelVoiceMode valueOf(String r1) {
        return (ChannelVoiceMode) Enum.valueOf(ChannelVoiceMode.class, r1);
    }

    public static ChannelVoiceMode[] values() {
        return (ChannelVoiceMode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
