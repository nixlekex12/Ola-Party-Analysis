package com.yy.hiyo.channel.cbase;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.IdRes;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public abstract class c {

    @Nullable
    private AbsChannelWindow a;

    @Nullable
    private i b;

    @NotNull
    private View c;

    @NotNull
    private final Context d;

    @Nullable
    private com.yy.hiyo.channel.cbase.context.pagelifecycle.e f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;

    public c(@Nullable AbsChannelWindow r3, @Nullable i r4) {
        this.a = r3;
        this.b = r4;
        Intrinsics.e(r3);
        Context r5 = r3.getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "it.context");
        this.d = r5;
        View r6 = i(r3);
        this.c = r6;
        r6.postDelayed(new a(this), 700);
    }

    public static /* synthetic */ void e(c r0) {
        v(r0);
    }

    public static /* synthetic */ void f(c r0) {
        k(r0);
    }

    private static final void k(c r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.j = false;
    }

    private static final void v(c r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.c.requestFocus();
    }

    public final void A() {
        com.yy.hiyo.channel.cbase.context.pagelifecycle.e r0 = this.f;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    protected final void B(@Nullable i r1) {
        this.b = r1;
    }

    protected final void C(@Nullable AbsChannelWindow r1) {
        this.a = r1;
    }

    public final void D(boolean r1) {
        this.i = r1;
    }

    public final void E() {
    }

    public final void F(@NotNull com.yy.hiyo.channel.cbase.context.pagelifecycle.e r2) {
        Intrinsics.checkNotNullParameter(r2, "pageLifeDispatcher");
        this.f = r2;
    }

    public final boolean a() {
        return this.j;
    }

    public final void g() {
        com.yy.hiyo.channel.cbase.context.pagelifecycle.e r0 = this.f;
        if (r0 == null) goto L6;
        r0.g6();
        return;
    }

    public final void h() {
        com.yy.hiyo.channel.cbase.context.pagelifecycle.e r0 = this.f;
        if (r0 == null) goto L6;
        r0.I4();
        return;
    }

    @NotNull
    public abstract View i(@NotNull AbsChannelWindow r1);

    public void j() {
        com.yy.hiyo.channel.cbase.context.pagelifecycle.e r0 = this.f;
        if (r0 == null) goto L6;
        r0.i3();
    L6:
        if (this.i == false) goto L29;
        this.j = true;
        this.g = false;
        this.h = false;
        View r1 = this.c;
        if (r1.getParent() != null) goto L10;
    L18:
        u.U(new b(this));
        return;
    L10:
        if ((r1.getParent() instanceof ViewGroup) == false) goto L18;
        ViewParent r2 = r1.getParent();     // Catch: Exception -> L13
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L13
        ((ViewGroup) r2).removeView(r1);     // Catch: Exception -> L13
    L13:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L18;
        throw e;
    L29:
        View r3 = this.c;     // Catch: Exception -> L26
        if ((r3 instanceof ViewGroup) == false) goto L22;
        ViewGroup r4 = (ViewGroup) r3;     // Catch: Exception -> L26
    L23:
        if (r4 == null) goto L34;
        r4.removeAllViewsInLayout();     // Catch: Exception -> L26
        return;
    L34:
        return;
    L22:
        r4 = null;
    L26:
        e = move-exception;
        m.d("AbsPage", "destroy error: " + kotlin.e.b(e), new Object[0]);
    }

    @Nullable
    public YYPlaceHolderView l(@IdRes int r2) {
        View r3 = this.c.findViewById(r2);
        if ((r3 instanceof YYPlaceHolderView) == true) goto L7;
        return null;
    L7:
        return (YYPlaceHolderView) r3;
    }

    @Nullable
    public <V extends View> V m(@IdRes int r2) {
        return (V) this.c.findViewById(r2);
    }

    @NotNull
    public final i n() {
        i r0 = this.b;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        return r0;
    L6:
        return new f();
    }

    @NotNull
    public final View o() {
        return this.c;
    }

    @NotNull
    public final Context p() {
        return this.d;
    }

    @NotNull
    public final AbsChannelWindow r() {
        AbsChannelWindow r0 = this.a;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        return r0;
    L6:
        return new EmptyWindow(this.d);
    }

    public final boolean t() {
        if (this.h == true) goto L5;
    L7:
        return false;
    L5:
        if (this.g == false) goto L7;
        return true;
    }

    public final boolean u() {
        return this.i;
    }

    public void w() {
        this.h = true;
        com.yy.hiyo.channel.cbase.context.pagelifecycle.e r0 = this.f;
        if (r0 == null) goto L6;
        r0.l();
        return;
    }

    public final void x() {
        this.h = false;
        com.yy.hiyo.channel.cbase.context.pagelifecycle.e r0 = this.f;
        if (r0 == null) goto L6;
        r0.onDetach();
        return;
    }

    public final void y() {
        this.g = false;
        com.yy.hiyo.channel.cbase.context.pagelifecycle.e r0 = this.f;
        if (r0 == null) goto L6;
        r0.onHidden();
        return;
    }

    public void z() {
        this.g = true;
        com.yy.hiyo.channel.cbase.context.pagelifecycle.e r0 = this.f;
        if (r0 == null) goto L6;
        r0.onShown();
        return;
    }
}
