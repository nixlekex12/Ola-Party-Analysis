package com.yy.hiyo.im.session.base.view;

/* JADX INFO: loaded from: classes8.dex */
public final enum PartySource extends Enum<PartySource> {
    private static final /* synthetic */ PartySource[] $VALUES = null;
    public static final PartySource CHANNEL = null;
    public static final PartySource IM = null;
    public static final PartySource VOICE_ROOM = null;

    private static final /* synthetic */ PartySource[] $values() {
        return new PartySource[]{IM, VOICE_ROOM, CHANNEL};
    }

    static {
        IM = new PartySource("IM", 0);
        VOICE_ROOM = new PartySource("VOICE_ROOM", 1);
        CHANNEL = new PartySource("CHANNEL", 2);
        $VALUES = $values();
    }

    private PartySource(String r1, int r2) {
        super(r1, r2);
    }

    public static PartySource valueOf(String r1) {
        return (PartySource) Enum.valueOf(PartySource.class, r1);
    }

    public static PartySource[] values() {
        return (PartySource[]) $VALUES.clone();
    }
}
