package com.yy.hiyo.channel.component.common.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.Window;
import android.view.WindowManager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a0;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.JoinApplyRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class JoinPanel implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    public static final a g = null;

    @Nullable
    private Function0<Unit> a;

    @Nullable
    private Function1<? super Integer, Unit> b;

    @Nullable
    private Function1<? super String, Unit> c;
    private JoinPanelView d;

    @NotNull
    private final com.yy.framework.core.ui.dialog.frame.h f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements d1.k {
        final /* synthetic */ JoinPanel a;

        b(JoinPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            this.a.k();
            Function1<Integer, Unit> r5 = this.a.h();
            if (r5 == null) goto L6;
            r5.invoke(0);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void b(@Nullable String r1, int r2) {
            this.a.k();
            Function1<Integer, Unit> r3 = this.a.h();
            if (r3 == null) goto L6;
            r3.invoke(0);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void c(@Nullable String r2) {
            this.a.k();
            Function1<Integer, Unit> r3 = this.a.h();
            if (r3 == null) goto L6;
            r3.invoke(1);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void k(@Nullable String r1, @Nullable String r2, @Nullable ChannelUser r3) {
            this.a.k();
            Function0<Unit> r4 = this.a.j();
            if (r4 == null) goto L6;
            r4.invoke();
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void l(@Nullable String r2) {
            this.a.k();
            Function1<Integer, Unit> r3 = this.a.h();
            if (r3 == null) goto L6;
            r3.invoke(0);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void m(@Nullable String r2) {
            this.a.k();
            Function1<Integer, Unit> r3 = this.a.h();
            if (r3 == null) goto L6;
            r3.invoke(0);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void n(@Nullable String r1, @Nullable String r2) {
            this.a.k();
            Function1<Integer, Unit> r3 = this.a.h();
            if (r3 == null) goto L6;
            r3.invoke(0);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void o(@Nullable String r2) {
            this.a.k();
            Function1<Integer, Unit> r3 = this.a.h();
            if (r3 == null) goto L6;
            r3.invoke(0);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public /* synthetic */ void p(String r1, JoinApplyRes r2) {
            e1.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void q(@Nullable String r2) {
            this.a.k();
            Function1<Integer, Unit> r3 = this.a.h();
            if (r3 == null) goto L6;
            r3.invoke(0);
            return;
        }
    }

    static {
        g = new a(null);
    }

    public JoinPanel(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.f = new com.yy.framework.core.ui.dialog.frame.h(r2);
    }

    public static /* synthetic */ void a(Dialog r0, JoinPanel r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void b(Dialog r0, JoinPanel r1, DialogInterface r2) {
        g(r0, r1, r2);
    }

    public static /* synthetic */ void c(Dialog r0, JoinPanel r1, DialogInterface r2) {
        e(r0, r1, r2);
    }

    public static final /* synthetic */ void d(JoinPanel r0, String r1, String r2) {
        r0.m(r1, r2);
    }

    private static final void e(final Dialog r0, final JoinPanel r1, DialogInterface r2) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        u.X(new e(r0, r1), 150);
    }

    private static final void f(Dialog r1, JoinPanel r2) {
        Intrinsics.checkNotNullParameter(r1, "$dialog");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Context r3 = r1.getContext();
        JoinPanelView r4 = r2.d;
        if (r4 != null) goto L5;
        Intrinsics.x("view");
        r4 = null;
    L5:
        a0.d(r3, r4);
    }

    private static final void g(Dialog r0, JoinPanel r1, DialogInterface r2) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Context r3 = r0.getContext();
        JoinPanelView r4 = r1.d;
        if (r4 != null) goto L5;
        Intrinsics.x("view");
        r4 = null;
    L5:
        a0.b(r3, r4);
    }

    private final void l(Dialog r3) {
        Window r0 = r3.getWindow();
        if (r0 == null) goto L5;
        WindowManager.LayoutParams r1 = r0.getAttributes();
    L6:
        if (r1 == null) goto L8;
        r1.gravity = 80;
        r1.width = -1;
        Window r2 = r3.getWindow();
        Intrinsics.e(r2);
        r2.setAttributes(r1);
    L8:
        Window r4 = r3.getWindow();
        if (r4 == null) goto L11;
        r4.clearFlags(131072);
    L11:
        Window r5 = r3.getWindow();
        if (r5 == null) goto L15;
        r5.setSoftInputMode(4);
        return;
    L15:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void m(String r4, String r5) {
        com.yy.hiyo.channel.base.service.j r6 = ((l) ServiceManagerProxy.getService(l.class)).tm(r4);
        if (r6 == null) goto L8;
        d1 r7 = r6.t3();
        if (r7 == null) goto L9;
        r7.i2("0", "", r5, new b(this));
        return;
    L9:
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void beforeShow(@NotNull final Dialog r2) {
        Intrinsics.checkNotNullParameter(r2, "dialog");
        com.yy.framework.core.ui.dialog.frame.e.a(this, r2);
        r2.setOnShowListener(new c(r2, this));
        r2.setOnDismissListener(new d(r2, this));
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ int getId() {
        return com.yy.framework.core.ui.dialog.frame.e.b(this);
    }

    @Nullable
    public final Function1<Integer, Unit> h() {
        return this.b;
    }

    @Nullable
    public final Function1<String, Unit> i() {
        return this.c;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull Dialog r5) {
        Intrinsics.checkNotNullParameter(r5, "dialog");
        l(r5);
        Context r1 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "dialog.context");
        JoinPanelView r0 = new JoinPanelView(r1, null, 2, null);
        this.d = r0;
        r5.setContentView(r0);
    }

    @Nullable
    public final Function0<Unit> j() {
        return this.a;
    }

    public final void k() {
        this.f.a();
    }

    public final void n(@Nullable Function1<? super Integer, Unit> r1) {
        this.b = r1;
    }

    public final void o(@Nullable Function0<Unit> r1) {
        this.a = r1;
    }

    public final void p(@NotNull final String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        this.f.x(this);
        JoinPanelView r0 = this.d;
        if (r0 != null) goto L5;
        Intrinsics.x("view");
        r0 = null;
    L5:
        r0.setOnJoinRequest(new JoinPanel$showPanel$1(this, r3));
        com.yy.hiyo.channel.plugins.family.base.g.a.F(r3);
    }
}
