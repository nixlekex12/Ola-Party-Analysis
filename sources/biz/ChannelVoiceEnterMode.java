package biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes.dex */
public final enum ChannelVoiceEnterMode extends Enum<ChannelVoiceEnterMode> implements WireEnum {
    private static final /* synthetic */ ChannelVoiceEnterMode[] $VALUES = null;
    public static final ProtoAdapter<ChannelVoiceEnterMode> ADAPTER = null;
    public static final ChannelVoiceEnterMode CHANNEL_VOICE_ENTER_MODE_NONE = null;
    public static final ChannelVoiceEnterMode CVEM_MASTER_ONLY = null;
    public static final ChannelVoiceEnterMode CVEM_MEMBER_ONLY = null;
    public static final ChannelVoiceEnterMode UNRECOGNIZED = null;
    private final int value;

    static {
        ChannelVoiceEnterMode r0 = new ChannelVoiceEnterMode("CHANNEL_VOICE_ENTER_MODE_NONE", 0, 0);
        CHANNEL_VOICE_ENTER_MODE_NONE = r0;
        ChannelVoiceEnterMode r1 = new ChannelVoiceEnterMode("CVEM_MEMBER_ONLY", 1, 1);
        CVEM_MEMBER_ONLY = r1;
        ChannelVoiceEnterMode r3 = new ChannelVoiceEnterMode("CVEM_MASTER_ONLY", 2, 2);
        CVEM_MASTER_ONLY = r3;
        ChannelVoiceEnterMode r5 = new ChannelVoiceEnterMode("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ChannelVoiceEnterMode[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ChannelVoiceEnterMode.class);
    }

    private ChannelVoiceEnterMode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ChannelVoiceEnterMode fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return CVEM_MASTER_ONLY;
    L12:
        return CVEM_MEMBER_ONLY;
    L14:
        return CHANNEL_VOICE_ENTER_MODE_NONE;
    }

    public static ChannelVoiceEnterMode valueOf(String r1) {
        return (ChannelVoiceEnterMode) Enum.valueOf(ChannelVoiceEnterMode.class, r1);
    }

    public static ChannelVoiceEnterMode[] values() {
        return (ChannelVoiceEnterMode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
