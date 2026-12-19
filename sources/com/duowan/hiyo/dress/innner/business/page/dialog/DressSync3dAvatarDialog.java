package com.duowan.hiyo.dress.innner.business.page.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class DressSync3dAvatarDialog extends com.yy.framework.core.ui.dialog.frame.d {

    @Nullable
    private YYTextView n;

    @Nullable
    private YYTextView o;

    @Nullable
    private View.OnClickListener p;

    public static final class a extends com.yy.framework.core.ui.dialog.frame.d.a<DressSync3dAvatarDialog> {

        @Nullable
        private View.OnClickListener l;

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
        }

        @Override // com.yy.framework.core.ui.dialog.frame.d.a
        public /* bridge */ /* synthetic */ DressSync3dAvatarDialog a() {
            return i();
        }

        @NotNull
        public DressSync3dAvatarDialog i() {
            DressSync3dAvatarDialog r0 = new DressSync3dAvatarDialog();
            d(17);
            j(r0, R.layout.dialog_dress_sync_3d_avatar);
            return r0;
        }

        protected void j(@NotNull DressSync3dAvatarDialog r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "dialog");
            super.c(r2, r3);
            DressSync3dAvatarDialog.u(r2, (YYTextView) DressSync3dAvatarDialog.r(r2).findViewById(R.id.tv_positive));
            DressSync3dAvatarDialog.s(r2, (YYTextView) DressSync3dAvatarDialog.r(r2).findViewById(R.id.tv_negative));
            DressSync3dAvatarDialog.t(r2, this.l);
        }

        @NotNull
        public final a k(@NotNull View.OnClickListener r2) {
            Intrinsics.checkNotNullParameter(r2, "onClickListener");
            this.l = r2;
            return this;
        }
    }

    public DressSync3dAvatarDialog() {
        super(com.yy.framework.core.ui.dialog.frame.g.s1);
    }

    public static final /* synthetic */ View.OnClickListener q(DressSync3dAvatarDialog r0) {
        return r0.p;
    }

    public static final /* synthetic */ View r(DressSync3dAvatarDialog r0) {
        return r0.g();
    }

    public static final /* synthetic */ void s(DressSync3dAvatarDialog r0, YYTextView r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void t(DressSync3dAvatarDialog r0, View.OnClickListener r1) {
        r0.p = r1;
    }

    public static final /* synthetic */ void u(DressSync3dAvatarDialog r0, YYTextView r1) {
        r0.o = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.d
    public void i() {
    }

    @Override // com.yy.framework.core.ui.dialog.frame.d, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r14) {
        super.init(r14);
        if (r14 == null) goto L5;
        r14.setCancelable(false);
    L5:
        if (r14 == null) goto L7;
        r14.setCanceledOnTouchOutside(false);
    L7:
        YYTextView r1 = this.o;
        if (r1 == null) goto L10;
        com.yy.weight.extensions.k.k(r1, 0, new AnonymousClass1(this, r14), 1, null);
    L10:
        YYTextView r7 = this.n;
        if (r7 == null) goto L14;
        com.yy.weight.extensions.k.k(r7, 0, new AnonymousClass2(r14), 1, null);
        return;
    }
}
