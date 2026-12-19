package com.yy.hiyo.wallet.prop.gift.ui.mood;

import com.yy.base.env.l;
import com.yy.base.utils.w0;
import java.util.ArrayList;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class k {

    @NotNull
    public static final a g = null;
    private static final int h = 0;
    private static final boolean i = false;

    @NotNull
    private static final ArrayList<Integer> j = null;
    private static final boolean k = false;

    @NotNull
    private static final ArrayList<Integer> l = null;

    @NotNull
    private final f a;
    private long b;
    private boolean c;
    private boolean d;

    @NotNull
    private String e;

    @NotNull
    private String f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
        int r0 = w0.i();
        h = r0;
        if (r0 > 540) goto L5;
        boolean r1 = true;
    L6:
        i = r1;
        j = r.g(new Integer[]{3, 8, 10});
        k = l.I();
        l = r.g(new Integer[]{9, 10});
        return;
    L5:
        r1 = false;
        goto L6
    }

    public k(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "config");
        this.a = r2;
        this.c = true;
        this.e = "";
        this.f = "";
    }

    @NotNull
    public final String a() {
        return this.f;
    }

    @NotNull
    public final f b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.e;
    }

    public final boolean d() {
        return this.d;
    }

    public final boolean e() {
        if (this.c == true) goto L6;
        return false;
    L6:
        if (i == false) goto L11;
        if (j.contains(Integer.valueOf(this.a.a())) == false) goto L11;
        return false;
    L11:
        if (k == false) goto L16;
        if (l.contains(Integer.valueOf(this.a.a())) == false) goto L16;
        return false;
    L16:
        return this.c;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void g(boolean r1) {
        this.c = r1;
    }

    public final void h(long r1) {
        this.b = r1;
    }

    public final void i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.e = r2;
    }

    public final void j(boolean r1) {
        this.d = r1;
    }

    @NotNull
    public String toString() {
        return "MoodEffectViewInfo(config=" + this.a + ", showTime=" + this.b + ", idle=" + this.c + ", isValid=" + e() + ", svgaUrl='" + this.e + "')";
    }
}
