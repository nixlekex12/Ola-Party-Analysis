package com.zing.zalo.zalosdk.oauth;

/* JADX INFO: loaded from: classes10.dex */
public final enum LoginChannel extends Enum<LoginChannel> {
    private static final /* synthetic */ LoginChannel[] $VALUES = null;
    public static final LoginChannel FACEBOOK = null;
    public static final LoginChannel GOOGLE = null;
    public static final LoginChannel GUEST = null;
    public static final LoginChannel ZALO = null;
    public static final LoginChannel ZINGME = null;
    private final String name;

    static {
        LoginChannel r0 = new LoginChannel("GUEST", 0, "GUEST");
        GUEST = r0;
        LoginChannel r1 = new LoginChannel("ZALO", 1, "ZALO");
        ZALO = r1;
        LoginChannel r3 = new LoginChannel("FACEBOOK", 2, "FACEBOOK");
        FACEBOOK = r3;
        LoginChannel r5 = new LoginChannel("GOOGLE", 3, "GOOGLE");
        GOOGLE = r5;
        LoginChannel r7 = new LoginChannel("ZINGME", 4, "ZINGME");
        ZINGME = r7;
        $VALUES = new LoginChannel[]{r0, r1, r3, r5, r7};
    }

    private LoginChannel(String r1, int r2, String r3) {
        super(r1, r2);
        this.name = r3;
    }

    public static LoginChannel valueOf(String r1) {
        return (LoginChannel) Enum.valueOf(LoginChannel.class, r1);
    }

    public static LoginChannel[] values() {
        return (LoginChannel[]) $VALUES.clone();
    }

    public boolean equalsName(String r2) {
        if (r2 != null) goto L5;
        return false;
    L5:
        return this.name.equals(r2);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.name;
    }
}
