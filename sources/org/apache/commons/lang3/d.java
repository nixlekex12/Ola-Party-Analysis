package org.apache.commons.lang3;

/* JADX INFO: loaded from: classes10.dex */
public class d {
    public static final String A = null;
    public static final String B = null;
    public static final String C = null;
    public static final String D = null;
    public static final String E = null;
    public static final String F = null;
    public static final String G = null;
    public static final String H = null;
    public static final String I = null;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final String f1043J = null;
    public static final String K = null;
    public static final String L = null;
    public static final String M = null;
    public static final String N = null;
    public static final String O = null;
    public static final String P = null;
    public static final String Q = null;
    public static final boolean R = false;
    public static final boolean S = false;
    public static final boolean T = false;
    public static final boolean U = false;
    public static final boolean V = false;
    public static final boolean W = false;
    public static final boolean X = false;
    public static final boolean Y = false;
    public static final boolean Z = false;
    public static final String a = null;
    public static final boolean a0 = false;
    public static final String b = null;
    public static final boolean b0 = false;
    public static final String c = null;
    public static final boolean c0 = false;
    public static final String d = null;
    public static final boolean d0 = false;
    public static final String e = null;
    public static final boolean e0 = false;
    public static final String f = null;
    public static final boolean f0 = false;
    public static final String g = null;
    public static final boolean g0 = false;
    public static final String h = null;
    public static final boolean h0 = false;
    public static final String i = null;
    public static final boolean i0 = false;
    public static final String j = null;
    public static final boolean j0 = false;
    public static final String k = null;
    public static final boolean k0 = false;
    public static final String l = null;
    public static final boolean l0 = false;
    public static final String m = null;
    public static final boolean m0 = false;
    public static final String n = null;
    public static final boolean n0 = false;
    public static final String o = null;
    public static final boolean o0 = false;
    public static final String p = null;
    public static final boolean p0 = false;
    public static final String q = null;
    public static final boolean q0 = false;
    public static final String r = null;
    public static final boolean r0 = false;
    public static final String s = null;
    public static final boolean s0 = false;
    public static final String t = null;
    public static final boolean t0 = false;
    private static final JavaVersion u = null;
    public static final boolean u0 = false;
    public static final String v = null;
    public static final boolean v0 = false;
    public static final String w = null;
    public static final boolean w0 = false;
    public static final String x = null;
    public static final boolean x0 = false;
    public static final String y = null;
    public static final boolean y0 = false;
    public static final String z = null;

    static {
        a = d("awt.toolkit");
        b = d("file.encoding");
        c = d("file.separator");
        d = d("java.awt.fonts");
        e = d("java.awt.graphicsenv");
        f = d("java.awt.headless");
        g = d("java.awt.printerjob");
        h = d("java.class.path");
        i = d("java.class.version");
        j = d("java.compiler");
        k = d("java.endorsed.dirs");
        l = d("java.ext.dirs");
        m = d("java.home");
        n = d("java.io.tmpdir");
        o = d("java.library.path");
        p = d("java.runtime.name");
        q = d("java.runtime.version");
        r = d("java.specification.name");
        s = d("java.specification.vendor");
        String r1 = d("java.specification.version");
        t = r1;
        u = JavaVersion.get(r1);
        v = d("java.util.prefs.PreferencesFactory");
        w = d("java.vendor");
        x = d("java.vendor.url");
        y = d("java.version");
        z = d("java.vm.info");
        A = d("java.vm.name");
        B = d("java.vm.specification.name");
        C = d("java.vm.specification.vendor");
        D = d("java.vm.specification.version");
        E = d("java.vm.vendor");
        F = d("java.vm.version");
        G = d("line.separator");
        H = d("os.arch");
        I = d("os.name");
        f1043J = d("os.version");
        K = d("path.separator");
        String r2 = "user.country";
        if (d("user.country") != null) goto L5;
        r2 = "user.region";
    L5:
        L = d(r2);
        M = d("user.dir");
        N = d("user.home");
        O = d("user.language");
        P = d("user.name");
        Q = d("user.timezone");
        R = a("1.1");
        S = a("1.2");
        T = a("1.3");
        U = a("1.4");
        V = a("1.5");
        W = a("1.6");
        X = a("1.7");
        Y = a("1.8");
        boolean r3 = c("AIX");
        Z = r3;
        boolean r4 = c("HP-UX");
        a0 = r4;
        b0 = c("OS/400");
        boolean r5 = c("Irix");
        c0 = r5;
        boolean r6 = false;
        if (c("Linux") == false) goto L8;
    L11:
        boolean r7 = true;
    L12:
        d0 = r7;
        e0 = c("Mac");
        boolean r8 = c("Mac OS X");
        f0 = r8;
        boolean r9 = c("FreeBSD");
        g0 = r9;
        boolean r10 = c("OpenBSD");
        h0 = r10;
        boolean r11 = c("NetBSD");
        i0 = r11;
        j0 = c("OS/2");
        boolean r12 = c("Solaris");
        k0 = r12;
        boolean r13 = c("SunOS");
        l0 = r13;
        if (r3 == true) goto L23;
        if (r4 == true) goto L23;
        if (r5 == true) goto L23;
        if (r7 == true) goto L23;
        if (r8 == true) goto L23;
        if (r12 == true) goto L23;
        if (r13 == true) goto L23;
        if (r9 == true) goto L23;
        if (r10 == true) goto L23;
        if (r11 == true) goto L23;
    L24:
        m0 = r6;
        n0 = c("Windows");
        o0 = b("Windows", "5.0");
        p0 = b("Windows", "5.2");
        q0 = b("Windows Server 2008", "6.1");
        r0 = b("Windows 9", "4.0");
        s0 = b("Windows 9", "4.1");
        t0 = b("Windows", "4.9");
        u0 = c("Windows NT");
        v0 = b("Windows", "5.1");
        w0 = b("Windows", "6.0");
        x0 = b("Windows", "6.1");
        y0 = b("Windows", "6.2");
        return;
    L23:
        r6 = true;
        goto L24
    L8:
        if (c("LINUX") == true) goto L11;
        r7 = false;
        goto L12
    }

    private static boolean a(String r1) {
        return f(t, r1);
    }

    private static boolean b(String r2, String r3) {
        return g(I, f1043J, r2, r3);
    }

    private static boolean c(String r1) {
        return h(I, r1);
    }

    private static String d(String r3) {
        return System.getProperty(r3);
    L4:
        System.err.println("Caught a SecurityException reading the system property '" + r3 + "'; the SystemUtils property value will default to null.");
        return null;
    }

    public static boolean e(JavaVersion r1) {
        return u.atLeast(r1);
    }

    static boolean f(String r1, String r2) {
        if (r1 != null) goto L6;
        return false;
    L6:
        return r1.startsWith(r2);
    }

    static boolean g(String r1, String r2, String r3, String r4) {
        if (r1 == null) goto L12;
        if (r2 != null) goto L7;
        return false;
    L7:
        if (r1.startsWith(r3) == true) goto L9;
        return false;
    L9:
        if (r2.startsWith(r4) == false) goto L14;
        return true;
    L14:
        return false;
    L12:
        return false;
    }

    static boolean h(String r1, String r2) {
        if (r1 != null) goto L6;
        return false;
    L6:
        return r1.startsWith(r2);
    }
}
