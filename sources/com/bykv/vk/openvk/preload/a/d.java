package com.bykv.vk.openvk.preload.a;

/* JADX INFO: loaded from: classes.dex */
public abstract enum d extends Enum<d> implements e {
    public static final d a = null;
    public static final d b = null;
    public static final d c = null;
    public static final d d = null;
    public static final d e = null;
    public static final d f = null;
    private static final /* synthetic */ d[] g = null;

    static {
        final String r1 = "IDENTITY";
        d r0 = new AnonymousClass1(r1);
        a = r0;
        final String r2 = "UPPER_CAMEL_CASE";
        d r3 = new AnonymousClass2(r2);
        b = r3;
        final String r4 = "UPPER_CAMEL_CASE_WITH_SPACES";
        d r5 = new AnonymousClass3(r4);
        c = r5;
        final String r6 = "LOWER_CASE_WITH_UNDERSCORES";
        d r7 = new AnonymousClass4(r6);
        d = r7;
        final String r8 = "LOWER_CASE_WITH_DASHES";
        d r9 = new AnonymousClass5(r8);
        e = r9;
        final String r10 = "LOWER_CASE_WITH_DOTS";
        d r11 = new AnonymousClass6(r10);
        f = r11;
        g = new d[]{r0, r3, r5, r7, r9, r11};
    }

    private d(String r1, int r2) {
        super(r1, r2);
    }

    /* synthetic */ d(String r1, int r2, byte r3) {
        this(r1, r2);
    }

    static String a(String r5) {
        int r0 = r5.length() - 1;
        int r3 = 0;
    L4:
        if (Character.isLetter(r5.charAt(r3)) == true) goto L7;
        if (r3 >= r0) goto L7;
        r3 = r3 + 1;
    L7:
        char r1 = r5.charAt(r3);
        if (Character.isUpperCase(r1) == false) goto L10;
        return r5;
    L10:
        char r2 = Character.toUpperCase(r1);
        if (r3 != 0) goto L15;
        return r2 + r5.substring(1);
    L15:
        return r5.substring(0, r3) + r2 + r5.substring(r3 + 1);
    }

    static String a(String r5, String r6) {
        StringBuilder r0 = new StringBuilder();
        int r1 = r5.length();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L11;
        char r3 = r5.charAt(r2);
        if (Character.isUpperCase(r3) == false) goto L9;
        if (r0.length() == 0) goto L9;
        r0.append(r6);
    L9:
        r0.append(r3);
        r2 = r2 + 1;
        goto L3
    L11:
        return r0.toString();
    }

    public static d valueOf(String r1) {
        return (d) Enum.valueOf(d.class, r1);
    }

    public static d[] values() {
        return (d[]) g.clone();
    }
}
