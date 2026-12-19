package com.yy.hiyo.videoeffect.orangefilter.data;

import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b {
    private int a;

    @Nullable
    private String b;

    @Nullable
    private String c;
    private int d;
    private boolean e;
    private long f;
    private boolean g;

    public b() {
    }

    public final int a() {
        return this.d;
    }

    public final long b() {
        return this.f;
    }

    public final int c() {
        return this.a;
    }

    @Nullable
    public final String d() {
        return this.b;
    }

    public final boolean e() {
        return this.e;
    }

    @Nullable
    public final String f() {
        return this.c;
    }

    public final boolean g() {
        return this.g;
    }

    public final void h(@NotNull RecycleImageView r3) {
        Intrinsics.checkNotNullParameter(r3, "imageView");
        g.K(r3, this.c, R.drawable.icon_default_photo);
    }

    public final void i(int r1) {
        this.d = r1;
    }

    public final void j(long r1) {
        this.f = r1;
    }

    public final void k(int r1) {
        this.a = r1;
    }

    public final void l(@Nullable String r1) {
        this.b = r1;
    }

    public final void m(boolean r1) {
        this.g = r1;
    }

    public final void n(boolean r1) {
        this.e = r1;
    }

    public final void o(@Nullable String r1) {
        this.c = r1;
    }
}
