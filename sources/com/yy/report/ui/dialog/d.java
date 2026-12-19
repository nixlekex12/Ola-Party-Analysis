package com.yy.report.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class d extends com.yy.framework.core.ui.dialog.frame.b<com.yy.report.databinding.g> {

    @SourceDebugExtension
    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<d, com.yy.report.databinding.g> {

        @NotNull
        private final Context l;

        @NotNull
        private final String m;

        @NotNull
        private final String n;

        @NotNull
        private final com.yy.report.ui.callback.a o;

        public a(@NotNull Context r2, @NotNull String r3, @NotNull String r4, @NotNull com.yy.report.ui.callback.a r5) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, "avatar");
            Intrinsics.checkNotNullParameter(r4, "nick");
            Intrinsics.checkNotNullParameter(r5, "callback");
            super(r2);
            this.l = r2;
            this.m = r3;
            this.n = r4;
            this.o = r5;
        }

        public static /* synthetic */ void l(a r0, View r1) {
            r(r0, r1);
        }

        public static /* synthetic */ void m(a r0, View r1) {
            q(r0, r1);
        }

        public static /* synthetic */ void n(a r0, View r1) {
            s(r0, r1);
        }

        private static final void q(a r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            r0.o.b();
        }

        private static final void r(a r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            r0.o.c();
        }

        private static final void s(a r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            r0.o.a();
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ d a() {
            return o();
        }

        @NotNull
        public d o() {
            d r0 = new d();
            f(a1.f().m() - w0.d(50));
            j(R.style.normal_yydialog);
            d(80);
            com.yy.report.databinding.g r1 = com.yy.report.databinding.g.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(\n               …null, false\n            )");
            p(r0, r1);
            return r0;
        }

        protected void p(@NotNull d r4, @NotNull com.yy.report.databinding.g r5) {
            Intrinsics.checkNotNullParameter(r4, "dialog");
            Intrinsics.checkNotNullParameter(r5, "layout");
            super.b(r4, r5);
            float r1 = 80;
            com.yy.base.imageloader.g.C(r5.b, this.m, w0.d(r1), w0.d(r1));
            r5.h.setText(this.n);
            r5.c.setOnClickListener(new com.yy.report.ui.dialog.a(this));
            r5.d.setOnClickListener(new b(this));
            r5.f.setOnClickListener(new c(this));
        }
    }

    public d() {
        super(com.yy.framework.core.ui.dialog.frame.g.g2);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r2) {
        super.init(r2);
        if (r2 != null) goto L5;
        return;
    L5:
        r2.setCanceledOnTouchOutside(false);
        r2.setCancelable(false);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void l() {
    }
}
