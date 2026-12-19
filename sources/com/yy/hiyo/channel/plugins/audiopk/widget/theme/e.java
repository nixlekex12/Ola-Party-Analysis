package com.yy.hiyo.channel.plugins.audiopk.widget.theme;

import androidx.lifecycle.n;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class e {
    private boolean a;
    private int b;
    private int c;
    private int d;
    private boolean e;

    @Nullable
    private n f;
    private boolean g;

    public e() {
        this.a = true;
        this.b = TeamTheme.TEAM_THEME_NONE.getValue();
        this.c = 1;
    }

    @NotNull
    public final a a() {
        d r0 = new d();
        r0.q(this.d);
        r0.l(this.a);
        r0.r(this.c);
        r0.n(this.e);
        r0.p(this.b);
        r0.m(this.g);
        n r1 = this.f;
        if (r1 == null) goto L5;
        Intrinsics.e(r1);
    L6:
        r0.j(r1);
        return r0;
    L5:
        r1 = com.yy.hiyo.mvp.base.c.b.a();
        goto L6
    }

    @NotNull
    public final e b(boolean r1) {
        this.a = r1;
        return this;
    }

    @NotNull
    public final e c(boolean r1) {
        this.e = r1;
        return this;
    }

    @NotNull
    public final e d(@NotNull n r2) {
        Intrinsics.checkNotNullParameter(r2, "owner");
        this.f = r2;
        return this;
    }

    @NotNull
    public final e e(int r1) {
        this.b = r1;
        return this;
    }

    @NotNull
    public final e f(int r1) {
        this.d = r1;
        return this;
    }

    @NotNull
    public final e g(int r1) {
        this.c = r1;
        return this;
    }
}
