package com.yy.hiyo.tools.revenue.seat.waitqueue.ui;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class g extends com.yy.framework.core.ui.dialog.frame.b<com.yy.hiyo.tools.revenue.databinding.a> {

    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<g, com.yy.hiyo.tools.revenue.databinding.a> {

        @NotNull
        private final Context l;

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
            this.l = r2;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ g a() {
            return l();
        }

        @NotNull
        public g l() {
            g r0 = new g();
            f(CommonExtensionsKt.d(310).intValue());
            j(R.style.normal_yydialog);
            d(17);
            com.yy.hiyo.tools.revenue.databinding.a r1 = com.yy.hiyo.tools.revenue.databinding.a.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(LayoutInflater.from(context), null, false)");
            b(r0, r1);
            return r0;
        }
    }

    public g() {
        super(com.yy.framework.core.ui.dialog.frame.g.N);
    }

    public static /* synthetic */ void w(Dialog r0, View r1) {
        x(r0, r1);
    }

    private static final void x(Dialog r0, View r1) {
        if (r0 == null) goto L5;
        r0.dismiss();
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r3) {
        super.init(r3);
        com.yy.hiyo.tools.revenue.databinding.a r0 = h();
        if (r0 == null) goto L8;
        YYImageView r1 = r0.b;
        if (r1 == null) goto L9;
        r1.setOnClickListener(new f(r3));
        return;
    L9:
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void l() {
    }
}
