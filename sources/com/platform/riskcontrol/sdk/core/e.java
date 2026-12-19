package com.platform.riskcontrol.sdk.core;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    private Context a;
    private com.platform.riskcontrol.sdk.core.utils.b b;
    private String c;
    private com.platform.riskcontrol.sdk.core.utils.c d;
    private com.platform.riskcontrol.sdk.core.report.a e;
    private String f;
    private String g;

    @NonNull
    private String h;

    @Nullable
    private String i;
    private boolean j;
    private boolean k;

    static /* synthetic */ class a {
    }

    public static final class b {
        private Context a;
        private com.platform.riskcontrol.sdk.core.utils.b b;
        private String c;
        private com.platform.riskcontrol.sdk.core.utils.c d;
        private com.platform.riskcontrol.sdk.core.report.a e;
        private String f;
        private String g;

        @NonNull
        private String h;

        @Nullable
        private String i;
        private boolean j;
        private boolean k;

        private b() {
            this.f = "0";
            this.g = "0";
            this.h = "";
            this.j = true;
        }

        public static b a() {
            return new b();
        }

        public e b() {
            if (TextUtils.isEmpty(this.h) == true) goto L7;
            e r0 = new e(null);
            e.b(r0, this.a);
            e.e(r0, this.b);
            e.f(r0, this.c);
            e.g(r0, this.d);
            e.h(r0, this.e);
            e.i(r0, this.f);
            e.j(r0, this.g);
            e.k(r0, this.h);
            e.l(r0, this.i);
            e.a(r0, null);
            e.c(r0, this.j);
            e.d(r0, this.k);
            return r0;
        L7:
            throw new NullPointerException("httpHost cannot be null or empty");
        }

        public b c(String r1) {
            this.f = r1;
            return this;
        }

        public b d(String r1) {
            this.c = r1;
            return this;
        }

        public b e(Context r1) {
            this.a = r1;
            return this;
        }

        public b f(String r1) {
            this.g = r1;
            return this;
        }

        public b g(@Nullable String r1) {
            this.i = r1;
            return this;
        }

        public b h(@NonNull String r1) {
            this.h = r1;
            return this;
        }

        public b i(com.platform.riskcontrol.sdk.core.utils.b r1) {
            this.b = r1;
            return this;
        }

        public b j(com.platform.riskcontrol.sdk.core.report.a r1) {
            this.e = r1;
            return this;
        }

        public b k(com.platform.riskcontrol.sdk.core.utils.c r1) {
            this.d = r1;
            return this;
        }

        public b l(boolean r1) {
            this.j = r1;
            return this;
        }
    }

    private e() {
        this.f = "0";
        this.g = "0";
        this.h = "";
        this.i = "";
        this.j = true;
    }

    /* synthetic */ e(a r1) {
        this();
    }

    static /* synthetic */ com.yy.grace.a a(e r0, com.yy.grace.a r1) {
        r0.getClass();
        return r1;
    }

    static /* synthetic */ Context b(e r0, Context r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ boolean c(e r0, boolean r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ boolean d(e r0, boolean r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ com.platform.riskcontrol.sdk.core.utils.b e(e r0, com.platform.riskcontrol.sdk.core.utils.b r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ String f(e r0, String r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ com.platform.riskcontrol.sdk.core.utils.c g(e r0, com.platform.riskcontrol.sdk.core.utils.c r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ com.platform.riskcontrol.sdk.core.report.a h(e r0, com.platform.riskcontrol.sdk.core.report.a r1) {
        r0.e = r1;
        return r1;
    }

    static /* synthetic */ String i(e r0, String r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ String j(e r0, String r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ String k(e r0, String r1) {
        r0.h = r1;
        return r1;
    }

    static /* synthetic */ String l(e r0, String r1) {
        r0.i = r1;
        return r1;
    }

    public String m() {
        return this.f;
    }

    public Context n() {
        return this.a;
    }

    @Nullable
    public com.yy.grace.a o() {
        return null;
    }

    public String p() {
        return this.g;
    }

    @Nullable
    public String q() {
        return this.i;
    }

    @NonNull
    public String r() {
        return this.h;
    }

    public com.platform.riskcontrol.sdk.core.utils.b s() {
        return this.b;
    }

    public com.platform.riskcontrol.sdk.core.report.a t() {
        return this.e;
    }

    public com.platform.riskcontrol.sdk.core.utils.c u() {
        return this.d;
    }

    public boolean v() {
        return this.j;
    }

    public boolean w() {
        return this.k;
    }
}
