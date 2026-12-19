package com.duowan.hiyo.dress.innner.business.page.entrancedialog.avatar;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.dialog.frame.d;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class DressSet3DAvatarDialog extends d {

    @Nullable
    private YYTextView n;

    @Nullable
    private YYTextView o;

    @Nullable
    private View.OnClickListener p;

    @Nullable
    private View.OnClickListener q;

    public static final class a extends d.a<DressSet3DAvatarDialog> {

        @Nullable
        private View.OnClickListener l;

        @Nullable
        private View.OnClickListener m;

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
        }

        @Override // com.yy.framework.core.ui.dialog.frame.d.a
        public /* bridge */ /* synthetic */ DressSet3DAvatarDialog a() {
            return i();
        }

        @NotNull
        public DressSet3DAvatarDialog i() {
            DressSet3DAvatarDialog r0 = new DressSet3DAvatarDialog();
            d(17);
            j(r0, R.layout.dialog_dress_set_3d_avatar);
            return r0;
        }

        protected void j(@NotNull DressSet3DAvatarDialog r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "dialog");
            super.c(r2, r3);
            View r4 = DressSet3DAvatarDialog.s(r2).findViewById(R.id.btn_set_now);
            Intrinsics.checkNotNullExpressionValue(r4, "dialog.getRootView().fin…iewById(R.id.btn_set_now)");
            DressSet3DAvatarDialog.w(r2, (YYTextView) r4);
            DressSet3DAvatarDialog.v(r2, this.l);
            View r5 = DressSet3DAvatarDialog.s(r2).findViewById(R.id.btn_not_set);
            Intrinsics.checkNotNullExpressionValue(r5, "dialog.getRootView().fin…iewById(R.id.btn_not_set)");
            DressSet3DAvatarDialog.t(r2, (YYTextView) r5);
            DressSet3DAvatarDialog.u(r2, this.m);
        }

        @NotNull
        public final a k(@NotNull View.OnClickListener r2) {
            Intrinsics.checkNotNullParameter(r2, "onClickListener");
            this.m = r2;
            return this;
        }

        @NotNull
        public final a l(@NotNull View.OnClickListener r2) {
            Intrinsics.checkNotNullParameter(r2, "onClickListener");
            this.l = r2;
            return this;
        }
    }

    public DressSet3DAvatarDialog() {
        super(g.r1);
    }

    private final void A(YYTextView r1) {
        this.n = r1;
    }

    public static final /* synthetic */ View.OnClickListener q(DressSet3DAvatarDialog r0) {
        return r0.q;
    }

    public static final /* synthetic */ View.OnClickListener r(DressSet3DAvatarDialog r0) {
        return r0.p;
    }

    public static final /* synthetic */ View s(DressSet3DAvatarDialog r0) {
        return r0.g();
    }

    public static final /* synthetic */ void t(DressSet3DAvatarDialog r0, YYTextView r1) {
        r0.x(r1);
    }

    public static final /* synthetic */ void u(DressSet3DAvatarDialog r0, View.OnClickListener r1) {
        r0.y(r1);
    }

    public static final /* synthetic */ void v(DressSet3DAvatarDialog r0, View.OnClickListener r1) {
        r0.z(r1);
    }

    public static final /* synthetic */ void w(DressSet3DAvatarDialog r0, YYTextView r1) {
        r0.A(r1);
    }

    private final void x(YYTextView r1) {
        this.o = r1;
    }

    private final void y(View.OnClickListener r1) {
        this.q = r1;
    }

    private final void z(View.OnClickListener r1) {
        this.p = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.d
    public void i() {
    }

    @Override // com.yy.framework.core.ui.dialog.frame.d, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r14) {
        super.init(r14);
        if (r14 == null) goto L5;
        r14.setCanceledOnTouchOutside(false);
    L5:
        if (r14 == null) goto L7;
        r14.setCancelable(false);
    L7:
        YYTextView r1 = this.n;
        if (r1 == null) goto L10;
        k.k(r1, 0, new AnonymousClass1(this, r14), 1, null);
    L10:
        YYTextView r7 = this.o;
        if (r7 == null) goto L14;
        k.k(r7, 0, new AnonymousClass2(this, r14), 1, null);
        return;
    }
}
