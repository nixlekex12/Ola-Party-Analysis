package com.zing.zalo.zalosdk.core.type;

/* JADX INFO: loaded from: classes10.dex */
public final enum EventType extends Enum<EventType> {
    private static final /* synthetic */ EventType[] $VALUES = null;
    public static final EventType AUTHEN = null;
    public static final EventType CRASH_LOG = null;
    public static final EventType DEEP_LINKING = null;
    public static final EventType GET_FRIEND = null;
    public static final EventType GET_INVITABLE_FRIEND = null;
    public static final EventType GET_PROFILE = null;
    public static final EventType OPEN_APP = null;
    public static final EventType OPEN_APP_BY_NOTIFICATION = null;
    public static final EventType POST_FEED = null;
    public static final EventType PROTECT_ACC = null;
    public static final EventType RECEIVE_NOTIFICATION = null;
    public static final EventType RECOVERY = null;
    public static final EventType SEND_APP_REQUEST = null;
    public static final EventType SEND_MSG = null;
    public static final EventType SEND_OA_MSG = null;
    public static final EventType SHARE = null;
    public static final EventType START_SCREEN = null;
    int code;

    static {
        EventType r0 = new EventType("OPEN_APP", 0, 1);
        OPEN_APP = r0;
        EventType r1 = new EventType("DEEP_LINKING", 1, 2);
        DEEP_LINKING = r1;
        EventType r4 = new EventType("SHARE", 2, 3);
        SHARE = r4;
        EventType r6 = new EventType("OPEN_APP_BY_NOTIFICATION", 3, 4);
        OPEN_APP_BY_NOTIFICATION = r6;
        EventType r8 = new EventType("RECEIVE_NOTIFICATION", 4, 5);
        RECEIVE_NOTIFICATION = r8;
        EventType r10 = new EventType("POST_FEED", 5, 6);
        POST_FEED = r10;
        EventType r12 = new EventType("SEND_APP_REQUEST", 6, 7);
        SEND_APP_REQUEST = r12;
        EventType r14 = new EventType("SEND_MSG", 7, 8);
        SEND_MSG = r14;
        EventType r13 = new EventType("SEND_OA_MSG", 8, 9);
        SEND_OA_MSG = r13;
        EventType r15 = new EventType("GET_FRIEND", 9, 10);
        GET_FRIEND = r15;
        EventType r11 = new EventType("GET_INVITABLE_FRIEND", 10, 11);
        GET_INVITABLE_FRIEND = r11;
        EventType r9 = new EventType("GET_PROFILE", 11, 12);
        GET_PROFILE = r9;
        EventType r7 = new EventType("AUTHEN", 12, 13);
        AUTHEN = r7;
        EventType r5 = new EventType("RECOVERY", 13, 14);
        RECOVERY = r5;
        EventType r3 = new EventType("PROTECT_ACC", 14, 15);
        PROTECT_ACC = r3;
        EventType r2 = new EventType("START_SCREEN", 15, 16);
        START_SCREEN = r2;
        EventType r16 = new EventType("CRASH_LOG", 16, 17);
        CRASH_LOG = r16;
        $VALUES = new EventType[]{r0, r1, r4, r6, r8, r10, r12, r14, r13, r15, r11, r9, r7, r5, r3, r2, r16};
    }

    private EventType(String r1, int r2, int r3) {
        super(r1, r2);
        this.code = r3;
    }

    public static EventType valueOf(String r1) {
        return (EventType) Enum.valueOf(EventType.class, r1);
    }

    public static EventType[] values() {
        return (EventType[]) $VALUES.clone();
    }

    public int getCode() {
        return this.code;
    }

    public String getEventName() {
        int r0 = this.code;
        if (r0 != 1) goto L7;
        return "open_app";
    L7:
        if (r0 != 2) goto L11;
        return "deep_linking";
    L11:
        if (r0 != 3) goto L15;
        return "share";
    L15:
        if (r0 != 4) goto L19;
        return "open_app_by_notification";
    L19:
        if (r0 != 5) goto L23;
        return "receive_notification";
    L23:
        if (r0 != 6) goto L27;
        return "post_feed";
    L27:
        if (r0 != 7) goto L31;
        return "send_app_request";
    L31:
        if (r0 != 8) goto L35;
        return "send_msg";
    L35:
        if (r0 != 9) goto L39;
        return "send_oa_msg";
    L39:
        if (r0 != 10) goto L43;
        return "get_friend";
    L43:
        if (r0 != 11) goto L47;
        return "get_invitable_friend";
    L47:
        if (r0 != 12) goto L51;
        return "get_profile";
    L51:
        if (r0 != 13) goto L55;
        return "authen";
    L55:
        if (r0 != 14) goto L59;
        return "recovery";
    L59:
        if (r0 != 15) goto L63;
        return "protect_acc";
    L63:
        if (r0 != 16) goto L66;
        return "start_screen";
    L66:
        return "crash_log";
    }
}
