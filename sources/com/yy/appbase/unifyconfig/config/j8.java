package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.SystemUtils;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class j8 {

    @SerializedName("default")
    @NotNull
    private String a;

    @SerializedName("multiLang")
    @Nullable
    private Map<String, String> b;

    public j8() {
        this.a = "";
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @Nullable
    public final String b() {
        Map<String, String> r0 = this.b;
        if (r0 == null) goto L7;
        String r1 = SystemUtils.f();
        Intrinsics.checkNotNullExpressionValue(r1, "getLang()");
        String r2 = r1.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        String r3 = r0.get(r2);
        if (r3 == null) goto L7;
        return r3;
    L7:
        return this.a;
    }

    @Nullable
    public final Map<String, String> c() {
        return this.b;
    }

    public final void d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void e(@Nullable Map<String, String> r1) {
        this.b = r1;
    }
}
