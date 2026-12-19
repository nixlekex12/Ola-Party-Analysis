package com.yy.hiyo.aab;

import android.app.Activity;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class DefaultInstallDialog {

    @NotNull
    public static final a d = null;

    @NotNull
    private final Function1<Boolean, Unit> a;

    @NotNull
    private final Activity b;

    @NotNull
    private final j c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public static /* synthetic */ void a(DefaultInstallDialog r0, DFMInfo r1) {
        j(r0, r1);
    }

    public static /* synthetic */ void b(DefaultInstallDialog r0) {
        p(r0);
    }

    public static /* synthetic */ void c(DefaultInstallDialog r0) {
        m(r0);
    }

    public static /* synthetic */ void d(DefaultInstallDialog r0, DFMInfo r1) {
        l(r0, r1);
    }

    public static /* synthetic */ void e(DefaultInstallDialog r0) {
        k(r0);
    }

    public static final /* synthetic */ Activity f(DefaultInstallDialog r0) {
        return r0.b;
    }

    public static final /* synthetic */ void g(DefaultInstallDialog r0) {
        r0.n();
    }

    private final void h() {
        throw null;
    }

    private final com.yy.framework.core.ui.dialog.frame.h i() {
        return (com.yy.framework.core.ui.dialog.frame.h) this.c.getValue();
    }

    private static final void j(DefaultInstallDialog r1, DFMInfo r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$info");
        r1.getClass();
        throw null;
    }

    private static final void k(DefaultInstallDialog r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.h();
        r1.a.invoke(Boolean.TRUE);
    }

    private static final void l(DefaultInstallDialog r1, DFMInfo r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$info");
        r1.getClass();
        throw null;
    }

    private static final void m(DefaultInstallDialog r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.getClass();
        throw null;
    }

    private final void n() {
        throw null;
    }

    private final void o() {
        u.W(new g(this));
    }

    private static final void p(DefaultInstallDialog r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.i().m() == false) goto L5;
        return;
    L5:
        r1.i().x(null);
        throw null;
    }

    @KvoMethodAnnotation(name = "kvo_dfm_curSize", sourceClass = DFMInfo.class, thread = 1)
    public final void onDFMProgressChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        com.yy.base.event.kvo.e r3 = r2.t();
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.aab.DFMInfo");
        final DFMInfo r4 = (DFMInfo) r3;
        o();
        u.W(new c(this, r4));
    }

    @KvoMethodAnnotation(name = "kvo_dfm_state", priority = 0, sourceClass = DFMInfo.class, thread = 1)
    public final void onDFMStatusChanged(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        m.l("DFM", "kvo_dfm_state  dialog onDFMStatusChanged", new Object[0]);
        com.yy.base.event.kvo.e r5 = r4.t();
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.aab.DFMInfo");
        final DFMInfo r6 = (DFMInfo) r5;
        if (r6.isComplete() == false) goto L6;
        u.W(new d(this));
    L6:
        if (r6.getState() != DFMInfo.State.Fail) goto L9;
        u.W(new e(this, r6));
    L9:
        if (r6.getState() != DFMInfo.State.Pending) goto L12;
        o();
    L12:
        if (r6.getState() != DFMInfo.State.Cancel) goto L15;
        u.W(new f(this));
        return;
    }
}
