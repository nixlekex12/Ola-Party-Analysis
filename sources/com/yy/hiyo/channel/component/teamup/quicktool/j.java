package com.yy.hiyo.channel.component.teamup.quicktool;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.a0;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.databinding.t4;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    public static final a f = null;

    @NotNull
    private final String a;
    private Context b;
    private t4 c;

    @Nullable
    private Function1<? super String, Unit> d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements TextWatcher {
        final /* synthetic */ j a;

        b(j r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r1) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "s");
            t4 r5 = j.g(this.a);
            if (r5 != null) goto L5;
            Intrinsics.x("binding");
            r5 = null;
        L5:
            r5.d.setEnabled(p1.G(r1.toString()));
        }
    }

    static {
        f = new a(null);
    }

    public j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "title");
        this.a = r2;
    }

    public static /* synthetic */ void a(Dialog r0, int r1) {
        l(r0, r1);
    }

    public static /* synthetic */ void b(Dialog r0, DialogInterface r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void c(j r0, DialogInterface r1) {
        m(r0, r1);
    }

    public static /* synthetic */ void d(Dialog r0, View r1) {
        p(r0, r1);
    }

    public static /* synthetic */ void e(Dialog r0, View r1) {
        i(r0, r1);
    }

    public static /* synthetic */ void f(j r0, Dialog r1, View r2) {
        o(r0, r1, r2);
    }

    public static final /* synthetic */ t4 g(j r0) {
        return r0.c;
    }

    private static final void h(final Dialog r2, DialogInterface r3) {
        Intrinsics.checkNotNullParameter(r2, "$dialog");
        final View r4 = r2.findViewById(R.id.tv_edit);
        if (r4 != null) goto L5;
        return;
    L5:
        if ((r4 instanceof YYEditText) == false) goto L7;
        ((YYEditText) r4).setRawInputType(2);
    L7:
        u.X(new i(r2, r4), 150);
    }

    private static final void i(Dialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "$dialog");
        Intrinsics.checkNotNullParameter(r2, "$it");
        a0.d(r1.getContext(), r2);
    }

    private final void j(View r2) {
        if (r2 == null) goto L5;
        r2.requestFocus();
        a0.b(r2.getContext(), r2);
        return;
    }

    private final void k(final Dialog r3) {
        Window r0 = r3.getWindow();
        if (r0 == null) goto L5;
        View r1 = r0.getDecorView();
    L6:
        if (r1 == null) goto L9;
        r1.setSystemUiVisibility(2050);
    L9:
        Window r2 = r3.getWindow();
        if (r2 == null) goto L15;
        View r4 = r2.getDecorView();
        if (r4 == null) goto L16;
        r4.setOnSystemUiVisibilityChangeListener(new f(r3));
        return;
    L16:
        return;
    L15:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void l(Dialog r0, int r1) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        Window r2 = r0.getWindow();
        if (r2 == null) goto L5;
        View r3 = r2.getDecorView();
    L6:
        if (r3 == null) goto L10;
        r3.setSystemUiVisibility(4354);
        return;
    L10:
        return;
    L5:
        r3 = null;
        goto L6
    }

    private static final void m(j r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        t4 r2 = r0.c;
        if (r2 != null) goto L5;
        Intrinsics.x("binding");
        r2 = null;
    L5:
        r0.j(r2.c);
    }

    private final void n(final Dialog r5) {
        t4 r0 = this.c;
        t4 r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        r0.c.requestFocus();
        t4 r2 = this.c;
        if (r2 != null) goto L8;
        Intrinsics.x("binding");
        r2 = null;
    L8:
        r2.g.setText(this.a);
        t4 r3 = this.c;
        if (r3 != null) goto L11;
        Intrinsics.x("binding");
        r3 = null;
    L11:
        r3.d.setOnClickListener(new g(this, r5));
        t4 r4 = this.c;
        if (r4 != null) goto L14;
        Intrinsics.x("binding");
        r4 = null;
    L14:
        r4.b.setOnClickListener(new h(r5));
        t4 r6 = this.c;
        if (r6 != null) goto L17;
        Intrinsics.x("binding");
    L18:
        r1.c.addTextChangedListener(new b(this));
        return;
    L17:
        r1 = r6;
        goto L18
    }

    private static final void o(j r2, Dialog r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$this_initView");
        t4 r5 = r2.c;
        if (r5 != null) goto L5;
        Intrinsics.x("binding");
        r5 = null;
    L5:
        Editable r6 = r5.c.getText();
        if (r6 != null) goto L8;
    L11:
        boolean r1 = true;
    L12:
        if (r1 == false) goto L15;
        ToastUtils.q(r3.getContext(), "不可填写为空", 0);
        return;
    L15:
        Function1<? super String, Unit> r7 = r2.d;
        if (r7 == null) goto L18;
        r7.invoke(r6.toString());
    L18:
        r3.dismiss();
        return;
    L8:
        if (kotlin.text.h.C(r6) == true) goto L11;
        r1 = false;
        goto L12
    }

    private static final void p(Dialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$this_initView");
        r0.dismiss();
    }

    private final void q(Dialog r3) {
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

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void beforeShow(@NotNull final Dialog r2) {
        Intrinsics.checkNotNullParameter(r2, "dialog");
        r2.setOnShowListener(new e(r2));
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.U0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull Dialog r3) {
        Intrinsics.checkNotNullParameter(r3, "dialog");
        q(r3);
        Context r0 = r3.getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "context");
        this.b = r0;
        t4 r1 = t4.c(r3.getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(r1, "inflate(layoutInflater)");
        this.c = r1;
        if (r1 != null) goto L5;
        Intrinsics.x("binding");
        r1 = null;
    L5:
        r3.setContentView(r1.b());
        n(r3);
        r3.setOnDismissListener(new d(this));
        k(r3);
    }

    public final void r(@Nullable Function1<? super String, Unit> r1) {
        this.d = r1;
    }
}
