package com.yy.hiyo.channel.cbase.module.radio.mask;

/* JADX INFO: loaded from: classes6.dex */
public final enum ChannelMode extends Enum<ChannelMode> {
    private static final /* synthetic */ ChannelMode[] $VALUES = null;
    public static final ChannelMode MULTIVIDEO_MODE = null;
    public static final ChannelMode NONE = null;
    public static final ChannelMode RADIO_MODE = null;

    private static final /* synthetic */ ChannelMode[] $values() {
        return new ChannelMode[]{NONE, RADIO_MODE, MULTIVIDEO_MODE};
    }

    static {
        NONE = new ChannelMode("NONE", 0);
        RADIO_MODE = new ChannelMode("RADIO_MODE", 1);
        MULTIVIDEO_MODE = new ChannelMode("MULTIVIDEO_MODE", 2);
        $VALUES = $values();
    }

    private ChannelMode(String r1, int r2) {
        super(r1, r2);
    }

    public static ChannelMode valueOf(String r1) {
        return (ChannelMode) Enum.valueOf(ChannelMode.class, r1);
    }

    public static ChannelMode[] values() {
        return (ChannelMode[]) $VALUES.clone();
    }
}
