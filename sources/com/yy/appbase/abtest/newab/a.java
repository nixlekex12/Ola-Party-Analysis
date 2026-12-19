package com.yy.appbase.abtest.newab;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.abtest.i;
import com.yy.appbase.abtest.k;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements i {

    @NotNull
    public static final C0733a c = null;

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

    @JvmField
    @NotNull
    public static final a m = null;

    @SerializedName("abValue")
    @NotNull
    private b a;

    @SerializedName("hiidoValue")
    @NotNull
    private String b;

    /* JADX INFO: renamed from: com.yy.appbase.abtest.newab.a$a, reason: collision with other inner class name */
    public static final class C0733a {
        private C0733a() {
        }

        public /* synthetic */ C0733a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final a a(@NotNull JSONObject r7) {
            Intrinsics.checkNotNullParameter(r7, "json");
            b r8 = b.b.a(r7);
            String r0 = r8.getValue("hiido");
            int r3 = 0;
            if (r0.length() != 0) goto L5;
            boolean r1 = true;
        L6:
            if (r1 == false) goto L14;
            a[] r4 = {a.d, a.f, a.g, a.h, a.i, a.j, a.k, a.l};
        L8:
            if (r3 >= 8) goto L14;
            a r2 = r4[r3];
            if (Intrinsics.c(a.a(r2), r8) == true) goto L11;
            r3 = r3 + 1;
            goto L8
        L11:
            r0 = a.b(r2);
        L14:
            return new a(r8, r0);
        L5:
            r1 = false;
            goto L6
        }
    }

    static {
        c = new C0733a(null);
        b.a r1 = b.b;
        d = new a(r1.b(), "A");
        f = new a(r1.c(), "B");
        g = new a(r1.d(), "C");
        h = new a(r1.e(), "D");
        i = new a(r1.f(), "E");
        j = new a(r1.g(), "F");
        k = new a(r1.h(), "H");
        l = new a(r1.i(), "I");
        m = new a(r1.j(), "J");
    }

    public a(@NotNull b r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "abValue");
        Intrinsics.checkNotNullParameter(r3, "hiidoValue");
        this.a = r2;
        this.b = r3;
    }

    public static final /* synthetic */ b a(a r0) {
        return r0.a;
    }

    public static final /* synthetic */ String b(a r0) {
        return r0.b;
    }

    @JvmStatic
    @NotNull
    public static final a c(@NotNull JSONObject r1) {
        return c.a(r1);
    }

    @NotNull
    public k d() {
        return this.a;
    }

    public boolean equals(@Nullable Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof a) == true) goto L8;
        return false;
    L8:
        return Intrinsics.c(this.a, ((a) r2).a);
    }

    @Override // com.yy.appbase.abtest.i
    @NotNull
    public String getHiidoValue() {
        return this.b;
    }

    @Override // com.yy.appbase.abtest.i
    @NotNull
    public String getValue(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        return this.a.getValue(r2);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // com.yy.appbase.abtest.k
    public boolean isValid() {
        return this.a.isValid();
    }

    @NotNull
    public String toString() {
        return this.a.toString();
    }
}
