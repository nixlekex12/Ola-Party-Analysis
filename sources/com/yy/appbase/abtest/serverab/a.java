package com.yy.appbase.abtest.serverab;

import com.yy.appbase.abtest.i;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements i {

    @NotNull
    public static final C0735a c = null;

    @JvmField
    @NotNull
    public static final a d = null;

    @JvmField
    @NotNull
    public static final a f = null;

    @JvmField
    @NotNull
    public static final a g = null;

    @JvmField
    @NotNull
    public static final a h = null;

    @JvmField
    @NotNull
    public static final a i = null;

    @JvmField
    @NotNull
    public static final a j = null;

    @JvmField
    @NotNull
    public static final a k = null;

    @JvmField
    @NotNull
    public static final a l = null;

    @NotNull
    private final String a;

    @NotNull
    private final com.yy.appbase.abtest.c b;

    /* JADX INFO: renamed from: com.yy.appbase.abtest.serverab.a$a, reason: collision with other inner class name */
    public static final class C0735a {
        private C0735a() {
        }

        public /* synthetic */ C0735a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final a a(@NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r3, "groupValue");
            Intrinsics.checkNotNullParameter(r4, "hiidoValue");
            return new a(r3, r4, null);
        }
    }

    static {
        c = new C0735a(null);
        com.yy.appbase.abtest.newab.c.a r1 = com.yy.appbase.abtest.newab.c.c;
        d = new a(r1.a().k(), "A");
        f = new a(r1.b().k(), "B");
        g = new a(r1.c().k(), "C");
        h = new a(r1.d().k(), "D");
        i = new a(r1.e().k(), "E");
        j = new a(r1.f().k(), "F");
        k = new a(r1.g().k(), "H");
        l = new a(r1.h().k(), "I");
    }

    private a(String r1, String r2) {
        this.a = r2;
        this.b = new com.yy.appbase.abtest.c(r1);
    }

    public /* synthetic */ a(String r1, String r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 == null) goto L8;
        Class<?> r2 = r4.getClass();
    L10:
        if (Intrinsics.c(a.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.appbase.abtest.serverab.ServerAB");
        if (Intrinsics.c(this.b, ((a) r4).b) == true) goto L15;
        return false;
    L15:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    @Override // com.yy.appbase.abtest.i
    @NotNull
    public String getHiidoValue() {
        return this.a;
    }

    @Override // com.yy.appbase.abtest.i
    @NotNull
    public String getValue(@NotNull String r1) {
        return i.a.a(this, r1);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @Override // com.yy.appbase.abtest.k
    public boolean isValid() {
        return this.b.isValid();
    }
}
