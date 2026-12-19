package com.yy.appbase.socialmdeia;

import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class SocialMediaInfo {
    private final boolean a;
    private final boolean b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;

    @NotNull
    private final String f;

    @NotNull
    private final String g;

    @NotNull
    private final SocialMediaSource h;

    @NotNull
    private final j i;

    public SocialMediaInfo(@Nullable Boolean r2, @Nullable Boolean r3, @Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, @NotNull SocialMediaSource r9) {
        Intrinsics.checkNotNullParameter(r9, "source");
        this.i = k.b(SocialMediaInfo$ext$2.INSTANCE);
        boolean r0 = false;
        if (r2 == null) goto L5;
        boolean r10 = r2.booleanValue();
    L6:
        this.a = r10;
        if (r3 == null) goto L9;
        r0 = r3.booleanValue();
    L9:
        this.b = r0;
        if (r4 != null) goto L12;
        r4 = "";
    L12:
        this.c = r4;
        if (r5 != null) goto L15;
        r5 = "";
    L15:
        this.d = r5;
        if (r6 != null) goto L18;
        r6 = "";
    L18:
        this.e = r6;
        if (r7 != null) goto L21;
        r7 = "";
    L21:
        this.f = r7;
        if (r8 != null) goto L24;
        r8 = "";
    L24:
        this.g = r8;
        this.h = r9;
        return;
    L5:
        r10 = false;
        goto L6
    }

    private final Map<String, Object> c() {
        return (Map) this.i.getValue();
    }

    public final boolean a() {
        if (this.a == true) goto L5;
    L7:
        return false;
    L5:
        if (this.b == false) goto L7;
        return true;
    }

    @NotNull
    public final String b() {
        return this.g;
    }

    @NotNull
    public final String d() {
        return this.d;
    }

    @NotNull
    public final String e() {
        return this.e;
    }

    @NotNull
    public final String f() {
        return this.f;
    }

    @NotNull
    public final SocialMediaSource g() {
        return this.h;
    }

    @NotNull
    public final String h() {
        return this.c;
    }

    public final void i(@NotNull String r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "value");
        c().put(r2, r3);
    }

    @NotNull
    public String toString() {
        return "SocialMediaInfo(enable=" + this.a + ", expose=" + this.b + ", packageName='" + this.f + "', appUri='" + this.g + "',jumpUrl='" + this.e + "', ext=" + c() + ')';
    }
}
