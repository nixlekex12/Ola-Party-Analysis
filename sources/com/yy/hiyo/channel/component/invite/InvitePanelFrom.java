package com.yy.hiyo.channel.component.invite;

/* JADX INFO: loaded from: classes6.dex */
public final enum InvitePanelFrom extends Enum<InvitePanelFrom> {
    private static final /* synthetic */ InvitePanelFrom[] $VALUES = null;
    public static final InvitePanelFrom CHANNEL_ACTIVITY = null;
    public static final InvitePanelFrom LIST_SOURCE_FROM_MORE = null;
    public static final InvitePanelFrom LIST_SOURCE_ONE = null;
    public static final InvitePanelFrom NONE = null;
    public static final InvitePanelFrom THREE_DIMEN_SHARE_CLICK = null;
    public static final InvitePanelFrom UNKNOWN_1 = null;
    private final int statisticCode;

    private static final /* synthetic */ InvitePanelFrom[] $values() {
        return new InvitePanelFrom[]{NONE, UNKNOWN_1, LIST_SOURCE_ONE, LIST_SOURCE_FROM_MORE, THREE_DIMEN_SHARE_CLICK, CHANNEL_ACTIVITY};
    }

    static {
        NONE = new InvitePanelFrom("NONE", 0, -1);
        UNKNOWN_1 = new InvitePanelFrom("UNKNOWN_1", 1, 0);
        LIST_SOURCE_ONE = new InvitePanelFrom("LIST_SOURCE_ONE", 2, 1);
        LIST_SOURCE_FROM_MORE = new InvitePanelFrom("LIST_SOURCE_FROM_MORE", 3, 2);
        THREE_DIMEN_SHARE_CLICK = new InvitePanelFrom("THREE_DIMEN_SHARE_CLICK", 4, -1);
        CHANNEL_ACTIVITY = new InvitePanelFrom("CHANNEL_ACTIVITY", 5, 4);
        $VALUES = $values();
    }

    private InvitePanelFrom(String r1, int r2, int r3) {
        super(r1, r2);
        this.statisticCode = r3;
    }

    public static InvitePanelFrom valueOf(String r1) {
        return (InvitePanelFrom) Enum.valueOf(InvitePanelFrom.class, r1);
    }

    public static InvitePanelFrom[] values() {
        return (InvitePanelFrom[]) $VALUES.clone();
    }

    public final int getStatisticCode() {
        return this.statisticCode;
    }
}
