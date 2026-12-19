package com.yy.gslbsdk.control;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private boolean a;

    static /* synthetic */ class a {
    }

    /* JADX INFO: renamed from: com.yy.gslbsdk.control.b$b, reason: collision with other inner class name */
    private static final class C0995b {
        private static final b a = null;

        static {
            a = new b(null);
        }

        static /* synthetic */ b a() {
            return a;
        }
    }

    private b() {
    }

    /* synthetic */ b(a r1) {
        this();
    }

    public static b c() {
        return C0995b.a();
    }

    public boolean a() {
        return true;
    }

    public boolean b() {
        if ((com.yy.gslbsdk.control.a.l().h() & 2) > 0) goto L5;
    L7:
        return false;
    L5:
        if (this.a == false) goto L7;
        return true;
    }

    public boolean d() {
        return this.a;
    }

    public String toString() {
        return "NetworkStatus{ipv6Enable=" + this.a + '}';
    }
}
