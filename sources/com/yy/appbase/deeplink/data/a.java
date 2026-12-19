package com.yy.appbase.deeplink.data;

import com.yy.appbase.service.home.DiscoverPageType;
import com.yy.appbase.service.home.PageType;
import com.yy.appbase.service.home.PlayTabType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private final boolean a;

    @NotNull
    private final PlayTabType b;

    @Nullable
    private final DiscoverPageType c;

    @NotNull
    private final PageType d;
    private boolean e;

    public a() {
        this(false, null, null, null, 15, null);
    }

    public a(@NotNull DiscoverPageType r3, @NotNull PageType r4) {
        Intrinsics.checkNotNullParameter(r3, "discoverTab");
        Intrinsics.checkNotNullParameter(r4, "homeTab");
        this(true, PlayTabType.NONE, r3, r4);
    }

    public a(@NotNull PlayTabType r3, @NotNull PageType r4) {
        Intrinsics.checkNotNullParameter(r3, "playTab");
        Intrinsics.checkNotNullParameter(r4, "homeTab");
        this(true, r3, null, r4);
    }

    public a(boolean r4) {
        this(r4, PlayTabType.NONE, null, PageType.NONE);
    }

    public a(boolean r2, @NotNull PlayTabType r3, @Nullable DiscoverPageType r4, @NotNull PageType r5) {
        Intrinsics.checkNotNullParameter(r3, "playTab");
        Intrinsics.checkNotNullParameter(r5, "homeTab");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public /* synthetic */ a(boolean r1, PlayTabType r2, DiscoverPageType r3, PageType r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = true;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = PlayTabType.NONE;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = null;
    L12:
        if ((r5 & 8) == 0) goto L14;
        r4 = PageType.NONE;
    L14:
        this(r1, r2, r3, r4);
    }

    @Nullable
    public final DiscoverPageType a() {
        return this.c;
    }

    public final boolean b() {
        return this.e;
    }

    public final void c(boolean r1) {
        this.e = r1;
    }

    @NotNull
    public final a d(boolean r1) {
        this.e = r1;
        return this;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L18;
        return false;
    L18:
        if (this.d == r6.d) goto L20;
        return false;
    L20:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public int hashCode() {
        boolean r0 = this.a;
        ?? r1 = r0;
        if (r0 == false) goto L5;
        r1 = 1;
    L5:
        int r2 = ((r1 * 31) + this.b.hashCode()) * 31;
        DiscoverPageType r3 = this.c;
        if (r3 != null) goto L8;
        int r4 = 0;
    L10:
        return ((r2 + r4) * 31) + this.d.hashCode();
    L8:
        r4 = r3.hashCode();
        goto L10
    }

    @NotNull
    public String toString() {
        return "DPJumpOptimization(toHome=" + this.a + ", playTab=" + this.b + ", discoverTab=" + this.c + ", homeTab=" + this.d + ", needWebPreload=" + this.e + ')';
    }
}
