package com.xiaomi.push;

/* JADX INFO: loaded from: classes4.dex */
public class j {
    private static int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static final String f601a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static final boolean f602a = false;
    public static final boolean b = false;
    public static final boolean c = false;
    public static final boolean d = false;
    public static boolean e;
    public static final boolean f = false;
    public static final boolean g = false;

    static {
        if (l.f603a == false) goto L5;
        String r0 = "ONEBOX";
    L6:
        f601a = r0;
        boolean r2 = r0.contains("2A2FE0D7");
        f602a = r2;
        boolean r3 = false;
        if (r2 == false) goto L9;
    L12:
        boolean r4 = true;
    L13:
        b = r4;
        c = "LOGABLE".equalsIgnoreCase(r0);
        d = r0.contains("YY");
        e = r0.equalsIgnoreCase("TEST");
        f = "BETA".equalsIgnoreCase(r0);
        if (r0.startsWith("RC") == false) goto L16;
        r3 = true;
    L16:
        g = r3;
        a = 1;
        if (r0.equalsIgnoreCase("SANDBOX") == false) goto L21;
        int r1 = 2;
    L19:
        a = r1;
        return;
    L21:
        if (r0.equalsIgnoreCase("ONEBOX") == false) goto L23;
        r1 = 3;
        goto L19
    L23:
        a = 1;
        return;
    L9:
        if ("DEBUG".equalsIgnoreCase(r0) == true) goto L12;
        r4 = false;
        goto L13
    L5:
        r0 = "@SHIP.TO.2A2FE0D7@";
        goto L6
    }

    public static int a() {
        return a;
    }

    public static void a(int r0) {
        a = r0;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m582a() {
        if (a != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean b() {
        if (a != 3) goto L5;
        return true;
    L5:
        return false;
    }
}
