package com.yy.report.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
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
public final class i0 extends com.yy.framework.core.ui.dialog.frame.b<com.yy.report.databinding.f> {

    @SourceDebugExtension
    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<i0, com.yy.report.databinding.f> {

        @NotNull
        private final Context l;

        @NotNull
        private final com.yy.report.ui.callback.b m;

        public a(@NotNull Context r2, @NotNull com.yy.report.ui.callback.b r3) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, "callback");
            super(r2);
            this.l = r2;
            this.m = r3;
        }

        public static /* synthetic */ void l(a r0, View r1) {
            q(r0, r1);
        }

        public static /* synthetic */ void m(DialogInterface r0) {
            p(r0);
        }

        private static final void p(DialogInterface r0) {
        }

        private static final void q(a r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            r0.m.a();
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ i0 a() {
            return n();
        }

        @NotNull
        public i0 n() {
            i0 r0 = new i0();
            f(a1.f().m() - w0.d(80));
            j(R.style.normal_yydialog);
            d(17);
            com.yy.report.databinding.f r1 = com.yy.report.databinding.f.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(\n               …null, false\n            )");
            o(r0, r1);
            return r0;
        }

        protected void o(@NotNull i0 r2, @NotNull com.yy.report.databinding.f r3) {
            Intrinsics.checkNotNullParameter(r2, "dialog");
            Intrinsics.checkNotNullParameter(r3, "layout");
            super.b(r2, r3);
            r2.p(new g0());
            r3.d.setOnClickListener(new h0(this));
        }
    }

    public i0() {
        super(com.yy.framework.core.ui.dialog.frame.g.h2);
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
