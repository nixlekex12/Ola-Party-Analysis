package com.yy.appbase.abtest.newab;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    @NotNull
    public static final a c = null;

    @NotNull
    private static final c d = null;

    @NotNull
    private static final c e = null;

    @NotNull
    private static final c f = null;

    @NotNull
    private static final c g = null;

    @NotNull
    private static final c h = null;

    @NotNull
    private static final c i = null;

    @NotNull
    private static final c j = null;

    @NotNull
    private static final c k = null;

    @NotNull
    private static final c l = null;

    @SerializedName("key")
    @NotNull
    private final String a;

    @SerializedName("value")
    @NotNull
    private String b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final c a() {
            return c.a();
        }

        @NotNull
        public final c b() {
            return c.b();
        }

        @NotNull
        public final c c() {
            return c.c();
        }

        @NotNull
        public final c d() {
            return c.d();
        }

        @NotNull
        public final c e() {
            return c.e();
        }

        @NotNull
        public final c f() {
            return c.f();
        }

        @NotNull
        public final c g() {
            return c.g();
        }

        @NotNull
        public final c h() {
            return c.h();
        }

        @NotNull
        public final c i() {
            return c.i();
        }
    }

    static {
        c = new a(null);
        d = new c("action", "1");
        e = new c("action", "2");
        f = new c("action", "3");
        g = new c("action", "4");
        h = new c("action", "5");
        i = new c("action", "6");
        j = new c("action", "7");
        k = new c("action", "8");
        l = new c("action", "9");
    }

    public c(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "value");
        this.a = r2;
        this.b = r3;
    }

    public static final /* synthetic */ c a() {
        return d;
    }

    public static final /* synthetic */ c b() {
        return e;
    }

    public static final /* synthetic */ c c() {
        return f;
    }

    public static final /* synthetic */ c d() {
        return g;
    }

    public static final /* synthetic */ c e() {
        return h;
    }

    public static final /* synthetic */ c f() {
        return i;
    }

    public static final /* synthetic */ c g() {
        return j;
    }

    public static final /* synthetic */ c h() {
        return k;
    }

    public static final /* synthetic */ c i() {
        return l;
    }

    public boolean equals(@Nullable Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof c) == false) goto L18;
        c r6 = (c) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L10;
    L16:
        return false;
    L10:
        if (TextUtils.isEmpty(this.b) == false) goto L12;
        return true;
    L12:
        if (TextUtils.isEmpty(r6.b) == false) goto L14;
        return true;
    L14:
        if (TextUtils.equals(this.b, r6.b) == false) goto L16;
        return true;
    L18:
        return false;
    }

    public int hashCode() {
        return (this.a.hashCode() * 7) + this.b.hashCode();
    }

    @NotNull
    public final String j() {
        return this.a;
    }

    @NotNull
    public final String k() {
        return this.b;
    }

    @NotNull
    public String toString() {
        return '{' + this.a + ',' + this.b + '}';
    }
}
