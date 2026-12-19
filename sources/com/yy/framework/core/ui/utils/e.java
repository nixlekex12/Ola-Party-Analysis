package com.yy.framework.core.ui.utils;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.yy.base.taskexecutor.u;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class e {

    @NotNull
    public static final e a = null;

    @NotNull
    private static final CopyOnWriteArrayList<WeakReference<a>> b = null;
    private static boolean c;

    @NotNull
    private static final Runnable d = null;

    public interface a {
        boolean getLastVisibility();

        @Nullable
        View getView();

        void setLastVisibility(boolean r1);

        void u6(boolean r1);
    }

    static {
        a = new e();
        b = new CopyOnWriteArrayList();
        d = new com.yy.framework.core.ui.utils.a();
    }

    private e() {
    }

    public static /* synthetic */ void a(a r0) {
        n(r0);
    }

    public static /* synthetic */ void b(a r0) {
        f(r0);
    }

    public static /* synthetic */ void c() {
        j();
    }

    public static /* synthetic */ void d() {
        l();
    }

    private static final void f(a r3) {
        Intrinsics.checkNotNullParameter(r3, "$listener");
        Iterator<T> r0 = b.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        WeakReference r1 = (WeakReference) r0.next();
        if (r1.get() == null) goto L4;
        if (Intrinsics.c(r1.get(), r3) == false) goto L4;
        boolean r2 = true;
    L11:
        if (r2 == false) goto L13;
        return;
    L13:
        b.add(new WeakReference(r3));
        if (c == true) goto L23;
        a.p();
        return;
    L23:
        return;
    L10:
        r2 = false;
        goto L11
    }

    private final int g(Rect r5, Rect r6) {
        int r0 = l.c(r5.left, r6.left);
        int r1 = l.c(r5.top, r6.top);
        int r2 = l.f(r5.right, r6.right);
        int r7 = l.f(r5.bottom, r6.bottom);
        if (r0 >= r2) goto L6;
        if (r1 >= r7) goto L6;
        return (r2 - r0) * (r7 - r1);
    L6:
        return 0;
    }

    private final int h(View r3, ViewGroup r4) {
        int r0 = 0;
    L4:
        if (r0 >= r4.getChildCount()) goto L9;
        if (Intrinsics.c(r4.getChildAt(r0), r3) == true) goto L9;
        r0 = r0 + 1;
    L9:
        return r0;
    }

    private static final void j() {
    L2:
        Thread.sleep(500);
        a.k();
        goto L2
    }

    private static final void l() {
        Iterator<T> r0 = b.iterator();
    L4:
        if (r0.hasNext() == false) goto L14;
        WeakReference r1 = (WeakReference) r0.next();
        if (r1.get() == null) goto L7;
        Object r2 = r1.get();
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.framework.core.ui.utils.ViewVisibleHelper.OnViewVisibleListener");
        a r3 = (a) r2;
        View r4 = r3.getView();
        if (r4 == null) goto L10;
        boolean r5 = !a.i(r4);
        if (r3.getLastVisibility() == r5) goto L4;
        r3.setLastVisibility(r5);
        r3.u6(r5);
        goto L4
    L10:
        return;
    L7:
        return;
    }

    private static final void n(a r7) {
        Intrinsics.checkNotNullParameter(r7, "$listener");
        Iterator<T> r0 = b.iterator();
        int r2 = 0;
    L4:
        if (r0.hasNext() == false) goto L14;
        Object r3 = r0.next();
        int r5 = r2 + 1;
        if (r2 >= 0) goto L8;
        r.v();
    L8:
        WeakReference r4 = (WeakReference) r3;
        if (r4.get() == null) goto L13;
        if (Intrinsics.c(r4.get(), r7) == false) goto L13;
    L15:
        if (r2 == (-1)) goto L18;
        b.remove(r2);
    L18:
        if (b.size() != 0) goto L25;
        a.o();
        c = false;
        return;
    L25:
        return;
    L13:
        r2 = r5;
        goto L4
    L14:
        r2 = -1;
        goto L15
    }

    private final void o() {
        u.Z(d);
    }

    private final void p() {
        Runnable r0 = d;
        u.Z(r0);
        u.q(r0);
    }

    public final void e(@NotNull final a r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        u.W(new d(r2));
    }

    public final boolean i(@NotNull View r9) {
        Intrinsics.checkNotNullParameter(r9, "targetView");
        if (r9.getVisibility() == 0) goto L5;
        return true;
    L5:
        Rect r0 = new Rect();
        if (r9.getGlobalVisibleRect(r0) == true) goto L9;
        return true;
    L9:
        if ((r0.width() * r0.height()) > ((r9.getMeasuredHeight() * r9.getMeasuredWidth()) / 2)) goto L11;
        return true;
    L11:
        View r1 = r9;
    L13:
        if ((r1.getParent() instanceof ViewGroup) == false) goto L29;
        ViewParent r2 = r1.getParent();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup r3 = (ViewGroup) r2;
        if (r3.getVisibility() != 0) goto L16;
        int r4 = h(r1, r3) + 1;
        int r5 = r3.getChildCount();
    L18:
        if (r4 >= r5) goto L28;
        View r6 = r3.getChildAt(r4);
        if (r6.getVisibility() != 0) goto L27;
        Rect r7 = new Rect();
        r9.getGlobalVisibleRect(r7);
        Rect r8 = new Rect();
        r6.getGlobalVisibleRect(r8);
        if (g(r8, r7) <= 0) goto L27;
        Rect r10 = new Rect();
        r6.getGlobalVisibleRect(r8);
        if (g(r10, r7) <= ((r7.width() * r7.height()) / 2)) goto L27;
        return true;
    L27:
        r4 = r4 + 1;
        goto L18
    L28:
        r1 = r3;
        goto L13
    L16:
        return true;
    L29:
        return false;
    }

    public final void k() {
        u.W(new b());
    }

    public final void m(@NotNull final a r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        u.W(new c(r2));
    }
}
