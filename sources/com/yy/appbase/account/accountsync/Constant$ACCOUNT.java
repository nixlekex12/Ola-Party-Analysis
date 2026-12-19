package com.yy.appbase.account.accountsync;

/* JADX INFO: loaded from: classes5.dex */
public final enum Constant$ACCOUNT extends Enum<Constant$ACCOUNT> {
    private static final /* synthetic */ Constant$ACCOUNT[] $VALUES = null;
    public static final Constant$ACCOUNT NAME = null;
    public static final Constant$ACCOUNT PASSWORD = null;
    public static final Constant$ACCOUNT TYPE = null;
    private String desc;

    static {
        Constant$ACCOUNT r0 = new Constant$ACCOUNT("TYPE", 0, "com.yy.hago.accountSync");
        TYPE = r0;
        Constant$ACCOUNT r1 = new Constant$ACCOUNT("NAME", 1, "yy_hago");
        NAME = r1;
        Constant$ACCOUNT r3 = new Constant$ACCOUNT("PASSWORD", 2, "admin");
        PASSWORD = r3;
        $VALUES = new Constant$ACCOUNT[]{r0, r1, r3};
    }

    private Constant$ACCOUNT(String r1, int r2, String r3) {
        super(r1, r2);
        this.desc = r3;
    }

    public static Constant$ACCOUNT valueOf(String r1) {
        return (Constant$ACCOUNT) Enum.valueOf(Constant$ACCOUNT.class, r1);
    }

    public static Constant$ACCOUNT[] values() {
        return (Constant$ACCOUNT[]) $VALUES.clone();
    }

    public String getDesc() {
        return this.desc;
    }
}
