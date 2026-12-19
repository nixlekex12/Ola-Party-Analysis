package com.zing.zalo.zalosdk.oauth;

/* JADX INFO: loaded from: classes10.dex */
public final enum Permissions extends Enum<Permissions> {
    private static final /* synthetic */ Permissions[] $VALUES = null;
    public static final Permissions ZOP_GetFriendsList = null;
    public static final Permissions ZOP_GetProfile = null;
    public static final Permissions ZOP_PushFeed = null;
    public static final Permissions ZOP_SendMessage = null;
    private final String text;

    static {
        Permissions r0 = new Permissions("ZOP_GetProfile", 0, "ZOP_GetProfile");
        ZOP_GetProfile = r0;
        Permissions r1 = new Permissions("ZOP_GetFriendsList", 1, "ZOP_GetFriendsList");
        ZOP_GetFriendsList = r1;
        Permissions r3 = new Permissions("ZOP_PushFeed", 2, "ZOP_PushFeed");
        ZOP_PushFeed = r3;
        Permissions r5 = new Permissions("ZOP_SendMessage", 3, "ZOP_SendMessage");
        ZOP_SendMessage = r5;
        $VALUES = new Permissions[]{r0, r1, r3, r5};
    }

    private Permissions(String r1, int r2, String r3) {
        super(r1, r2);
        this.text = r3;
    }

    public static Permissions valueOf(String r1) {
        return (Permissions) Enum.valueOf(Permissions.class, r1);
    }

    public static Permissions[] values() {
        return (Permissions[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.text;
    }
}
