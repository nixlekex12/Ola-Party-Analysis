package com.yy.hiyo.game.service.bean;

import java.util.Map;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    @NotNull
    public static final a e = null;

    @NotNull
    private static final m f = null;
    private final long a;
    private final int b;

    @NotNull
    private final String c;

    @NotNull
    private final Map<Long, Long> d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final m a() {
            return m.a();
        }
    }

    static {
        e = new a(null);
        f = new m(0, 0, null, null, 15, null);
    }

    public m() {
        this(0, 0, null, null, 15, null);
    }

    public m(long r2, int r4, @NotNull String r5, @NotNull Map<Long, Long> r6) {
        Intrinsics.checkNotNullParameter(r5, "lang");
        Intrinsics.checkNotNullParameter(r6, "staticVersions");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
    }

    public /* synthetic */ m(long r7, int r9, String r10, Map r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 1) == 0) goto L5;
        r7 = 0;
    L5:
        long r1 = r7;
        if ((r12 & 2) == 0) goto L8;
        int r3 = 0;
    L10:
        if ((r12 & 4) == 0) goto L12;
        r10 = "";
    L12:
        String r4 = r10;
        if ((r12 & 8) == 0) goto L15;
        r11 = j0.h();
    L15:
        this(r1, r3, r4, r11);
        return;
    L8:
        r3 = r9;
        goto L10
    }

    public static final /* synthetic */ m a() {
        return f;
    }

    public final long b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    @NotNull
    public final String d() {
        return this.c;
    }

    @NotNull
    public final Map<Long, Long> e() {
        return this.d;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof m) == true) goto L8;
        return false;
    L8:
        m r9 = (m) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        return "HomeGameParam(gameVersion=" + this.a + ", group=" + this.b + ", lang='" + this.c + "', staticVersions=" + this.d.size() + ')';
    }
}
