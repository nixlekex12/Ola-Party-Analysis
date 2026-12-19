package com.duowan.hiyo.virtualscene.gamevirtual.ad;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.base.revenue.ad.Seat3dExpandData;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends com.yy.framework.core.ui.dialog.frame.b<com.yy.hiyo.wallet.databinding.d> {

    @SourceDebugExtension
    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<d, com.yy.hiyo.wallet.databinding.d> {

        @NotNull
        private final Context l;

        @NotNull
        private final String m;

        @NotNull
        private final Seat3dExpandData n;

        @NotNull
        private final g o;

        public a(@NotNull Context r2, @NotNull String r3, @NotNull Seat3dExpandData r4, @NotNull g r5) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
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
            r0.o.onClose();
        }

        private static final void s(a r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            r0.o.a(r0.n);
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ d a() {
            return o();
        }

        @NotNull
        public d o() {
            d r0 = new d();
            int r1 = a1.f().m() - w0.d(50);
            f(r1);
            e((int) (((double) r1) * 0.55d));
            j(R.style.normal_yydialog);
            d(17);
            com.yy.hiyo.wallet.databinding.d r2 = com.yy.hiyo.wallet.databinding.d.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r2, "inflate(\n               …null, false\n            )");
            p(r0, r2);
            return r0;
        }

        protected void p(@NotNull d r2, @NotNull com.yy.hiyo.wallet.databinding.d r3) {
            Intrinsics.checkNotNullParameter(r2, "dialog");
            Intrinsics.checkNotNullParameter(r3, "layout");
            super.b(r2, r3);
            r2.p(new com.duowan.hiyo.virtualscene.gamevirtual.ad.a());
            YYTextView r4 = r3.h;
            Intrinsics.checkNotNullExpressionValue(r4, "layout.tvContent");
            k.D(r4, FontUtils.FontType.ROBOTO_BOLD);
            r3.h.setText(this.m);
            r3.f.setOnClickListener(new b(this));
            r3.d.setOnClickListener(new c(this));
        }
    }

    public d() {
        super(com.yy.framework.core.ui.dialog.frame.g.V1);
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
