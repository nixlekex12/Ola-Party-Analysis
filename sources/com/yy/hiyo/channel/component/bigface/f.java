package com.yy.hiyo.channel.component.bigface;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.databinding.u2;
import com.yy.pushsvc.BuildConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends com.yy.framework.core.ui.dialog.frame.b<u2> {

    @SourceDebugExtension
    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<f, u2> {

        @NotNull
        private final Context l;
        private final long m;

        @NotNull
        private final com.yy.hiyo.wallet.base.weight.f.b n;

        public a(@NotNull Context r2, long r3, @NotNull com.yy.hiyo.wallet.base.weight.f.b r5) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r5, "callback");
            super(r2);
            this.l = r2;
            this.m = r3;
            this.n = r5;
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
            r0.n.d();
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ f a() {
            return n();
        }

        @NotNull
        public f n() {
            f r0 = new f();
            f(a1.f().m() - w0.d(80));
            j(R.style.normal_yydialog);
            d(17);
            u2 r1 = u2.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(\n               …null, false\n            )");
            o(r0, r1);
            return r0;
        }

        protected void o(@NotNull f r10, @NotNull u2 r11) {
            Intrinsics.checkNotNullParameter(r10, "dialog");
            Intrinsics.checkNotNullParameter(r11, "layout");
            super.b(r10, r11);
            r10.p(new d());
            long r0 = this.m;
            long r2 = 86400;
            long r4 = r0 / r2;
            long r6 = BuildConfig.VERSION_CODE;
            long r3 = (r0 % r2) / r6;
            long r1 = (r0 % r6) / ((long) 60);
            if (r4 == 0) goto L5;
        L9:
            r11.b.setText(x0.l(R.string.tips_face_limit_send_content, new Object[]{Long.valueOf(r4), Long.valueOf(r3), Long.valueOf(r1)}));
            r11.c.setOnClickListener(new e(this));
            return;
        L5:
            if (r3 != 0) goto L9;
            if (r1 != 0) goto L9;
            r1 = 1;
            goto L9
        }
    }

    public f() {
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
