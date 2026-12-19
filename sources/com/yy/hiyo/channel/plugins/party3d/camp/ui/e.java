package com.yy.hiyo.channel.plugins.party3d.camp.ui;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class e implements com.yy.framework.core.ui.dialog.frame.f {
    private final int a;
    private final int b;
    private final int c;

    @NotNull
    private final Function1<Boolean, Unit> d;
    private com.yy.hiyo.channel.plugins.party3d.databinding.a f;
    private Dialog g;

    /* JADX WARN: Multi-variable type inference failed */
    public e(int r2, int r3, int r4, @NotNull Function1<? super Boolean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public static /* synthetic */ void a(e r0, View r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void b(e r0, View r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void c(e r0, View r1) {
        i(r0, r1);
    }

    public static /* synthetic */ void d(e r0, View r1) {
        g(r0, r1);
    }

    private final void e() {
        com.yy.hiyo.channel.plugins.party3d.databinding.a r0 = this.f;
        com.yy.hiyo.channel.plugins.party3d.databinding.a r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        r0.i.setText(String.valueOf(this.a));
        com.yy.hiyo.channel.plugins.party3d.databinding.a r2 = this.f;
        if (r2 != null) goto L8;
        Intrinsics.x("binding");
        r2 = null;
    L8:
        r2.h.setText(String.valueOf(this.c));
        com.yy.hiyo.channel.plugins.party3d.databinding.a r3 = this.f;
        if (r3 != null) goto L11;
        Intrinsics.x("binding");
        r3 = null;
    L11:
        r3.l.setText(String.valueOf(this.b));
        com.yy.hiyo.channel.plugins.party3d.databinding.a r4 = this.f;
        if (r4 != null) goto L14;
        Intrinsics.x("binding");
        r4 = null;
    L14:
        r4.k.setText(String.valueOf(this.c));
        com.yy.hiyo.channel.plugins.party3d.databinding.a r5 = this.f;
        if (r5 != null) goto L17;
        Intrinsics.x("binding");
        r5 = null;
    L17:
        r5.b.setOnClickListener(new a(this));
        com.yy.hiyo.channel.plugins.party3d.databinding.a r6 = this.f;
        if (r6 != null) goto L20;
        Intrinsics.x("binding");
        r6 = null;
    L20:
        r6.c.setOnClickListener(new b(this));
        com.yy.hiyo.channel.plugins.party3d.databinding.a r7 = this.f;
        if (r7 != null) goto L23;
        Intrinsics.x("binding");
        r7 = null;
    L23:
        r7.d.setOnClickListener(new c(this));
        com.yy.hiyo.channel.plugins.party3d.databinding.a r8 = this.f;
        if (r8 != null) goto L26;
        Intrinsics.x("binding");
        r8 = null;
    L26:
        r8.j.setOnClickListener(new d(this));
        m();
        if (this.a < this.c) goto L39;
        com.yy.hiyo.channel.plugins.party3d.databinding.a r9 = this.f;
        if (r9 != null) goto L31;
        Intrinsics.x("binding");
        r9 = null;
    L31:
        r9.b.setAlpha(0.5f);
        com.yy.hiyo.channel.plugins.party3d.databinding.a r10 = this.f;
        if (r10 != null) goto L34;
        Intrinsics.x("binding");
        r10 = null;
    L34:
        r10.f.setAlpha(0.5f);
        com.yy.hiyo.channel.plugins.party3d.databinding.a r11 = this.f;
        if (r11 != null) goto L37;
        Intrinsics.x("binding");
        r11 = null;
    L37:
        r11.b.setEnabled(false);
    L39:
        if (this.b < this.c) goto L52;
        com.yy.hiyo.channel.plugins.party3d.databinding.a r12 = this.f;
        if (r12 != null) goto L43;
        Intrinsics.x("binding");
        r12 = null;
    L43:
        r12.c.setAlpha(0.5f);
        com.yy.hiyo.channel.plugins.party3d.databinding.a r13 = this.f;
        if (r13 != null) goto L46;
        Intrinsics.x("binding");
        r13 = null;
    L46:
        r13.g.setAlpha(0.5f);
        com.yy.hiyo.channel.plugins.party3d.databinding.a r14 = this.f;
        if (r14 != null) goto L49;
        Intrinsics.x("binding");
    L50:
        r1.c.setEnabled(false);
        return;
    L49:
        r1 = r14;
        goto L50
    }

    private static final void f(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.j();
    }

    private static final void g(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.k();
    }

    private static final void h(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Dialog r2 = r0.g;
        if (r2 != null) goto L5;
        Intrinsics.x("dialog");
        r2 = null;
    L5:
        r2.dismiss();
    }

    private static final void i(e r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.l();
    }

    private final void j() {
        com.yy.hiyo.channel.plugins.party3d.databinding.a r0 = this.f;
        com.yy.hiyo.channel.plugins.party3d.databinding.a r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        YYConstraintLayout r2 = r0.b;
        com.yy.hiyo.channel.plugins.party3d.databinding.a r3 = this.f;
        if (r3 != null) goto L8;
        Intrinsics.x("binding");
        r3 = null;
    L8:
        r2.setSelected(!r3.b.isSelected());
        com.yy.hiyo.channel.plugins.party3d.databinding.a r4 = this.f;
        if (r4 != null) goto L12;
        Intrinsics.x("binding");
        r4 = null;
    L12:
        if (r4.b.isSelected() == false) goto L18;
        com.yy.hiyo.channel.plugins.party3d.databinding.a r5 = this.f;
        if (r5 != null) goto L16;
        Intrinsics.x("binding");
    L17:
        r1.c.setSelected(false);
        goto L18
    L16:
        r1 = r5;
    L18:
        m();
    }

    private final void k() {
        com.yy.hiyo.channel.plugins.party3d.databinding.a r0 = this.f;
        com.yy.hiyo.channel.plugins.party3d.databinding.a r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        YYConstraintLayout r2 = r0.c;
        com.yy.hiyo.channel.plugins.party3d.databinding.a r3 = this.f;
        if (r3 != null) goto L8;
        Intrinsics.x("binding");
        r3 = null;
    L8:
        r2.setSelected(!r3.c.isSelected());
        com.yy.hiyo.channel.plugins.party3d.databinding.a r4 = this.f;
        if (r4 != null) goto L12;
        Intrinsics.x("binding");
        r4 = null;
    L12:
        if (r4.c.isSelected() == false) goto L18;
        com.yy.hiyo.channel.plugins.party3d.databinding.a r5 = this.f;
        if (r5 != null) goto L16;
        Intrinsics.x("binding");
    L17:
        r1.b.setSelected(false);
        goto L18
    L16:
        r1 = r5;
    L18:
        m();
    }

    private final void l() {
        Function1<Boolean, Unit> r0 = this.d;
        com.yy.hiyo.channel.plugins.party3d.databinding.a r1 = this.f;
        Dialog r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("binding");
        r1 = null;
    L5:
        r0.invoke(Boolean.valueOf(r1.b.isSelected()));
        Dialog r3 = this.g;
        if (r3 != null) goto L8;
        Intrinsics.x("dialog");
    L9:
        r2.dismiss();
        return;
    L8:
        r2 = r3;
        goto L9
    }

    private final void m() {
        com.yy.hiyo.channel.plugins.party3d.databinding.a r0 = this.f;
        com.yy.hiyo.channel.plugins.party3d.databinding.a r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        YYTextView r2 = r0.j;
        com.yy.hiyo.channel.plugins.party3d.databinding.a r3 = this.f;
        if (r3 != null) goto L9;
        Intrinsics.x("binding");
        r3 = null;
    L9:
        if (r3.b.isSelected() == true) goto L18;
        com.yy.hiyo.channel.plugins.party3d.databinding.a r4 = this.f;
        if (r4 != null) goto L13;
        Intrinsics.x("binding");
    L15:
        if (r1.c.isSelected() == true) goto L18;
        boolean r5 = false;
    L19:
        r2.setEnabled(r5);
        return;
    L13:
        r1 = r4;
    L18:
        r5 = true;
        goto L19
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.Q1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull Dialog r8) {
        Intrinsics.checkNotNullParameter(r8, "dialog");
        this.g = r8;
        Context r1 = r8.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "dialog.context");
        Window r2 = r8.getWindow();
        com.yy.hiyo.channel.plugins.party3d.databinding.a r3 = null;
        if (r2 == null) goto L5;
        View r4 = r2.getDecorView();
    L7:
        if ((r4 instanceof ViewGroup) == false) goto L9;
        ViewGroup r5 = (ViewGroup) r4;
    L21:
        LayoutInflater r6 = LayoutInflater.from(r1);     // Catch: Exception -> L13
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L13
        com.yy.hiyo.channel.plugins.party3d.databinding.a r0 = com.yy.hiyo.channel.plugins.party3d.databinding.a.c(r6, r5, false);     // Catch: Exception -> L13
    L15:
        this.f = r0;
        if (r0 != null) goto L18;
        Intrinsics.x("binding");
    L19:
        r8.setContentView(r3.b());
        e();
        return;
    L18:
        r3 = r0;
    L13:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r7 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r0 = com.yy.hiyo.channel.plugins.party3d.databinding.a.c(r7, r5, false);
        goto L15
    L9:
        r5 = null;
        goto L21
    L5:
        r4 = null;
        goto L7
    }
}
