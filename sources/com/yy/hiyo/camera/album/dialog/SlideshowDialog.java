package com.yy.hiyo.camera.album.dialog;

import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYScrollView;
import com.yy.hiyo.camera.album.activities.BaseSimpleActivity;
import com.yy.hiyo.camera.album.extensions.ActivityKt;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.views.MyTextView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class SlideshowDialog {

    @NotNull
    private final BaseSimpleActivity a;

    @NotNull
    private final Function0<Unit> b;

    @NotNull
    private final com.yy.hiyo.camera.databinding.n c;

    @NotNull
    private final View d;

    public SlideshowDialog(@NotNull BaseSimpleActivity r9, @NotNull Function0<Unit> r10) {
        Intrinsics.checkNotNullParameter(r9, "activity");
        Intrinsics.checkNotNullParameter(r10, "callback");
        this.a = r9;
        this.b = r10;
        LayoutInflater r11 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.camera.databinding.n r12 = com.yy.hiyo.camera.databinding.n.c(r11);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r12, "bindingInflate(activity,…lideshowBinding::inflate)");
        this.c = r12;
        YYScrollView r1 = r12.b();
        r12.j.setOnClickListener(new y(this));
        r12.j.setOnFocusChangeListener(new z(this));
        r12.b.setOnClickListener(new a0(this));
        r12.h.setOnClickListener(new b0(this));
        r12.f.setOnClickListener(new c0(this));
        r12.p.setOnClickListener(new d0(this));
        r12.n.setOnClickListener(new e0(this));
        r12.l.setOnClickListener(new f0(this));
        Intrinsics.checkNotNullExpressionValue(r1, "binding.root.apply {\n   …)\n            }\n        }");
        this.d = r1;
        y();
        androidx.appcompat.app.b r2 = new androidx.appcompat.app.b.a(this.a).setPositiveButton(R.string.ok, null).setNegativeButton(R.string.cancel, null).create();
        BaseSimpleActivity r0 = this.a;
        Intrinsics.checkNotNullExpressionValue(r2, "this");
        ActivityKt.V(r0, r1, r2, 0, null, new SlideshowDialog$2$1(this, r2), 12, null);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r13 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r12 = com.yy.hiyo.camera.databinding.n.c(r13);
        goto L7
    }

    public static /* synthetic */ void a(SlideshowDialog r0, View r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void b(SlideshowDialog r0, View r1, boolean r2) {
        r(r0, r1, r2);
    }

    public static /* synthetic */ void c(SlideshowDialog r0, View r1) {
        u(r0, r1);
    }

    public static /* synthetic */ void d(SlideshowDialog r0, View r1) {
        x(r0, r1);
    }

    public static /* synthetic */ void e(SlideshowDialog r0, View r1) {
        s(r0, r1);
    }

    public static /* synthetic */ void f(SlideshowDialog r0, View r1) {
        q(r0, r1);
    }

    public static /* synthetic */ void g(SlideshowDialog r0, View r1) {
        w(r0, r1);
    }

    public static /* synthetic */ void h(SlideshowDialog r0, View r1) {
        t(r0, r1);
    }

    public static final /* synthetic */ String i(SlideshowDialog r0) {
        return r0.m();
    }

    public static final /* synthetic */ com.yy.hiyo.camera.databinding.n j(SlideshowDialog r0) {
        return r0.c;
    }

    public static final /* synthetic */ void k(SlideshowDialog r0) {
        r0.z();
    }

    private final String m() {
        int r0 = ContextKt.m(this.a).t0();
        if (r0 != 1) goto L5;
        String r1 = this.a.getString(R.string.slide);
        String r2 = "activity.getString(R.string.slide)";
    L9:
        Intrinsics.checkNotNullExpressionValue(r1, r2);
        return r1;
    L5:
        if (r0 == 2) goto L7;
        r1 = this.a.getString(R.string.no_animation);
        r2 = "activity.getString(R.string.no_animation)";
        goto L9
    L7:
        r1 = this.a.getString(R.string.fade);
        r2 = "activity.getString(R.string.fade)";
        goto L9
    }

    private final int n(String r3) {
        if (Intrinsics.c(r3, this.a.getString(R.string.slide)) == false) goto L6;
        return 1;
    L6:
        if (Intrinsics.c(r3, this.a.getString(R.string.fade)) == false) goto L8;
        return 2;
    L8:
        return 0;
    }

    private static final void q(SlideshowDialog r7, View r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Editable r0 = r7.c.j.getText();
        Intrinsics.checkNotNullExpressionValue(r0, "text");
        if (r0.length() <= 0) goto L5;
        boolean r9 = true;
    L6:
        if (r9 == false) goto L9;
        r0.replace(0, 1, r0.subSequence(0, 1), 0, 1);
        r7.c.j.selectAll();
        return;
    L9:
        return;
    L5:
        r9 = false;
        goto L6
    }

    private static final void r(SlideshowDialog r1, View r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r3 == true) goto L6;
        BaseSimpleActivity r4 = r1.a;
        Intrinsics.checkNotNullExpressionValue(r2, "v");
        ActivityKt.E(r4, r2);
        return;
    }

    private static final void s(final SlideshowDialog r13, View r14) {
        Intrinsics.checkNotNullParameter(r13, "this$0");
        String r2 = r13.a.getString(R.string.no_animation);
        Intrinsics.checkNotNullExpressionValue(r2, "activity.getString(R.string.no_animation)");
        String r9 = r13.a.getString(R.string.slide);
        Intrinsics.checkNotNullExpressionValue(r9, "activity.getString(R.string.slide)");
        String r4 = r13.a.getString(R.string.fade);
        Intrinsics.checkNotNullExpressionValue(r4, "activity.getString(R.string.fade)");
        ArrayList r5 = kotlin.collections.r.g(new com.yy.hiyo.camera.album.models.c[]{new com.yy.hiyo.camera.album.models.c(0, r2, null, 4, null), new com.yy.hiyo.camera.album.models.c(1, r9, null, 4, null), new com.yy.hiyo.camera.album.models.c(2, r4, null, 4, null)});
        BaseSimpleActivity r3 = r13.a;
        new RadioGroupDialog(r3, r5, ContextKt.m(r3).t0(), 0, false, null, new SlideshowDialog$1$3$1(r13), 56, null);
    }

    private static final void t(SlideshowDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.j.clearFocus();
        r0.c.g.toggle();
    }

    private static final void u(SlideshowDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.j.clearFocus();
        r0.c.d.toggle();
    }

    private static final void v(SlideshowDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.j.clearFocus();
        r0.c.o.toggle();
    }

    private static final void w(SlideshowDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.j.clearFocus();
        r0.c.m.toggle();
    }

    private static final void x(SlideshowDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.j.clearFocus();
        r0.c.k.toggle();
    }

    private final void y() {
        com.yy.hiyo.camera.album.helpers.d r0 = ContextKt.m(this.a);
        this.c.j.setText(String.valueOf(r0.w0()));
        this.c.c.setText(m());
        this.c.g.setChecked(r0.v0());
        this.c.d.setChecked(r0.u0());
        this.c.o.setChecked(r0.y0());
        this.c.m.setChecked(r0.x0());
        this.c.k.setChecked(r0.h0());
    }

    private final void z() {
        String r0 = this.c.j.getText().toString();
        boolean r1 = true;
        if (kotlin.text.h.g1(r0, new char[]{'0'}).length() == 0) goto L6;
        r1 = false;
    L6:
        if (r1 == false) goto L8;
        r0 = "5";
    L8:
        com.yy.hiyo.camera.album.helpers.d r2 = ContextKt.m(this.a);
        MyTextView r3 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.animationValue");
        r2.J0(n(com.yy.hiyo.camera.album.extensions.d0.a(r3)));
        r2.M0(Integer.parseInt(r0));
        r2.L0(this.c.g.isChecked());
        r2.K0(this.c.d.isChecked());
        r2.O0(this.c.o.isChecked());
        r2.N0(this.c.m.isChecked());
        r2.I0(this.c.k.isChecked());
    }

    @NotNull
    public final BaseSimpleActivity l() {
        return this.a;
    }

    @NotNull
    public final Function0<Unit> o() {
        return this.b;
    }

    @NotNull
    public final View p() {
        return this.d;
    }
}
