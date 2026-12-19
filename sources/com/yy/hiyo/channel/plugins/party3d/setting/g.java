package com.yy.hiyo.channel.plugins.party3d.setting;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a0;
import com.yy.base.utils.r;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final String a;
    private final int b;

    @NotNull
    private final Function1<String, Unit> c;
    private com.yy.hiyo.channel.plugins.party3d.databinding.j d;

    @NotNull
    private final InputFilter f;

    public static final class a implements TextWatcher {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r1) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
            com.yy.base.logger.m.l("lzw-tag", "onTextChanged s= " + r1, new Object[0]);
            if (r1 != null) goto L5;
            r1 = "";
        L5:
            com.yy.hiyo.channel.plugins.party3d.databinding.j r5 = g.g(this.a);
            if (r5 != null) goto L8;
            Intrinsics.x("binding");
            r5 = null;
        L8:
            r5.c.setEnabled(!kotlin.text.h.C(r1));
            g.h(this.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(@NotNull String r2, int r3, @NotNull Function1<? super String, Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "originText");
        Intrinsics.checkNotNullParameter(r4, "callback");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.f = new com.yy.hiyo.channel.plugins.party3d.setting.a(this);
    }

    public static /* synthetic */ void a(Dialog r0, g r1, DialogInterface r2) {
        i(r0, r1, r2);
    }

    public static /* synthetic */ CharSequence b(g r0, CharSequence r1, int r2, int r3, Spanned r4, int r5, int r6) {
        return p(r0, r1, r2, r3, r4, r5, r6);
    }

    public static /* synthetic */ void c(Dialog r0, g r1, DialogInterface r2) {
        k(r0, r1, r2);
    }

    public static /* synthetic */ void d(Dialog r0, View r1) {
        m(r0, r1);
    }

    public static /* synthetic */ void e(g r0, Dialog r1, View r2) {
        n(r0, r1, r2);
    }

    public static /* synthetic */ void f(Dialog r0, g r1) {
        j(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.party3d.databinding.j g(g r0) {
        return r0.d;
    }

    public static final /* synthetic */ void h(g r0) {
        r0.q();
    }

    private static final void i(final Dialog r0, final g r1, DialogInterface r2) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        u.X(new f(r0, r1), 150);
    }

    private static final void j(Dialog r1, g r2) {
        Intrinsics.checkNotNullParameter(r1, "$dialog");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Context r3 = r1.getContext();
        com.yy.hiyo.channel.plugins.party3d.databinding.j r4 = r2.d;
        if (r4 != null) goto L5;
        Intrinsics.x("binding");
        r4 = null;
    L5:
        a0.d(r3, r4.d);
    }

    private static final void k(Dialog r0, g r1, DialogInterface r2) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Context r3 = r0.getContext();
        com.yy.hiyo.channel.plugins.party3d.databinding.j r4 = r1.d;
        if (r4 != null) goto L5;
        Intrinsics.x("binding");
        r4 = null;
    L5:
        a0.b(r3, r4.d);
    }

    private final String l(String r5) {
        int r1 = 0;
        if (kotlin.text.h.P(r5, " ", false, 2, null) == true) goto L5;
        return r5;
    L5:
        int r0 = r5.length();
    L6:
        if (r1 >= r0) goto L12;
        if (r5.charAt(r1) != ' ') goto L9;
        r1 = r1 + 1;
        goto L6
    L9:
        String r6 = r5.substring(r1);
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String).substring(startIndex)");
        return r6;
    L12:
        return "";
    }

    private static final void m(Dialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$dialog");
        r0.dismiss();
    }

    private static final void n(g r0, Dialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$dialog");
        Function1<String, Unit> r3 = r0.c;
        com.yy.hiyo.channel.plugins.party3d.databinding.j r4 = r0.d;
        if (r4 != null) goto L5;
        Intrinsics.x("binding");
        r4 = null;
    L5:
        r3.invoke(kotlin.text.h.f1(r4.d.getText().toString()).toString());
        r1.dismiss();
    }

    private final void o(Dialog r3) {
        Window r0 = r3.getWindow();
        if (r0 == null) goto L5;
        WindowManager.LayoutParams r1 = r0.getAttributes();
    L6:
        if (r1 == null) goto L8;
        r1.gravity = 17;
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

    private static final CharSequence p(g r1, CharSequence r2, int r3, int r4, Spanned r5, int r6, int r7) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2.toString().contentEquals("\n") == false) goto L6;
        return "";
    L6:
        if (kotlin.text.h.P(r2.toString(), " ", false, 2, null) == false) goto L11;
        if (r6 == 0) goto L9;
        return null;
    L9:
        return r1.l(r2.toString());
    L11:
        return null;
    }

    private final void q() {
        com.yy.hiyo.channel.plugins.party3d.databinding.j r0 = this.d;
        com.yy.hiyo.channel.plugins.party3d.databinding.j r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        String r2 = r0.d.getText().toString();
        com.yy.hiyo.channel.plugins.party3d.databinding.j r3 = this.d;
        if (r3 != null) goto L8;
        Intrinsics.x("binding");
        r3 = null;
    L8:
        YYTextView r4 = r3.f;
        StringBuilder r5 = new StringBuilder();
        r5.append(r2.length());
        r5.append('/');
        r5.append(this.b);
        r4.setText(r5.toString());
        if (r.e(r2) == false) goto L11;
        int r6 = 0;
    L13:
        if (r6 < this.b) goto L19;
        com.yy.hiyo.channel.plugins.party3d.databinding.j r7 = this.d;
        if (r7 != null) goto L17;
        Intrinsics.x("binding");
    L18:
        YYTextView r8 = r1.f;
        String r9 = "#F3393D";
    L24:
        r8.setTextColor(com.yy.base.utils.i.e(r9));
        return;
    L17:
        r1 = r7;
        goto L18
    L19:
        com.yy.hiyo.channel.plugins.party3d.databinding.j r10 = this.d;
        if (r10 != null) goto L22;
        Intrinsics.x("binding");
    L23:
        r8 = r1.f;
        r9 = "#c8ccd1";
        goto L24
    L22:
        r1 = r10;
        goto L23
    L11:
        r6 = r2.length();
        goto L13
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void beforeShow(@NotNull final Dialog r2) {
        Intrinsics.checkNotNullParameter(r2, "dialog");
        com.yy.framework.core.ui.dialog.frame.e.a(this, r2);
        r2.setOnShowListener(new d(r2, this));
        r2.setOnDismissListener(new e(r2, this));
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.k1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull final Dialog r8) {
        Intrinsics.checkNotNullParameter(r8, "dialog");
        o(r8);
        LayoutInflater r0 = r8.getLayoutInflater();
        Window r1 = r8.getWindow();
        com.yy.hiyo.channel.plugins.party3d.databinding.j r2 = null;
        if (r1 == null) goto L5;
        View r3 = r1.getDecorView();
    L7:
        if ((r3 instanceof ViewGroup) == false) goto L9;
        ViewGroup r4 = (ViewGroup) r3;
    L10:
        com.yy.hiyo.channel.plugins.party3d.databinding.j r5 = com.yy.hiyo.channel.plugins.party3d.databinding.j.c(r0, r4, false);
        Intrinsics.checkNotNullExpressionValue(r5, "inflate(\n            dia…iewGroup, false\n        )");
        this.d = r5;
        if (r5 != null) goto L13;
        Intrinsics.x("binding");
        r5 = null;
    L13:
        r8.setContentView(r5.b());
        com.yy.hiyo.channel.plugins.party3d.databinding.j r6 = this.d;
        if (r6 != null) goto L16;
        Intrinsics.x("binding");
        r6 = null;
    L16:
        r6.d.requestFocus();
        com.yy.hiyo.channel.plugins.party3d.databinding.j r7 = this.d;
        if (r7 != null) goto L19;
        Intrinsics.x("binding");
        r7 = null;
    L19:
        r7.b.setOnClickListener(new b(r8));
        com.yy.hiyo.channel.plugins.party3d.databinding.j r9 = this.d;
        if (r9 != null) goto L22;
        Intrinsics.x("binding");
        r9 = null;
    L22:
        r9.d.addTextChangedListener(new a(this));
        InputFilter.LengthFilter r10 = new InputFilter.LengthFilter(this.b);
        com.yy.hiyo.channel.plugins.party3d.databinding.j r11 = this.d;
        if (r11 != null) goto L25;
        Intrinsics.x("binding");
        r11 = null;
    L25:
        r11.d.setFilters(new InputFilter[]{this.f, r10});
        com.yy.hiyo.channel.plugins.party3d.databinding.j r12 = this.d;
        if (r12 != null) goto L28;
        Intrinsics.x("binding");
        r12 = null;
    L28:
        r12.d.setText(this.a);
        com.yy.hiyo.channel.plugins.party3d.databinding.j r13 = this.d;
        if (r13 != null) goto L31;
        Intrinsics.x("binding");
        r13 = null;
    L31:
        YYEditText r14 = r13.d;
        com.yy.hiyo.channel.plugins.party3d.databinding.j r15 = this.d;
        if (r15 != null) goto L34;
        Intrinsics.x("binding");
        r15 = null;
    L34:
        r14.setSelection(r15.d.getText().length());
        com.yy.hiyo.channel.plugins.party3d.databinding.j r16 = this.d;
        if (r16 != null) goto L37;
        Intrinsics.x("binding");
    L38:
        r2.c.setOnClickListener(new c(this, r8));
        return;
    L37:
        r2 = r16;
        goto L38
    L9:
        r4 = null;
        goto L10
    L5:
        r3 = null;
        goto L7
    }
}
