package com.yy.appbase.abtest.newab;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.abtest.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class b implements k {

    @NotNull
    public static final a b = null;

    @NotNull
    private static final b c = null;

    @NotNull
    private static final b d = null;

    @NotNull
    private static final b f = null;

    @NotNull
    private static final b g = null;

    @NotNull
    private static final b h = null;

    @NotNull
    private static final b i = null;

    @NotNull
    private static final b j = null;

    @NotNull
    private static final b k = null;

    @NotNull
    private static final b l = null;

    @SerializedName("list")
    @NotNull
    private List<c> a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final b a(@NotNull JSONObject r8) {
            Intrinsics.checkNotNullParameter(r8, "json");
            b r0 = new b();
            Iterator<String> r1 = r8.keys();
        L4:
            if (r1.hasNext() == false) goto L6;
            String r2 = r1.next();
            String r3 = r8.getString(r2);
            List r4 = b.j(r0);
            Intrinsics.checkNotNullExpressionValue(r2, "key");
            Intrinsics.checkNotNullExpressionValue(r3, "value");
            r4.add(new c(r2, r3));
            goto L4
        L6:
            return r0;
        }

        @NotNull
        public final b b() {
            return b.a();
        }

        @NotNull
        public final b c() {
            return b.b();
        }

        @NotNull
        public final b d() {
            return b.c();
        }

        @NotNull
        public final b e() {
            return b.d();
        }

        @NotNull
        public final b f() {
            return b.e();
        }

        @NotNull
        public final b g() {
            return b.f();
        }

        @NotNull
        public final b h() {
            return b.g();
        }

        @NotNull
        public final b i() {
            return b.h();
        }

        @NotNull
        public final b j() {
            return b.i();
        }
    }

    static {
        b = new a(null);
        c.a r3 = c.c;
        c = new b(new c[]{r3.a()});
        d = new b(new c[]{r3.b()});
        f = new b(new c[]{r3.c()});
        g = new b(new c[]{r3.d()});
        h = new b(new c[]{r3.e()});
        i = new b(new c[]{r3.f()});
        j = new b(new c[]{r3.g()});
        k = new b(new c[]{r3.h()});
        l = new b(new c[]{r3.i()});
    }

    public b() {
        this.a = new ArrayList();
    }

    public b(@NotNull c... r2) {
        Intrinsics.checkNotNullParameter(r2, "items");
        ArrayList r0 = new ArrayList();
        this.a = r0;
        r.B(r0, r2);
    }

    public static final /* synthetic */ b a() {
        return c;
    }

    public static final /* synthetic */ b b() {
        return d;
    }

    public static final /* synthetic */ b c() {
        return f;
    }

    public static final /* synthetic */ b d() {
        return g;
    }

    public static final /* synthetic */ b e() {
        return h;
    }

    public static final /* synthetic */ b f() {
        return i;
    }

    public static final /* synthetic */ b g() {
        return j;
    }

    public static final /* synthetic */ b h() {
        return k;
    }

    public static final /* synthetic */ b i() {
        return l;
    }

    public static final /* synthetic */ List j(b r0) {
        return r0.a;
    }

    public boolean equals(@Nullable Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if ((r7 instanceof b) == false) goto L22;
        b r8 = (b) r7;
        if (com.yy.base.utils.r.f(r8.a) == true) goto L22;
        if (com.yy.base.utils.r.f(this.a) == true) goto L22;
        List<c> r1 = this.a;
        List<c> r3 = r8.a;
        if (r1.size() <= r8.a.size()) goto L15;
        r1 = r8.a;
        r3 = this.a;
    L15:
        Iterator<T> r9 = r1.iterator();
    L17:
        if (r9.hasNext() == false) goto L21;
        if (r3.contains((c) r9.next()) == true) goto L17;
        return false;
    L21:
        return true;
    L22:
        return false;
    }

    @NotNull
    public final String getValue(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "key");
        Iterator<T> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        c r1 = (c) r0.next();
        if (Intrinsics.c(r4, r1.j()) == false) goto L4;
        return r1.k();
    L9:
        return "";
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // com.yy.appbase.abtest.k
    public boolean isValid() {
        return !this.a.isEmpty();
    }

    @NotNull
    public String toString() {
        return this.a.toString();
    }
}
