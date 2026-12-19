package com.yy.mobile.framework.revenuesdk.gift.requestparam;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a {

    @NotNull
    public static final C2667a h = null;
    private final long a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;
    private final int d;

    @NotNull
    private final String e;

    @NotNull
    private String f;

    @NotNull
    private String g;

    /* JADX INFO: renamed from: com.yy.mobile.framework.revenuesdk.gift.requestparam.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C2667a {
        private C2667a() {
        }

        public /* synthetic */ C2667a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        h = new C2667a(null);
    }

    public a(long r2, @NotNull String r4, @NotNull String r5, int r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, "pluginId");
        Intrinsics.checkNotNullParameter(r5, "sceneId");
        Intrinsics.checkNotNullParameter(r7, "ticket");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = "";
        this.g = "";
    }

    public final int a() {
        return this.d;
    }

    @NotNull
    public final String b() {
        return this.g;
    }

    @NotNull
    public final String c() {
        return this.f;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    @NotNull
    public final String e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof a) == true) goto L8;
        return false;
    L8:
        a r9 = (a) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r9.e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    @NotNull
    public final String f() {
        return this.e;
    }

    public final long g() {
        return this.a;
    }

    public final void h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public int hashCode() {
        return (((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d) * 31) + this.e.hashCode();
    }

    @NotNull
    public String toString() {
        return "GetClientChannelMappingParam(uid=" + this.a + ", pluginId=" + this.b + ", sceneId=" + this.c + ", appId=" + this.d + ", ticket=" + this.e + ')';
    }
}
