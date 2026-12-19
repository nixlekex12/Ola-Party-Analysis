package com.yy.hiyo.plugintools.bomb.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.hiyo.plugintools.base.bomb.BombModuleData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class BombResultDialog implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    public static final a g = null;

    @NotNull
    private final BombModuleData a;

    @NotNull
    private final com.yy.hiyo.plugintools.bomb.callback.b b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final Function0<Unit> d;
    private l f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public BombResultDialog(@NotNull BombModuleData r2, @NotNull com.yy.hiyo.plugintools.bomb.callback.b r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.a = r2;
        this.b = r3;
        this.c = kotlin.k.b(new BombResultDialog$binder$2(this));
        this.d = new BombResultDialog$timeoutRunnable$1(this);
    }

    public static /* synthetic */ void a(BombResultDialog r0, DialogInterface r1) {
        j(r0, r1);
    }

    public static /* synthetic */ void b(Function0 r0) {
        i(r0);
    }

    public static /* synthetic */ void c(Function0 r0) {
        k(r0);
    }

    public static /* synthetic */ void d(Function0 r0) {
        l(r0);
    }

    public static /* synthetic */ void e(BombResultDialog r0, View r1) {
        h(r0, r1);
    }

    private final com.yy.base.event.kvo.helper.a f() {
        return (com.yy.base.event.kvo.helper.a) this.c.getValue();
    }

    private static final void h(BombResultDialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        final Function0<Unit> r3 = r1.d;
        u.Z(new d(r3));
        r1.b.dismiss();
    }

    private static final void i(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void j(BombResultDialog r1, DialogInterface r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        final Function0<Unit> r3 = r1.d;
        u.Z(new e(r3));
        r1.m();
    }

    private static final void k(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private static final void l(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private final void m() {
        f().a();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @NotNull
    public final com.yy.hiyo.plugintools.bomb.callback.b g() {
        return this.b;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.t2;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r7) {
        if (r7 == null) goto L26;
        Context r1 = r7.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "dialog.context");
        com.yy.hiyo.plugintools.bomb.callback.b r2 = this.b;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.hiyo.plugintools.a.b;
        Intrinsics.checkNotNullExpressionValue(r3, "bg_bombo_dialog");
        l r0 = new l(r1, r2, r3, false);
        this.f = r0;
        r0.setData(this.a);
        l r4 = this.f;
        WindowManager.LayoutParams r5 = null;
        if (r4 != null) goto L6;
        Intrinsics.x("mView");
        r4 = null;
    L6:
        r7.setContentView(r4);
        Window r6 = r7.getWindow();
        if (r6 == null) goto L9;
        r5 = r6.getAttributes();
    L9:
        if (r5 == null) goto L12;
        r5.width = (int) (((double) a1.f().m()) * 0.834d);
    L12:
        if (r5 == null) goto L15;
        r5.height = -2;
    L15:
        Window r8 = r7.getWindow();
        if (r8 == null) goto L18;
        r8.setGravity(17);
    L18:
        Window r9 = r7.getWindow();
        if (r9 == null) goto L22;
        r9.setAttributes(r5);
    L22:
        View r10 = r7.findViewById(R.id.closeImg);
        if (r10 == null) goto L25;
        r10.setOnClickListener(new com.yy.hiyo.plugintools.bomb.ui.a(this));
    L25:
        r7.setOnDismissListener(new b(this));
    L26:
        final Function0<Unit> r11 = this.d;
        u.X(new c(r11), 5000);
    }
}
