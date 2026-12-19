package com.yy.hiyo.channel.creator.lock.gridpasswordview;

/* JADX INFO: loaded from: classes7.dex */
public final enum PasswordType extends Enum<PasswordType> {
    private static final /* synthetic */ PasswordType[] $VALUES = null;
    public static final PasswordType NUMBER = null;
    public static final PasswordType TEXT = null;
    public static final PasswordType TEXTVISIBLE = null;
    public static final PasswordType TEXTWEB = null;

    static {
        PasswordType r0 = new PasswordType("NUMBER", 0);
        NUMBER = r0;
        PasswordType r1 = new PasswordType("TEXT", 1);
        TEXT = r1;
        PasswordType r3 = new PasswordType("TEXTVISIBLE", 2);
        TEXTVISIBLE = r3;
        PasswordType r5 = new PasswordType("TEXTWEB", 3);
        TEXTWEB = r5;
        $VALUES = new PasswordType[]{r0, r1, r3, r5};
    }

    private PasswordType(String r1, int r2) {
        super(r1, r2);
    }

    public static PasswordType valueOf(String r1) {
        return (PasswordType) Enum.valueOf(PasswordType.class, r1);
    }

    public static PasswordType[] values() {
        return (PasswordType[]) $VALUES.clone();
    }
}
