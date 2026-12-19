package com.yy.appbase.nation;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.SystemUtils;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final Map<String, String> e;

    public a(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull Map<String, String> r6) {
        Intrinsics.checkNotNullParameter(r2, "code");
        Intrinsics.checkNotNullParameter(r3, "name");
        Intrinsics.checkNotNullParameter(r4, "flag");
        Intrinsics.checkNotNullParameter(r5, "rectFlag");
        Intrinsics.checkNotNullParameter(r6, "localizedNames");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        String r0 = SystemUtils.n();
        Intrinsics.checkNotNullExpressionValue(r0, "getSystemLanguage()");
        Locale r1 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(r1, "getDefault()");
        String r2 = r0.toLowerCase(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String).toLowerCase(locale)");
        String r3 = this.e.get(r2);
        if (CommonExtensionsKt.k(r3) == false) goto L6;
        Intrinsics.e(r3);
        return r3;
    L6:
        return this.b;
    }

    @NotNull
    public final String d() {
        return this.d;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    @NotNull
    public String toString() {
        return "NationBean(code=" + this.a + ", name=" + this.b + ", flag=" + this.c + ", rectFlag=" + this.d + ", localizedNames=" + this.e + ')';
    }
}
