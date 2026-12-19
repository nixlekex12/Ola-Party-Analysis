package com.xiaomi.push;

/* JADX INFO: loaded from: classes4.dex */
public final enum bg extends Enum<bg> {
    public static final bg a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final /* synthetic */ bg[] f189a = null;
    public static final bg b = null;
    public static final bg c = null;
    public static final bg d = null;
    public static final bg e = null;
    public static final bg f = null;
    public static final bg g = null;
    public static final bg h = null;
    public static final bg i = null;
    public static final bg j = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public final String f190a;

    static {
        bg r0 = new bg("COMMAND_REGISTER", 0, "register");
        a = r0;
        bg r1 = new bg("COMMAND_UNREGISTER", 1, "unregister");
        b = r1;
        bg r3 = new bg("COMMAND_SET_ALIAS", 2, "set-alias");
        c = r3;
        bg r5 = new bg("COMMAND_UNSET_ALIAS", 3, "unset-alias");
        d = r5;
        bg r7 = new bg("COMMAND_SET_ACCOUNT", 4, "set-account");
        e = r7;
        bg r9 = new bg("COMMAND_UNSET_ACCOUNT", 5, "unset-account");
        f = r9;
        bg r11 = new bg("COMMAND_SUBSCRIBE_TOPIC", 6, "subscribe-topic");
        g = r11;
        bg r13 = new bg("COMMAND_UNSUBSCRIBE_TOPIC", 7, "unsubscibe-topic");
        h = r13;
        bg r12 = new bg("COMMAND_SET_ACCEPT_TIME", 8, "accept-time");
        i = r12;
        bg r10 = new bg("COMMAND_CHK_VDEVID", 9, "check-vdeviceid");
        j = r10;
        f189a = new bg[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10};
    }

    private bg(String r1, int r2, String r3) {
        super(r1, r2);
        this.f190a = r3;
    }

    public static bg valueOf(String r1) {
        return (bg) Enum.valueOf(bg.class, r1);
    }

    public static bg[] values() {
        return (bg[]) f189a.clone();
    }
}
