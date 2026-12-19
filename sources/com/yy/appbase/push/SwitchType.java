package com.yy.appbase.push;

/* JADX INFO: loaded from: classes5.dex */
public final enum SwitchType extends Enum<SwitchType> {
    private static final /* synthetic */ SwitchType[] $VALUES = null;
    public static final SwitchType CHANNEL = null;
    public static final SwitchType CHANNEL_IM = null;
    public static final SwitchType CHAT = null;
    public static final SwitchType INVITE = null;
    public static final SwitchType NO_DISTURB = null;
    private final int type;

    private static final /* synthetic */ SwitchType[] $values() {
        return new SwitchType[]{NO_DISTURB, CHAT, INVITE, CHANNEL, CHANNEL_IM};
    }

    static {
        NO_DISTURB = new SwitchType("NO_DISTURB", 0, 1);
        CHAT = new SwitchType("CHAT", 1, 2);
        INVITE = new SwitchType("INVITE", 2, 3);
        CHANNEL = new SwitchType("CHANNEL", 3, 4);
        CHANNEL_IM = new SwitchType("CHANNEL_IM", 4, 5);
        $VALUES = $values();
    }

    private SwitchType(String r1, int r2, int r3) {
        super(r1, r2);
        this.type = r3;
    }

    public static SwitchType valueOf(String r1) {
        return (SwitchType) Enum.valueOf(SwitchType.class, r1);
    }

    public static SwitchType[] values() {
        return (SwitchType[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }
}
