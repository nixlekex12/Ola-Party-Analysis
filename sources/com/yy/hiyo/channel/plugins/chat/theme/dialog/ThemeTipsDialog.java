package com.yy.hiyo.channel.plugins.chat.theme.dialog;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.framework.core.ui.dialog.frame.b;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ThemeTipsDialog extends b<com.yy.hiyo.channel.plugins.chat.databinding.a> {

    @NotNull
    private String n;

    @NotNull
    private String o;

    @NotNull
    private String p;

    @NotNull
    private String q;

    @Nullable
    private Function2<? super Boolean, ? super Boolean, Unit> r;

    @Nullable
    private Function2<? super Boolean, ? super Boolean, Unit> s;
    private boolean t;

    public static final class a extends b.a<ThemeTipsDialog, com.yy.hiyo.channel.plugins.chat.databinding.a> {

        @NotNull
        private final Context l;

        @NotNull
        private String m;

        @NotNull
        private String n;

        @NotNull
        private String o;

        @NotNull
        private String p;

        @Nullable
        private Function2<? super Boolean, ? super Boolean, Unit> q;

        @Nullable
        private Function2<? super Boolean, ? super Boolean, Unit> r;

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
            this.l = r2;
            this.m = "";
            this.n = "";
            this.o = "";
            this.p = "";
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ ThemeTipsDialog a() {
            return l();
        }

        @NotNull
        public ThemeTipsDialog l() {
            ThemeTipsDialog r0 = new ThemeTipsDialog();
            f(CommonExtensionsKt.d(310).intValue());
            j(R.style.normal_yydialog);
            d(17);
            com.yy.hiyo.channel.plugins.chat.databinding.a r1 = com.yy.hiyo.channel.plugins.chat.databinding.a.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(LayoutInflater.from(context), null, false)");
            m(r0, r1);
            return r0;
        }

        protected void m(@NotNull ThemeTipsDialog r4, @NotNull com.yy.hiyo.channel.plugins.chat.databinding.a r5) {
            Intrinsics.checkNotNullParameter(r4, "dialog");
            Intrinsics.checkNotNullParameter(r5, "layout");
            super.b(r4, r5);
            ThemeTipsDialog.C(r4, this.m, this.n, this.o, this.p);
            Function2<? super Boolean, ? super Boolean, Unit> r6 = this.q;
            if (r6 == null) goto L5;
            ThemeTipsDialog.A(r4, r6);
        L5:
            Function2<? super Boolean, ? super Boolean, Unit> r7 = this.r;
            if (r7 == null) goto L9;
            ThemeTipsDialog.z(r4, r7);
            return;
        }

        @NotNull
        public final a n(@NotNull Function2<? super Boolean, ? super Boolean, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            this.r = r2;
            return this;
        }

        @NotNull
        public final a o(@NotNull Function2<? super Boolean, ? super Boolean, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            this.q = r2;
            return this;
        }

        @NotNull
        public final a p(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "text");
            this.m = r2;
            return this;
        }

        @NotNull
        public final a q(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "text");
            this.n = r2;
            return this;
        }
    }

    public ThemeTipsDialog() {
        super(g.S);
        this.n = "";
        this.o = "";
        this.p = "";
        this.q = "";
    }

    public static final /* synthetic */ void A(ThemeTipsDialog r0, Function2 r1) {
        r0.E(r1);
    }

    public static final /* synthetic */ void B(ThemeTipsDialog r0, boolean r1) {
        r0.t = r1;
    }

    public static final /* synthetic */ void C(ThemeTipsDialog r0, String r1, String r2, String r3, String r4) {
        r0.F(r1, r2, r3, r4);
    }

    private final void D(Function2<? super Boolean, ? super Boolean, Unit> r1) {
        this.s = r1;
    }

    private final void E(Function2<? super Boolean, ? super Boolean, Unit> r1) {
        this.r = r1;
    }

    private final void F(String r1, String r2, String r3, String r4) {
        this.n = r1;
        this.o = r2;
        this.p = r3;
        this.q = r4;
    }

    public static final /* synthetic */ Function2 w(ThemeTipsDialog r0) {
        return r0.s;
    }

    public static final /* synthetic */ Function2 x(ThemeTipsDialog r0) {
        return r0.r;
    }

    public static final /* synthetic */ boolean y(ThemeTipsDialog r0) {
        return r0.t;
    }

    public static final /* synthetic */ void z(ThemeTipsDialog r0, Function2 r1) {
        r0.D(r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r18) {
        super.init(r18);
        final com.yy.hiyo.channel.plugins.chat.databinding.a r2 = h();
        if (r2 == null) goto L15;
        r2.g.setText(this.n);
        if (TextUtils.isEmpty(this.o) == true) goto L8;
        YYLinearLayout r3 = r2.d;
        Intrinsics.checkNotNullExpressionValue(r3, "lyTitle");
        k.Y(r3);
        r2.h.setText(this.o);
    L8:
        if (TextUtils.isEmpty(this.p) == true) goto L11;
        r2.f.setText(this.p);
    L11:
        if (TextUtils.isEmpty(this.q) == true) goto L13;
        r2.b.setText(this.q);
    L13:
        k.k(r2.d, 0, new ThemeTipsDialog$init$1$1(this, r2), 1, null);
        k.k(r2.f, 0, new ThemeTipsDialog$init$1$2(this, r2, r18), 1, null);
        k.k(r2.b, 0, new ThemeTipsDialog$init$1$3(this, r2, r18), 1, null);
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void l() {
    }
}
