package com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.weight.YYPlaceHolderView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class j extends ThemeBaseDialog {
    private final int j;

    @NotNull
    private String k;

    @Nullable
    private String l;

    @Nullable
    private String m;

    @Nullable
    private Function1<? super View, Unit> n;

    @Nullable
    private Function1<? super View, Unit> o;
    private com.yy.hiyo.channel.plugins.audiopk.databinding.c p;
    private TextView q;
    private TextView r;
    private TextView s;
    private YYPlaceHolderView t;

    @Nullable
    private Function0<? extends View> u;

    public static final class a implements com.yy.hiyo.channel.plugins.audiopk.widget.theme.f {
        final /* synthetic */ j a;

        a(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.audiopk.widget.theme.f
        public void a(int r1, boolean r2, @Nullable com.yy.hiyo.dyres.inner.d r3, @Nullable Integer r4) {
            if (r4 == null) goto L4;
            int r5 = r4.intValue();
        L5:
            Drawable r6 = x0.e(r5);
            if (r6 != null) goto L8;
            r6 = x0.e(R.drawable.dialog_audio_pk_positive_0784ed_to_f63738_btn);
        L8:
            TextView r7 = j.q(this.a);
            if (r7 != null) goto L11;
            Intrinsics.x("positiveTv");
            r7 = null;
        L11:
            if (r2 == false) goto L13;
            Intrinsics.checkNotNullExpressionValue(r6, "drawable");
            r6 = new com.yy.weight.drawable.c(r6);
        L13:
            r7.setBackground(r6);
            return;
        L4:
            r5 = 0;
            goto L5
        }
    }

    public j(int r1) {
        this.j = r1;
        this.k = "";
        this.l = x0.k(R.string.ok);
        this.m = x0.k(R.string.cancel);
    }

    private final void A() {
        String r0 = this.l;
        TextView r1 = null;
        if (r0 == null) goto L11;
        TextView r3 = this.r;
        if (r3 != null) goto L7;
        Intrinsics.x("positiveTv");
        r3 = null;
    L7:
        r3.setVisibility(0);
        TextView r4 = this.r;
        if (r4 != null) goto L10;
        Intrinsics.x("positiveTv");
        r4 = null;
    L10:
        r4.setText(r0);
    L15:
        TextView r2 = this.r;
        if (r2 != null) goto L18;
        Intrinsics.x("positiveTv");
    L19:
        r1.setOnClickListener(new i(this));
        return;
    L18:
        r1 = r2;
        goto L19
    L11:
        TextView r5 = this.r;
        if (r5 != null) goto L14;
        Intrinsics.x("positiveTv");
        r5 = null;
    L14:
        r5.setVisibility(8);
        goto L15
    }

    private static final void B(j r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Function1<? super View, Unit> r0 = r2.n;
        if (r0 == null) goto L5;
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r0.invoke(r3);
    L5:
        r2.c();
    }

    public static /* synthetic */ void o(j r0, View r1) {
        z(r0, r1);
    }

    public static /* synthetic */ void p(j r0, View r1) {
        B(r0, r1);
    }

    public static final /* synthetic */ TextView q(j r0) {
        return r0.r;
    }

    private final void x() {
        TextView r0 = this.q;
        if (r0 != null) goto L5;
        Intrinsics.x("msgTv");
        r0 = null;
    L5:
        r0.setText(this.k);
    }

    private final void y() {
        String r0 = this.m;
        TextView r1 = null;
        if (r0 == null) goto L11;
        TextView r3 = this.s;
        if (r3 != null) goto L7;
        Intrinsics.x("negativeTv");
        r3 = null;
    L7:
        r3.setVisibility(0);
        TextView r4 = this.s;
        if (r4 != null) goto L10;
        Intrinsics.x("negativeTv");
        r4 = null;
    L10:
        r4.setText(r0);
    L15:
        TextView r2 = this.s;
        if (r2 != null) goto L18;
        Intrinsics.x("negativeTv");
    L19:
        r1.setOnClickListener(new h(this));
        return;
    L18:
        r1 = r2;
        goto L19
    L11:
        TextView r5 = this.s;
        if (r5 != null) goto L14;
        Intrinsics.x("negativeTv");
        r5 = null;
    L14:
        r5.setVisibility(8);
        goto L15
    }

    private static final void z(j r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Function1<? super View, Unit> r0 = r2.o;
        if (r0 == null) goto L5;
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r0.invoke(r3);
    L5:
        r2.c();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog.ThemeBaseDialog
    protected void f(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "view");
        com.yy.hiyo.channel.plugins.audiopk.databinding.c r5 = this.p;
        YYPlaceHolderView r1 = null;
        if (r5 != null) goto L5;
        Intrinsics.x("binding");
        r5 = null;
    L5:
        YYTextView r6 = r5.c;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.msg");
        this.q = r6;
        com.yy.hiyo.channel.plugins.audiopk.databinding.c r7 = this.p;
        if (r7 != null) goto L8;
        Intrinsics.x("binding");
        r7 = null;
    L8:
        YYTextView r8 = r7.f;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.positiveBtn");
        this.r = r8;
        com.yy.hiyo.channel.plugins.audiopk.databinding.c r9 = this.p;
        if (r9 != null) goto L11;
        Intrinsics.x("binding");
        r9 = null;
    L11:
        YYTextView r10 = r9.d;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.negativeBtn");
        this.s = r10;
        com.yy.hiyo.channel.plugins.audiopk.databinding.c r11 = this.p;
        if (r11 != null) goto L14;
        Intrinsics.x("binding");
        r11 = null;
    L14:
        YYPlaceHolderView r12 = r11.b;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.belowMsgHolder");
        this.t = r12;
        Function0<? extends View> r0 = this.u;
        if (r0 == null) goto L20;
        if (r12 != null) goto L18;
        Intrinsics.x("belowMsgHolder");
    L19:
        r1.c(r0.invoke());
        goto L20
    L18:
        r1 = r12;
    L20:
        x();
        A();
        y();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog.ThemeBaseDialog
    @NotNull
    protected View g(@NotNull ViewGroup r6) {
        Intrinsics.checkNotNullParameter(r6, "parent");
        Context r1 = r6.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "parent.context");
        LayoutInflater r3 = LayoutInflater.from(r1);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.audiopk.databinding.c r7 = com.yy.hiyo.channel.plugins.audiopk.databinding.c.c(r3, r6, false);     // Catch: Exception -> L5
    L7:
        this.p = r7;
        if (r7 != null) goto L10;
        Intrinsics.x("binding");
        r7 = null;
    L10:
        YYConstraintLayout r8 = r7.b();
        Intrinsics.checkNotNullExpressionValue(r8, "binding.root");
        return r8;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r2 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.audiopk.databinding.c.c(r2, r6, false);
        goto L7
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return this.j;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog.ThemeBaseDialog
    protected void h() {
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog.ThemeBaseDialog
    protected void i(@NotNull Dialog r2) {
        Intrinsics.checkNotNullParameter(r2, "dialog");
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.widget.theme.dialog.ThemeBaseDialog
    protected void j(int r2, int r3) {
        super.j(r2, r3);
        com.yy.hiyo.channel.plugins.audiopk.widget.theme.b r4 = com.yy.hiyo.channel.plugins.audiopk.widget.theme.b.a;
        r4.F(r4.g(), r2).d(this).a().a(new a(this));
    }

    public final void r(@Nullable Function0<? extends View> r1) {
        this.u = r1;
    }

    public final void s(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        if (Intrinsics.c(r2, this.k) == false) goto L5;
        return;
    L5:
        this.k = r2;
        if (getLifecycle().b().isAtLeast(Lifecycle.State.STARTED) == false) goto L9;
        x();
        return;
    }

    public final void t(@NotNull Function1<? super View, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        if (Intrinsics.c(r2, this.o) == false) goto L5;
        return;
    L5:
        this.o = r2;
        if (getLifecycle().b().isAtLeast(Lifecycle.State.STARTED) == false) goto L9;
        y();
        return;
    }

    public final void u(@Nullable String r2) {
        if (Intrinsics.c(r2, this.m) == false) goto L5;
        return;
    L5:
        this.m = r2;
        if (getLifecycle().b().isAtLeast(Lifecycle.State.STARTED) == false) goto L9;
        y();
        return;
    }

    public final void v(@NotNull Function1<? super View, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        if (Intrinsics.c(r2, this.n) == false) goto L5;
        return;
    L5:
        this.n = r2;
        if (getLifecycle().b().isAtLeast(Lifecycle.State.STARTED) == false) goto L9;
        A();
        return;
    }

    public final void w(@Nullable String r2) {
        if (Intrinsics.c(r2, this.l) == false) goto L5;
        return;
    L5:
        this.l = r2;
        if (getLifecycle().b().isAtLeast(Lifecycle.State.STARTED) == false) goto L9;
        A();
        return;
    }
}
