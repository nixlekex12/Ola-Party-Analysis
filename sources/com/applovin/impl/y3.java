package com.applovin.impl;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class y3 {
    private static final a a = null;
    private static final a b = null;
    private static final a c = null;

    public static class a {
        private final String a;
        private final qj b;

        a(String r1, qj r2) {
            this.a = r1;
            this.b = r2;
        }

        static /* synthetic */ String a(a r0) {
            return r0.a;
        }

        public String a() {
            return this.a;
        }

        public String a(Context r1) {
            Boolean r2 = b(r1);
            if (r2 != null) goto L7;
            return "No value set";
        L7:
            return r2.toString();
        }

        public Boolean b(Context r3) {
            if (r3 != null) goto L7;
            com.applovin.impl.sdk.t.h("AppLovinSdk", "Failed to get value for key: " + this.b);
            return null;
        L7:
            return (Boolean) sj.a(this.b, null, r3);
        }
    }

    static {
        a = new a("Age Restricted User", qj.m);
        b = new a("Has User Consent", qj.l);
        c = new a("\"Do Not Sell\"", qj.n);
    }

    public static a a() {
        return c;
    }

    public static String a(Context r2) {
        return a(a, r2) + a(b, r2) + a(c, r2);
    }

    private static String a(a r2, Context r3) {
        return "\n" + a.a(r2) + " - " + r2.a(r3);
    }

    private static boolean a(qj r2, Boolean r3, Context r4) {
        if (r4 != null) goto L6;
        com.applovin.impl.sdk.t.h("AppLovinSdk", "Failed to update compliance value for key: " + r2);
        return false;
    L6:
        Boolean r1 = (Boolean) sj.a(r2, null, r4);
        sj.b(r2, r3, r4);
        if (r1 == null) goto L11;
        if (r1 == r3) goto L12;
        return true;
    L12:
        return false;
    L11:
        return true;
    }

    public static boolean a(boolean r1, Context r2) {
        return a(qj.n, Boolean.valueOf(r1), r2);
    }

    public static a b() {
        return b;
    }

    public static boolean b(boolean r1, Context r2) {
        return a(qj.l, Boolean.valueOf(r1), r2);
    }

    public static a c() {
        return a;
    }

    public static boolean c(boolean r1, Context r2) {
        return a(qj.m, Boolean.valueOf(r1), r2);
    }
}
