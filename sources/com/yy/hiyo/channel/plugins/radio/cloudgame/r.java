package com.yy.hiyo.channel.plugins.radio.cloudgame;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.annotation.MainThread;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class r {

    @NotNull
    public static final r a = null;
    private static long b;

    @Nullable
    private static p c;

    @Nullable
    private static RadioCloudGameOperationPresenter d;

    @Nullable
    private static Runnable e;

    public interface a {
        void a();
    }

    public static final class b implements a {
        b() {
        }

        @Override // com.yy.hiyo.channel.plugins.radio.cloudgame.r.a
        public void a() {
            r r0 = r.a;
            r.b(System.currentTimeMillis());
        }
    }

    static {
        a = new r();
    }

    private r() {
    }

    public static /* synthetic */ void a(r r0) {
        f(r0);
    }

    public static final /* synthetic */ void b(long r0) {
        b = r0;
    }

    private final void c() {
        if (b != 0) goto L5;
    L8:
        g();
        RadioCloudGameOperationPresenter r0 = d;
        if (r0 == null) goto L11;
        r0.jf(false);
    L11:
        p r1 = c;
        if (r1 == null) goto L16;
        ViewParent r2 = r1.getParent();
        if ((r2 instanceof ViewGroup) == false) goto L16;
        ((ViewGroup) r2).removeView(r1);
    L16:
        d = null;
        c = null;
        b = 0;
        return;
    L5:
        if ((System.currentTimeMillis() - b) >= 2000) goto L8;
        e();
    }

    private final void e() {
        g();
        if (e != null) goto L5;
        e = new q(this);
    L5:
        com.yy.base.thread.c.f(1, e, 1000);
    }

    private static final void f(r r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.c();
    }

    private final void g() {
        Runnable r0 = e;
        if (r0 == null) goto L6;
        com.yy.base.thread.c.g(1, r0, null);
        e = null;
        return;
    }

    @MainThread
    public final void d(@NotNull ViewGroup r5, @NotNull RadioCloudGameOperationPresenter r6) {
        Intrinsics.checkNotNullParameter(r5, "mRootView");
        Intrinsics.checkNotNullParameter(r6, "cloudGameOperationPresenter");
        b = System.currentTimeMillis();
        d = r6;
        if (c != null) goto L5;
        Context r1 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mRootView.context");
        c = new p(r1, r6, new b());
    L5:
        p r0 = c;
        if (r0 == null) goto L8;
        ViewParent r2 = r0.getParent();
    L9:
        if (r2 != r5) goto L11;
    L14:
        r6.jf(true);
        e();
        return;
    L11:
        if ((r2 instanceof ViewGroup) == false) goto L13;
        ((ViewGroup) r2).removeView(c);
    L13:
        r5.addView(c, new RelativeLayout.LayoutParams(-1, -2));
        goto L14
    L8:
        r2 = null;
        goto L9
    }
}
