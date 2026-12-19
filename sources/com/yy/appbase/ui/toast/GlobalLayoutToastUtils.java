package com.yy.appbase.ui.toast;

import com.yy.weight.extensions.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class GlobalLayoutToastUtils {

    @NotNull
    public static final GlobalLayoutToastUtils a = null;

    static {
        a = new GlobalLayoutToastUtils();
    }

    private GlobalLayoutToastUtils() {
    }

    private final void a(final f r2) {
        k.w(this, new GlobalLayoutToastUtils$notifyToast$1(r2));
    }

    public final void b(@Nullable CharSequence r2, long r3) {
        f r0 = new f();
        r0.h(r2);
        r0.f(r3);
        r0.i(10);
        a(r0);
    }

    public final void c(@Nullable CharSequence r2, long r3, int r5) {
        f r0 = new f();
        r0.h(r2);
        r0.f(r3);
        r0.i(10);
        r0.j(r5);
        a(r0);
    }

    public final void d(@Nullable CharSequence r2, long r3, int r5, float r6) {
        f r0 = new f();
        r0.h(r2);
        r0.f(r3);
        r0.i(10);
        r0.j(r5);
        r0.g(r6);
        a(r0);
    }
}
