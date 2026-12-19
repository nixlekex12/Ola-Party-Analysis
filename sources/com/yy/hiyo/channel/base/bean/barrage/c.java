package com.yy.hiyo.channel.base.bean.barrage;

import com.yy.hiyo.channel.base.bean.e2;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends a {
    private int d;
    private int f;

    @NotNull
    private String g;

    @Nullable
    private CharSequence h;

    @NotNull
    private String i;

    @NotNull
    private String j;

    @NotNull
    private List<e2> k;

    @NotNull
    private String l;

    public c() {
        super(0);
        this.g = "";
        this.i = "";
        this.j = "";
        this.k = r.m();
        this.l = "";
    }

    @NotNull
    public final String f() {
        return this.i;
    }

    @NotNull
    public final String g() {
        return this.l;
    }

    @NotNull
    public final String h() {
        return this.j;
    }

    @Nullable
    public final CharSequence i() {
        return this.h;
    }

    @NotNull
    public final List<e2> o() {
        return this.k;
    }

    public final void p(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void q(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public final void r(int r1) {
        this.f = r1;
    }

    public final void s(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.l = r2;
    }

    public final void t(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    public final void u(@Nullable CharSequence r1) {
        this.h = r1;
    }

    public final void v(@NotNull List<e2> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.k = r2;
    }

    public final void w(int r1) {
        this.d = r1;
    }
}
