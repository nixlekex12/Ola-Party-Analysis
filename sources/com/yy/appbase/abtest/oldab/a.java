package com.yy.appbase.abtest.oldab;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.abtest.c;
import com.yy.appbase.abtest.i;
import com.yy.appbase.abtest.k;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements i {

    @NotNull
    public static final C0734a c = null;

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

    @SerializedName("hiidoValue")
    @NotNull
    private String a;

    @SerializedName("abValue")
    @NotNull
    private c b;

    /* JADX INFO: renamed from: com.yy.appbase.abtest.oldab.a$a, reason: collision with other inner class name */
    public static final class C0734a {
        private C0734a() {
        }

        public /* synthetic */ C0734a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @Nullable
        public final a a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "hiidoValue");
            a r0 = a.d;
            if (Intrinsics.c(r3, r0.getHiidoValue()) == false) goto L5;
            return r0;
        L5:
            a r1 = a.f;
            if (Intrinsics.c(r3, r1.getHiidoValue()) == false) goto L8;
            return r1;
        L8:
            a r2 = a.g;
            if (Intrinsics.c(r3, r2.getHiidoValue()) == false) goto L11;
            return r2;
        L11:
            a r4 = a.h;
            if (Intrinsics.c(r3, r4.getHiidoValue()) == false) goto L14;
            return r4;
        L14:
            a r5 = a.i;
            if (Intrinsics.c(r3, r5.getHiidoValue()) == false) goto L17;
            return r5;
        L17:
            return null;
        }
    }

    static {
        c = new C0734a(null);
        com.yy.appbase.abtest.newab.c.a r1 = com.yy.appbase.abtest.newab.c.c;
        d = new a(r1.a().k(), "A");
        f = new a(r1.b().k(), "B");
        g = new a(r1.c().k(), "C");
        h = new a(r1.d().k(), "D");
        i = new a(r1.e().k(), "E");
        j = new a("-1", "RANDOM");
    }

    public a(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "value");
        Intrinsics.checkNotNullParameter(r3, "hiidoValue");
        this.a = r3;
        this.b = new c("");
        this.b = new c(r2);
    }

    @JvmStatic
    @Nullable
    public static final a a(@NotNull String r1) {
        return c.a(r1);
    }

    @NotNull
    public k b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof a) == true) goto L8;
        return false;
    L8:
        return Intrinsics.c(this.b, ((a) r2).b);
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
        return this.b.hashCode();
    }

    @Override // com.yy.appbase.abtest.k
    public boolean isValid() {
        return this.b.isValid();
    }

    @NotNull
    public String toString() {
        return this.b.toString();
    }
}
