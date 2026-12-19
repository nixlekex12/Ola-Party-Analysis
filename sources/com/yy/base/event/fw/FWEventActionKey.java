package com.yy.base.event.fw;

/* JADX INFO: loaded from: classes5.dex */
public final enum FWEventActionKey extends Enum<FWEventActionKey> {
    private static final /* synthetic */ FWEventActionKey[] $VALUES = null;
    public static final FWEventActionKey FWAction_On_AppDb_Created = null;
    public static final FWEventActionKey FWAction_On_Bbs_Like_Changed = null;
    public static final FWEventActionKey FWAction_On_ChannelAgreementDialogExitClick = null;
    public static final FWEventActionKey FWAction_On_ChannelExit = null;
    public static final FWEventActionKey FWAction_On_ClickStartRadioCloudGame = null;
    public static final FWEventActionKey FWAction_On_DiscoverScrollIdle = null;
    public static final FWEventActionKey FWAction_On_Login_Success = null;
    public static final FWEventActionKey FWAction_On_Module_Launch_Finished = null;
    public static final FWEventActionKey FWAction_On_NetState_Changed = null;
    public static final FWEventActionKey FWAction_On_New3DDownloadDialogOK = null;
    public static final FWEventActionKey FWAction_On_Visitor_Add = null;
    public static final FWEventActionKey FWAction_On_WebSocket_State_Change = null;
    public static final FWEventActionKey FWAction_On_WorldFightingReceiveInvite = null;
    public static final FWEventActionKey FWAction_On_WorldFightingSendInvite = null;
    public static final FWEventActionKey FWAction_On_WorldFightingStateChange = null;
    public final String module;
    public final boolean sticky;

    static {
        FWEventActionKey r0 = new FWEventActionKey("FWAction_On_Module_Launch_Finished", 0, "app", false);
        FWAction_On_Module_Launch_Finished = r0;
        FWEventActionKey r1 = new FWEventActionKey("FWAction_On_AppDb_Created", 1, "datacenter", false);
        FWAction_On_AppDb_Created = r1;
        FWEventActionKey r3 = new FWEventActionKey("FWAction_On_WebSocket_State_Change", 2, "websocket", false);
        FWAction_On_WebSocket_State_Change = r3;
        FWEventActionKey r5 = new FWEventActionKey("FWAction_On_Login_Success", 3, "login", false);
        FWAction_On_Login_Success = r5;
        FWEventActionKey r7 = new FWEventActionKey("FWAction_On_NetState_Changed", 4, "net", false);
        FWAction_On_NetState_Changed = r7;
        FWEventActionKey r9 = new FWEventActionKey("FWAction_On_ChannelExit", 5, "channel", false);
        FWAction_On_ChannelExit = r9;
        FWEventActionKey r11 = new FWEventActionKey("FWAction_On_Bbs_Like_Changed", 6, "bbs", false);
        FWAction_On_Bbs_Like_Changed = r11;
        FWEventActionKey r14 = new FWEventActionKey("FWAction_On_Visitor_Add", 7, "user", false);
        FWAction_On_Visitor_Add = r14;
        FWEventActionKey r8 = new FWEventActionKey("FWAction_On_DiscoverScrollIdle", 8, "bbs", false);
        FWAction_On_DiscoverScrollIdle = r8;
        FWEventActionKey r12 = new FWEventActionKey("FWAction_On_WorldFightingSendInvite", 9, "channel-game", false);
        FWAction_On_WorldFightingSendInvite = r12;
        FWEventActionKey r15 = new FWEventActionKey("FWAction_On_WorldFightingReceiveInvite", 10, "channel-game", false);
        FWAction_On_WorldFightingReceiveInvite = r15;
        FWEventActionKey r10 = new FWEventActionKey("FWAction_On_ChannelAgreementDialogExitClick", 11, "channel", false);
        FWAction_On_ChannelAgreementDialogExitClick = r10;
        FWEventActionKey r4 = new FWEventActionKey("FWAction_On_New3DDownloadDialogOK", 12, "virtual-scene", false);
        FWAction_On_New3DDownloadDialogOK = r4;
        FWEventActionKey r13 = new FWEventActionKey("FWAction_On_WorldFightingStateChange", 13, "channel-game", false);
        FWAction_On_WorldFightingStateChange = r13;
        FWEventActionKey r6 = new FWEventActionKey("FWAction_On_ClickStartRadioCloudGame", 14, "cloud_game", false);
        FWAction_On_ClickStartRadioCloudGame = r6;
        $VALUES = new FWEventActionKey[]{r0, r1, r3, r5, r7, r9, r11, r14, r8, r12, r15, r10, r4, r13, r6};
    }

    private FWEventActionKey(String r1, int r2, String r3, boolean r4) {
        super(r1, r2);
        this.sticky = r4;
        this.module = r3;
    }

    public static FWEventActionKey valueOf(String r1) {
        return (FWEventActionKey) Enum.valueOf(FWEventActionKey.class, r1);
    }

    public static FWEventActionKey[] values() {
        return (FWEventActionKey[]) $VALUES.clone();
    }
}
