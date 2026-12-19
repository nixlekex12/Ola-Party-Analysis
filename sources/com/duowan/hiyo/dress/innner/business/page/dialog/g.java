package com.duowan.hiyo.dress.innner.business.page.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends com.yy.framework.core.ui.dialog.frame.d {

    @Nullable
    private YYTextView n;

    @Nullable
    private View.OnClickListener o;

    @Nullable
    private YYTextView p;

    @Nullable
    private View.OnClickListener q;

    public static final class a extends com.yy.framework.core.ui.dialog.frame.d.a<g> {

        @Nullable
        private CharSequence l;

        @Nullable
        private View.OnClickListener m;

        @Nullable
        private String n;

        @Nullable
        private View.OnClickListener o;
        private int p;

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
            this.p = -1;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.d.a
        public /* bridge */ /* synthetic */ g a() {
            return i();
        }

        @NotNull
        public g i() {
            g r0 = new g();
            f(a1.f().m());
            e(w0.d(124.0f));
            d(80);
            j(r0, b(R.layout.dialog_dress_reconfirm));
            return r0;
        }

        protected void j(@NotNull g r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "dialog");
            super.c(r2, r3);
            View r4 = g.s(r2).findViewById(R.id.cancel_tv);
            Intrinsics.checkNotNullExpressionValue(r4, "dialog.getRootView().findViewById(R.id.cancel_tv)");
            g.t(r2, (YYTextView) r4);
            View r5 = g.s(r2).findViewById(R.id.confirm_tv);
            Intrinsics.checkNotNullExpressionValue(r5, "dialog.getRootView().findViewById(R.id.confirm_tv)");
            g.v(r2, (YYTextView) r5);
            g.u(r2, this.l);
            r2.C(this.m);
            g.x(r2, this.n);
            r2.D(this.o);
            int r6 = this.p;
            if (r6 == (-1)) goto L6;
            g.w(r2, r6);
            return;
        }

        @NotNull
        public final a k(int r2, @Nullable View.OnClickListener r3) {
            String r4 = x0.k(r2);
            Intrinsics.checkNotNullExpressionValue(r4, "getString(pButtonText)");
            l(r4, r3);
            return this;
        }

        @NotNull
        public final a l(@NotNull String r2, @Nullable View.OnClickListener r3) {
            Intrinsics.checkNotNullParameter(r2, "pButtonText");
            this.n = r2;
            this.o = r3;
            return this;
        }

        @NotNull
        public final a m(int r1) {
            this.p = x0.b(r1);
            return this;
        }
    }

    public g() {
        super(com.yy.framework.core.ui.dialog.frame.g.n1);
    }

    private final void A(YYTextView r1) {
        this.p = r1;
    }

    private final void B(CharSequence r2) {
        if (r.e(r2) == true) goto L9;
        YYTextView r0 = this.p;
        if (r0 == null) goto L10;
        r0.setText(r2);
        return;
    L10:
        return;
    }

    private final void E(YYTextView r1) {
        this.n = r1;
    }

    private final void F(int r2) {
        YYTextView r0 = this.n;
        if (r0 == null) goto L6;
        r0.setTextColor(r2);
        return;
    }

    private final void G(CharSequence r2) {
        if (r.e(r2) == true) goto L9;
        YYTextView r0 = this.n;
        if (r0 == null) goto L10;
        r0.setText(r2);
        return;
    L10:
        return;
    }

    public static /* synthetic */ void q(g r0, Dialog r1, View r2) {
        y(r0, r1, r2);
    }

    public static /* synthetic */ void r(g r0, Dialog r1, View r2) {
        z(r0, r1, r2);
    }

    public static final /* synthetic */ View s(g r0) {
        return r0.g();
    }

    public static final /* synthetic */ void t(g r0, YYTextView r1) {
        r0.A(r1);
    }

    public static final /* synthetic */ void u(g r0, CharSequence r1) {
        r0.B(r1);
    }

    public static final /* synthetic */ void v(g r0, YYTextView r1) {
        r0.E(r1);
    }

    public static final /* synthetic */ void w(g r0, int r1) {
        r0.F(r1);
    }

    public static final /* synthetic */ void x(g r0, CharSequence r1) {
        r0.G(r1);
    }

    private static final void y(g r1, Dialog r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        View.OnClickListener r4 = r1.o;
        if (r4 == null) goto L5;
        r4.onClick(r3);
    L5:
        r2.dismiss();
    }

    private static final void z(g r1, Dialog r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        View.OnClickListener r4 = r1.q;
        if (r4 == null) goto L5;
        r4.onClick(r3);
    L5:
        r2.dismiss();
    }

    public final void C(@Nullable View.OnClickListener r1) {
        this.q = r1;
    }

    public final void D(@Nullable View.OnClickListener r1) {
        this.o = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.d
    public void i() {
    }

    @Override // com.yy.framework.core.ui.dialog.frame.d, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r3) {
        super.init(r3);
        if (r3 != null) goto L5;
        return;
    L5:
        YYTextView r0 = this.n;
        if (r0 == null) goto L8;
        r0.setOnClickListener(new e(this, r3));
    L8:
        YYTextView r1 = this.p;
        if (r1 == null) goto L12;
        r1.setOnClickListener(new f(this, r3));
        return;
    }
}
