package com.bykv.vk.openvk.preload.a;

/* JADX INFO: loaded from: classes.dex */
public abstract enum s extends Enum<s> {
    public static final s a = null;
    public static final s b = null;
    private static final /* synthetic */ s[] c = null;

    static {
        final String r1 = "DEFAULT";
        s r0 = new AnonymousClass1(r1);
        a = r0;
        final String r2 = "STRING";
        s r3 = new AnonymousClass2(r2);
        b = r3;
        c = new s[]{r0, r3};
    }

    private s(String r1, int r2) {
        super(r1, r2);
    }

    /* synthetic */ s(String r1, int r2, byte r3) {
        this(r1, r2);
    }

    public static s valueOf(String r1) {
        return (s) Enum.valueOf(s.class, r1);
    }

    public static s[] values() {
        return (s[]) c.clone();
    }
}
