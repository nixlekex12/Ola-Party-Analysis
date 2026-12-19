package com.yy.report.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class t0 extends com.yy.framework.core.ui.dialog.frame.b<com.yy.report.databinding.h> {

    @SourceDebugExtension
    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<t0, com.yy.report.databinding.h> {

        @NotNull
        private final Context l;

        @NotNull
        private final CharSequence m;

        @NotNull
        private final String n;

        @NotNull
        private final com.yy.report.ui.callback.b o;

        public a(@NotNull Context r2, @NotNull CharSequence r3, @NotNull String r4, @NotNull com.yy.report.ui.callback.b r5) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
            Intrinsics.checkNotNullParameter(r4, "title");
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

        public static /* synthetic */ void m(DialogInterface r0) {
            q(r0);
        }

        public static /* synthetic */ void n(a r0, View r1) {
            s(r0, r1);
        }

        private static final void q(DialogInterface r0) {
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
        public /* bridge */ /* synthetic */ t0 a() {
            return o();
        }

        @NotNull
        public t0 o() {
            t0 r0 = new t0();
            f(a1.f().m() - w0.d(50));
            j(R.style.normal_yydialog);
            d(17);
            com.yy.report.databinding.h r1 = com.yy.report.databinding.h.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(\n               …null, false\n            )");
            p(r0, r1);
            return r0;
        }

        protected void p(@NotNull t0 r2, @NotNull com.yy.report.databinding.h r3) {
            Intrinsics.checkNotNullParameter(r2, "dialog");
            Intrinsics.checkNotNullParameter(r3, "layout");
            super.b(r2, r3);
            r2.p(new q0());
            r3.c.setText(this.m);
            r3.d.setText(this.n);
            r3.f.setOnClickListener(new r0(this));
            r3.g.setOnClickListener(new s0(this));
        }
    }

    public t0() {
        super(com.yy.framework.core.ui.dialog.frame.g.e2);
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
