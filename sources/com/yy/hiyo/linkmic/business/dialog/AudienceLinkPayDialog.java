package com.yy.hiyo.linkmic.business.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.b;
import com.yy.hiyo.linkmic.databinding.g;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class AudienceLinkPayDialog extends b<g> {

    @Nullable
    private View.OnClickListener n;
    private boolean o;
    private long p;
    private boolean q;

    public static final class a extends b.a<AudienceLinkPayDialog, g> {

        @NotNull
        private final Context l;

        @Nullable
        private View.OnClickListener m;
        private long n;
        private boolean o;

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
            this.l = r2;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ AudienceLinkPayDialog a() {
            return l();
        }

        @NotNull
        public AudienceLinkPayDialog l() {
            AudienceLinkPayDialog r0 = new AudienceLinkPayDialog();
            f(CommonExtensionsKt.d(280).intValue());
            j(R.style.normal_yydialog);
            d(17);
            g r1 = g.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(LayoutInflater.from(context), null, false)");
            m(r0, r1);
            return r0;
        }

        protected void m(@NotNull AudienceLinkPayDialog r3, @NotNull g r4) {
            Intrinsics.checkNotNullParameter(r3, "dialog");
            Intrinsics.checkNotNullParameter(r4, "layout");
            super.b(r3, r4);
            AudienceLinkPayDialog.A(r3, this.n, this.o);
            View.OnClickListener r5 = this.m;
            if (r5 == null) goto L6;
            AudienceLinkPayDialog.z(r3, r5);
            return;
        }

        @NotNull
        public final a n(@NotNull View.OnClickListener r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            this.m = r2;
            return this;
        }

        @NotNull
        public final a o(long r1, boolean r3) {
            this.n = r1;
            this.o = r3;
            return this;
        }
    }

    public AudienceLinkPayDialog() {
        super(com.yy.framework.core.ui.dialog.frame.g.d2);
        this.o = true;
    }

    public static final /* synthetic */ void A(AudienceLinkPayDialog r0, long r1, boolean r3) {
        r0.C(r1, r3);
    }

    private final void B() {
        if (this.o == true) goto L5;
        return;
    L5:
        com.yy.appbase.account.a.a().putBoolean("audience_link_pay_dialog_no_tips", true);
    }

    private final void C(long r1, boolean r3) {
        this.p = r1;
        this.q = r3;
        D();
    }

    private final void D() {
        g r0 = h();
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.q == false) goto L7;
        YYTextView r1 = r0.b;
        int r2 = R.string.btn_video_join;
    L8:
        r1.setText(x0.k(r2));
        r0.j.setText(String.valueOf(this.p));
        return;
    L7:
        r1 = r0.b;
        r2 = R.string.btn_audio_join;
        goto L8
    }

    public static final /* synthetic */ View.OnClickListener w(AudienceLinkPayDialog r0) {
        return r0.n;
    }

    public static final /* synthetic */ boolean x(AudienceLinkPayDialog r0) {
        return r0.o;
    }

    public static final /* synthetic */ void y(AudienceLinkPayDialog r0, boolean r1) {
        r0.o = r1;
    }

    public static final /* synthetic */ void z(AudienceLinkPayDialog r0, View.OnClickListener r1) {
        r0.n = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r13) {
        super.init(r13);
        final g r14 = h();
        if (r14 == null) goto L5;
        k.k(r14.f, 0, new AudienceLinkPayDialog$init$1$1(this, r14), 1, null);
        k.k(r14.k, 0, new AudienceLinkPayDialog$init$1$2(this), 1, null);
        k.k(r14.b, 0, new AudienceLinkPayDialog$init$1$3(this), 1, null);
    L5:
        D();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void l() {
        B();
    }
}
