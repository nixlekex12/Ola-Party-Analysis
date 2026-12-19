package com.yy.appbase.widget.barrage;

import androidx.annotation.ColorInt;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private String a;
    private String b;

    @ColorInt
    private int c;

    /* JADX INFO: renamed from: com.yy.appbase.widget.barrage.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0795a {
    }

    public static class b {
        private a a;

        public b() {
            this.a = new a(null);
        }

        public b a(String r2) {
            a.a(this.a, r2);
            return this;
        }

        public b b(@ColorInt int r2) {
            a.c(this.a, r2);
            return this;
        }

        public a c() {
            return this.a;
        }

        public b d(String r2) {
            a.b(this.a, r2);
            return this;
        }
    }

    private a() {
    }

    /* synthetic */ a(C0795a r1) {
        this();
    }

    static /* synthetic */ String a(a r0, String r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ String b(a r0, String r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ int c(a r0, int r1) {
        r0.c = r1;
        return r1;
    }

    public static b d() {
        return new b();
    }

    public String e() {
        return this.a;
    }

    public int f() {
        return this.c;
    }

    public String g() {
        return this.b;
    }
}
