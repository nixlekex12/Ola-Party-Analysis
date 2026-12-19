package com.yy.appbase.ui.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class e0 implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final com.yy.appbase.databinding.e a;

    @NotNull
    private final View b;

    @Nullable
    private YYTextView c;

    @Nullable
    private YYTextView d;

    @Nullable
    private YYTextView f;

    @Nullable
    private YYTextView g;

    @Nullable
    private Dialog h;

    @Nullable
    private x i;

    @NotNull
    private String j;

    @NotNull
    private String k;

    @NotNull
    private String l;

    @NotNull
    private CharSequence m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;

    @Nullable
    private p r;
    private boolean s;

    public e0() {
        com.yy.appbase.databinding.e r0 = com.yy.appbase.databinding.e.c(LayoutInflater.from(com.yy.base.g.b));
        Intrinsics.checkNotNullExpressionValue(r0, "inflate(LayoutInflater.f…ext.sApplicationContext))");
        this.a = r0;
        YYConstraintLayout r1 = r0.b();
        Intrinsics.checkNotNullExpressionValue(r1, "binding.root");
        this.b = r1;
        this.j = "";
        this.k = "";
        this.l = "";
        this.m = "";
        this.n = true;
        this.o = true;
        this.q = true;
        j();
    }

    public static /* synthetic */ void a(e0 r0, View r1) {
        m(r0, r1);
    }

    public static /* synthetic */ void b(e0 r0, View r1) {
        k(r0, r1);
    }

    public static /* synthetic */ void c(e0 r0, View r1) {
        i(r0, r1);
    }

    public static /* synthetic */ void d(e0 r0, View r1) {
        h(r0, r1);
    }

    private final void g() {
        YYTextView r0 = this.c;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new b0(this));
    L5:
        YYTextView r1 = this.d;
        if (r1 == null) goto L9;
        r1.setOnClickListener(new c0(this));
        return;
    }

    private static final void h(e0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Dialog r2 = r0.h;
        if (r2 == null) goto L5;
        r2.dismiss();
    L5:
        x r3 = r0.i;
        if (r3 == null) goto L9;
        r3.cancel();
        return;
    }

    private static final void i(e0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r0.p == true) goto L7;
        Dialog r2 = r0.h;
        if (r2 == null) goto L7;
        r2.dismiss();
    L7:
        x r3 = r0.i;
        if (r3 == null) goto L11;
        r3.a();
        return;
    }

    private final void j() {
        View r0 = this.b;
        YYTextView r1 = null;
        if (r0 == null) goto L5;
        YYTextView r2 = (YYTextView) r0.findViewById(R.id.okBtn);
    L6:
        this.c = r2;
        if (TextUtils.isEmpty(this.k) == true) goto L12;
        YYTextView r3 = this.c;
        if (r3 == null) goto L12;
        r3.setText(this.k);
    L12:
        View r4 = this.b;
        if (r4 == null) goto L15;
        YYTextView r5 = (YYTextView) r4.findViewById(R.id.cancelBtn);
    L16:
        this.d = r5;
        if (TextUtils.isEmpty(this.l) == true) goto L22;
        YYTextView r6 = this.d;
        if (r6 == null) goto L22;
        r6.setText(this.l);
    L22:
        int r7 = 8;
        if (this.n == true) goto L28;
        YYTextView r8 = this.d;
        if (r8 == null) goto L28;
        r8.setVisibility(8);
    L28:
        View r9 = this.b;
        if (r9 == null) goto L31;
        YYTextView r10 = (YYTextView) r9.findViewById(R.id.tv_title);
    L32:
        this.g = r10;
        if (TextUtils.isEmpty(this.j) == true) goto L42;
        YYTextView r11 = this.g;
        if (r11 == null) goto L38;
        r11.setText(this.j);
    L38:
        YYTextView r12 = this.g;
        if (r12 == null) goto L42;
        r12.setVisibility(0);
    L42:
        View r13 = this.b;
        if (r13 == null) goto L45;
        r1 = (YYTextView) r13.findViewById(R.id.tv_content);
    L45:
        this.f = r1;
        if (TextUtils.isEmpty(this.m) == true) goto L51;
        YYTextView r14 = this.f;
        if (r14 == null) goto L51;
        r14.setText(this.m);
    L51:
        View r15 = this.b;
        if (r15 == null) goto L59;
        View r16 = r15.findViewById(R.id.topRightCloseBtn);
        if (r16 == null) goto L59;
        if (this.s == false) goto L58;
        r7 = 0;
    L58:
        r16.setVisibility(r7);
        r16.setOnClickListener(new a0(this));
    L59:
        FontUtils.d(this.f, FontUtils.b(FontUtils.FontType.ROBOTO_REGULAR));
        YYTextView r17 = this.c;
        FontUtils.FontType r18 = FontUtils.FontType.ROBOTO_BOLD;
        FontUtils.d(r17, FontUtils.b(r18));
        FontUtils.d(this.d, FontUtils.b(r18));
        return;
    L31:
        r10 = null;
        goto L32
    L15:
        r5 = null;
        goto L16
    L5:
        r2 = null;
        goto L6
    }

    private static final void k(e0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Dialog r2 = r0.h;
        if (r2 == null) goto L5;
        r2.dismiss();
    L5:
        x r3 = r0.i;
        if (r3 == null) goto L9;
        r3.cancel();
        return;
    }

    private final void l() {
        View r0 = this.b;
        Intrinsics.e(r0);
        final View r1 = r0.findViewById(R.id.content);
        if (r1 == null) goto L6;
        r1.post(new d0(this, r1));
        return;
    }

    private static final void m(e0 r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$it");
        ConstraintLayout.LayoutParams r1 = null;
        if (r3.n == false) goto L29;
        YYTextView r0 = r3.c;
        if (r0 == null) goto L7;
        ViewGroup.LayoutParams r2 = r0.getLayoutParams();
    L9:
        if ((r2 instanceof ConstraintLayout.LayoutParams) == false) goto L11;
        ConstraintLayout.LayoutParams r5 = (ConstraintLayout.LayoutParams) r2;
    L12:
        if (r5 == null) goto L17;
        r5.M = r4.getMeasuredWidth() / 2;
        YYTextView r6 = r3.c;
        if (r6 == null) goto L17;
        r6.setLayoutParams(r5);
    L17:
        YYTextView r7 = r3.d;
        if (r7 == null) goto L20;
        ViewGroup.LayoutParams r8 = r7.getLayoutParams();
    L22:
        if ((r8 instanceof ConstraintLayout.LayoutParams) == false) goto L24;
        r1 = (ConstraintLayout.LayoutParams) r8;
    L24:
        if (r1 == null) goto L39;
        r1.M = r4.getMeasuredWidth() / 2;
        YYTextView r9 = r3.d;
        if (r9 == null) goto L43;
    L28:
        r9.setLayoutParams(r1);
        return;
    L43:
        return;
    L39:
        return;
    L20:
        r8 = null;
        goto L22
    L11:
        r5 = null;
        goto L12
    L7:
        r2 = null;
        goto L9
    L29:
        YYTextView r10 = r3.c;
        if (r10 == null) goto L32;
        ViewGroup.LayoutParams r11 = r10.getLayoutParams();
    L34:
        if ((r11 instanceof ConstraintLayout.LayoutParams) == false) goto L36;
        r1 = (ConstraintLayout.LayoutParams) r11;
    L36:
        if (r1 == null) goto L41;
        r1.M = (r4.getMeasuredWidth() / 3) * 2;
        r9 = r3.c;
        if (r9 != null) goto L28;
        return;
    L41:
        return;
    L32:
        r11 = null;
        goto L34
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    public final void e() {
        Dialog r0 = this.h;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    public final void f() {
        this.n = false;
        YYTextView r0 = this.d;
        if (r0 == null) goto L7;
        r0.setVisibility(8);
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.p1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r2) {
        this.h = r2;
        if (r2 == null) goto L6;
        View r0 = this.b;
        Intrinsics.e(r0);
        r2.setContentView(r0);
        g();
        r2.setCancelable(this.o);
        r2.setCanceledOnTouchOutside(this.q);
        l();
        return;
    }

    public final void n(@Nullable x r1) {
        this.i = r1;
    }

    public final void o(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        YYTextView r0 = this.d;
        if (r0 == null) goto L6;
        r0.setText(r2);
    L6:
        this.l = r2;
    }

    public final void p(boolean r1) {
        this.o = r1;
    }

    public final void q(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        YYTextView r0 = this.f;
        if (r0 == null) goto L6;
        r0.setText(r2);
    L6:
        this.m = r2;
    }

    public final void r(@Nullable p r5) {
        this.r = r5;
        if (r5 == null) goto L17;
        this.a.d.setVisibility(0);
        RecycleImageView r0 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.contentIcon");
        ViewGroup.LayoutParams r2 = r0.getLayoutParams();
        if (r2 == null) goto L16;
        ConstraintLayout.LayoutParams r3 = (ConstraintLayout.LayoutParams) r2;
        ((ViewGroup.MarginLayoutParams) r3).width = r5.d();
        ((ViewGroup.MarginLayoutParams) r3).height = r5.a();
        r0.setLayoutParams(r3);
        if (r5.b() <= 0) goto L10;
        RecycleImageView r1 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.contentIcon");
        com.yy.weight.extensions.k.r(r1, r5.b());
        return;
    L10:
        if (r5.d() > 0) goto L12;
    L14:
        RecycleImageView r4 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.contentIcon");
        com.yy.weight.extensions.k.s(r4, r5.c());
        return;
    L12:
        if (r5.a() <= 0) goto L14;
        RecycleImageView r6 = this.a.d;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.contentIcon");
        com.yy.weight.extensions.k.q(r6, r5.c(), CommonExtensionsKt.q(Integer.valueOf(r5.d())).intValue(), CommonExtensionsKt.q(Integer.valueOf(r5.a())).intValue());
        return;
    L16:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L17:
        this.a.d.setVisibility(8);
    }

    public final void s(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        YYTextView r0 = this.c;
        if (r0 == null) goto L6;
        r0.setText(r2);
    L6:
        this.k = r2;
    }

    public final void t(@NotNull DialogInterface.OnDismissListener r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        Dialog r0 = this.h;
        if (r0 == null) goto L6;
        r0.setOnDismissListener(r2);
        return;
    }

    public final void u(boolean r1) {
        this.q = r1;
    }

    public final void v(boolean r1) {
        this.p = r1;
    }

    public final void w(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        YYTextView r0 = this.g;
        if (r0 == null) goto L6;
        r0.setText(r2);
    L6:
        this.j = r2;
        YYTextView r3 = this.g;
        if (r3 == null) goto L11;
        r3.setVisibility(0);
        return;
    }

    public final void x(boolean r3) {
        this.s = r3;
        View r0 = this.b;
        if (r0 == null) goto L5;
        View r1 = r0.findViewById(R.id.topRightCloseBtn);
    L6:
        if (r1 == null) goto L13;
        if (r3 == false) goto L10;
        int r4 = 0;
    L11:
        r1.setVisibility(r4);
        return;
    L10:
        r4 = 8;
        goto L11
    L13:
        return;
    L5:
        r1 = null;
        goto L6
    }
}
