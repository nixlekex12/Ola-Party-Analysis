package com.duowan.hiyo.dress.innner.business.page.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.base.utils.x0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends com.yy.framework.core.ui.dialog.frame.d {

    @Nullable
    private Function1<? super Integer, Unit> n;
    private int o;

    @Nullable
    private String p;

    @Nullable
    private String q;
    private int r;

    public static final class a extends com.yy.framework.core.ui.dialog.frame.d.a<k> {

        @Nullable
        private String l;

        @Nullable
        private String m;
        private int n;

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
            this.n = -1;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.d.a
        public /* bridge */ /* synthetic */ k a() {
            return i();
        }

        @NotNull
        public k i() {
            k r0 = new k();
            f(a1.f().m());
            d(80);
            j(r0, b(R.layout.dialog_dress_reset));
            r0.z(this.l, this.m);
            int r1 = this.n;
            if (r1 == (-1)) goto L5;
            k.t(r0, r1);
        L5:
            return r0;
        }

        protected void j(@NotNull k r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "dialog");
            super.c(r2, r3);
        }

        @NotNull
        public final a k(int r1) {
            this.n = x0.b(r1);
            return this;
        }

        @NotNull
        public final a l(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "firstItemText");
            Intrinsics.checkNotNullParameter(r3, "secondItemText");
            this.l = r2;
            this.m = r3;
            return this;
        }
    }

    public k() {
        super(com.yy.framework.core.ui.dialog.frame.g.n1);
        this.r = -1;
    }

    public static /* synthetic */ void q(Dialog r0, View r1) {
        w(r0, r1);
    }

    public static /* synthetic */ void r(k r0, Dialog r1, View r2) {
        v(r0, r1, r2);
    }

    public static /* synthetic */ void s(k r0, Dialog r1, View r2) {
        u(r0, r1, r2);
    }

    public static final /* synthetic */ void t(k r0, int r1) {
        r0.y(r1);
    }

    private static final void u(k r0, Dialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.o = 1;
        r1.dismiss();
    }

    private static final void v(k r0, Dialog r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.o = 2;
        r1.dismiss();
    }

    private static final void w(Dialog r0, View r1) {
        r0.dismiss();
    }

    private final void y(int r1) {
        this.r = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.d
    public void i() {
        Function1<? super Integer, Unit> r0 = this.n;
        this.n = null;
        if (r0 == null) goto L6;
        r0.invoke(Integer.valueOf(this.o));
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.d, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r5) {
        super.init(r5);
        if (r5 != null) goto L5;
        return;
    L5:
        Window r0 = r5.getWindow();
        YYTextView r1 = null;
        if (r0 == null) goto L8;
        YYTextView r2 = (YYTextView) r0.findViewById(R.id.lastSave);
    L9:
        if (r2 == null) goto L11;
        r2.setOnClickListener(new h(this, r5));
    L11:
        int r3 = this.r;
        if (r3 == (-1)) goto L15;
        if (r2 == null) goto L15;
        r2.setTextColor(r3);
    L15:
        Window r4 = r5.getWindow();
        if (r4 == null) goto L18;
        r1 = (YYTextView) r4.findViewById(R.id.origin);
    L18:
        if (r1 == null) goto L20;
        r1.setOnClickListener(new i(this, r5));
    L20:
        Window r6 = r5.getWindow();
        if (r6 == null) goto L25;
        YYTextView r7 = (YYTextView) r6.findViewById(R.id.cancel_tv);
        if (r7 == null) goto L25;
        r7.setOnClickListener(new j(r5));
    L25:
        String r8 = this.p;
        if (r8 == null) goto L30;
        if (r2 == null) goto L30;
        r2.setText(r8);
    L30:
        String r9 = this.q;
        if (r9 == null) goto L36;
        if (r1 == null) goto L37;
        r1.setText(r9);
        return;
    L37:
        return;
    L36:
        return;
    L8:
        r2 = null;
        goto L9
    }

    public final void x(@Nullable Function1<? super Integer, Unit> r1) {
        this.n = r1;
    }

    public final void z(@Nullable String r1, @Nullable String r2) {
        this.p = r1;
        this.q = r2;
    }
}
