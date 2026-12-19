package com.yy.hiyo.bbs.bussiness.musiclist.ui;

import android.animation.ObjectAnimator;
import android.view.View;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @Nullable
    private View a;

    @Nullable
    private RecycleImageView b;

    @Nullable
    private YYTextView c;
    private int d;
    private int e;
    private long f;

    @NotNull
    private b g;

    @Nullable
    private ObjectAnimator h;

    public a() {
        this.g = new b();
    }

    @Nullable
    public final ObjectAnimator a() {
        return this.h;
    }

    @NotNull
    public final b b() {
        return this.g;
    }

    @Nullable
    public final RecycleImageView c() {
        return this.b;
    }

    @Nullable
    public final YYTextView d() {
        return this.c;
    }

    @Nullable
    public final View e() {
        return this.a;
    }

    public final int f() {
        return this.d;
    }

    public final void g(@Nullable ObjectAnimator r1) {
        this.h = r1;
    }

    public final void h(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void i(long r1) {
        this.f = r1;
    }

    public final void j(int r1) {
        this.e = r1;
    }

    public final void k(@Nullable RecycleImageView r1) {
        this.b = r1;
    }

    public final void l(@Nullable YYTextView r1) {
        this.c = r1;
    }

    public final void m(@Nullable View r1) {
        this.a = r1;
    }

    public final void n(int r1) {
        this.d = r1;
    }
}
