package com.yy.hiyo.channel.plugins.pickme.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.dialog.frame.b;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.hiyo.channel.plugins.pickme.ui.dialog.view.CPLevelIntroView;
import com.yy.hiyo.channel.plugins.pickme.ui.dialog.view.CPUserListView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.srv.makefriend.CPDiamond;
import net.ihago.room.srv.makefriend.CPShowConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class CPDescDialog extends b<com.yy.hiyo.channel.plugins.pickme.databinding.b> {
    private long n;

    @Nullable
    private List<CPShowConfig> o;

    @Nullable
    private List<com.yy.hiyo.channel.plugins.pickme.bean.a> p;

    @Nullable
    private CPDiamond q;
    private int r;

    @Nullable
    private CPLevelIntroView s;

    @Nullable
    private View.OnClickListener t;
    private boolean u;

    public static final class a extends b.a<CPDescDialog, com.yy.hiyo.channel.plugins.pickme.databinding.b> {

        @NotNull
        private final Context l;
        private long m;

        @Nullable
        private List<CPShowConfig> n;

        @Nullable
        private CPDiamond o;

        @Nullable
        private List<com.yy.hiyo.channel.plugins.pickme.bean.a> p;

        @Nullable
        private View.OnClickListener q;
        private boolean r;

        public a(@NotNull Context r3) {
            Intrinsics.checkNotNullParameter(r3, "context");
            super(r3);
            this.l = r3;
            this.m = -1;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ CPDescDialog a() {
            return l();
        }

        @NotNull
        public CPDescDialog l() {
            CPDescDialog r0 = new CPDescDialog();
            f(CommonExtensionsKt.d(310).intValue());
            j(R.style.normal_yydialog);
            d(17);
            com.yy.hiyo.channel.plugins.pickme.databinding.b r1 = com.yy.hiyo.channel.plugins.pickme.databinding.b.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r1, "inflate(LayoutInflater.from(context), null, false)");
            m(r0, r1);
            return r0;
        }

        protected void m(@NotNull CPDescDialog r3, @NotNull com.yy.hiyo.channel.plugins.pickme.databinding.b r4) {
            Intrinsics.checkNotNullParameter(r3, "dialog");
            Intrinsics.checkNotNullParameter(r4, "layout");
            super.b(r3, r4);
            r3.J(this.m);
            CPDescDialog.x(r3, this.n, this.o);
            CPDescDialog.y(r3, this.p);
            CPDescDialog.A(r3, this.r);
            View.OnClickListener r5 = this.q;
            if (r5 == null) goto L6;
            CPDescDialog.z(r3, r5);
            return;
        }

        @NotNull
        public final a n(@NotNull List<CPShowConfig> r2, @NotNull CPDiamond r3) {
            Intrinsics.checkNotNullParameter(r2, "config");
            Intrinsics.checkNotNullParameter(r3, "cPDiamond");
            this.n = r2;
            this.o = r3;
            return this;
        }

        @NotNull
        public final a o(@Nullable List<com.yy.hiyo.channel.plugins.pickme.bean.a> r1) {
            this.p = r1;
            return this;
        }

        @NotNull
        public final a p(@NotNull View.OnClickListener r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            this.q = r2;
            return this;
        }

        @NotNull
        public final a q(boolean r1) {
            this.r = r1;
            return this;
        }

        @NotNull
        public final a r(long r1) {
            this.m = r1;
            return this;
        }
    }

    public CPDescDialog() {
        super(g.Q);
    }

    public static final /* synthetic */ void A(CPDescDialog r0, boolean r1) {
        r0.I(r1);
    }

    public static final /* synthetic */ void B(CPDescDialog r0) {
        r0.K();
    }

    public static final /* synthetic */ void C(CPDescDialog r0) {
        r0.L();
    }

    private final void D() {
        com.yy.hiyo.channel.plugins.pickme.databinding.b r0 = h();
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.s == null) goto L7;
        return;
    L7:
        if (r0.d.f() == true) goto L19;
        Context r2 = r0.d.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "cpDialogLevelContent.context");
        CPLevelIntroView r1 = new CPLevelIntroView(r2, null, 2, null);
        this.s = r1;
        long r3 = this.n;
        Intrinsics.e(r1);
        if (r3 < 0) goto L11;
        r1.s(true);
        CPLevelIntroView r4 = this.s;
        Intrinsics.e(r4);
        r4.u(this.n);
    L12:
        List<CPShowConfig> r5 = this.o;
        if (r5 == null) goto L15;
        CPLevelIntroView r6 = this.s;
        Intrinsics.e(r6);
        r6.setLevelList(r5);
    L15:
        YYPlaceHolderView r7 = r0.d;
        CPLevelIntroView r8 = this.s;
        Intrinsics.e(r8);
        r7.c(r8);
        return;
    L11:
        r1.s(false);
        goto L12
    }

    private final void E() {
        com.yy.hiyo.channel.plugins.pickme.databinding.b r0 = h();
        if (r0 == null) goto L8;
        r0.i.r3(this.p);
        if (this.n < 0) goto L9;
        r0.i.setBottomPadding(CommonExtensionsKt.d(60).intValue());
        YYTextView r1 = r0.h;
        Intrinsics.checkNotNullExpressionValue(r1, "cpDialogSendGiftBtn");
        k.Y(r1);
        return;
    L9:
        return;
    }

    private final void F(List<CPShowConfig> r1, CPDiamond r2) {
        this.o = r1;
        this.q = r2;
    }

    private final void G(List<com.yy.hiyo.channel.plugins.pickme.bean.a> r1) {
        this.p = r1;
    }

    private final void H(View.OnClickListener r1) {
        this.t = r1;
    }

    private final void I(boolean r1) {
        this.u = r1;
    }

    private final void K() {
        if (this.r != 2) goto L5;
        return;
    L5:
        this.r = 2;
        D();
        com.yy.hiyo.channel.plugins.pickme.databinding.b r0 = h();
        if (r0 == null) goto L21;
        YYView r1 = r0.k;
        Intrinsics.checkNotNullExpressionValue(r1, "cpDialogSendGiftTabLine");
        k.E(r1);
        YYView r2 = r0.g;
        Intrinsics.checkNotNullExpressionValue(r2, "cpDialogLevelInfoTabLine");
        k.Y(r2);
        CPUserListView r3 = r0.i;
        Intrinsics.checkNotNullExpressionValue(r3, "cpDialogSendGiftContent");
        k.E(r3);
        YYPlaceHolderView r4 = r0.d;
        Intrinsics.checkNotNullExpressionValue(r4, "cpDialogLevelContent");
        k.Y(r4);
        long r5 = this.n;
        CPLevelIntroView r6 = this.s;
        if (r5 < 0) goto L12;
        if (r6 == null) goto L11;
        r6.setBottomPadding(CommonExtensionsKt.d(60).intValue());
    L11:
        YYTextView r7 = r0.h;
        Intrinsics.checkNotNullExpressionValue(r7, "cpDialogSendGiftBtn");
        k.Y(r7);
    L15:
        CPDiamond r8 = this.q;
        if (r8 == null) goto L22;
        CPLevelIntroView r9 = this.s;
        if (r9 == null) goto L23;
        r9.setRuleConfig(r8);
        return;
    L23:
        return;
    L22:
        return;
    L12:
        if (r6 == null) goto L14;
        r6.setBottomPadding(CommonExtensionsKt.d(10).intValue());
    L14:
        YYTextView r10 = r0.h;
        Intrinsics.checkNotNullExpressionValue(r10, "cpDialogSendGiftBtn");
        k.E(r10);
        goto L15
    }

    private final void L() {
        if (this.r != 1) goto L5;
        return;
    L5:
        this.r = 1;
        com.yy.hiyo.channel.plugins.pickme.databinding.b r0 = h();
        if (r0 == null) goto L12;
        YYView r1 = r0.k;
        Intrinsics.checkNotNullExpressionValue(r1, "cpDialogSendGiftTabLine");
        k.Y(r1);
        YYView r2 = r0.g;
        Intrinsics.checkNotNullExpressionValue(r2, "cpDialogLevelInfoTabLine");
        k.E(r2);
        CPUserListView r3 = r0.i;
        Intrinsics.checkNotNullExpressionValue(r3, "cpDialogSendGiftContent");
        k.Y(r3);
        YYPlaceHolderView r4 = r0.d;
        Intrinsics.checkNotNullExpressionValue(r4, "cpDialogLevelContent");
        k.E(r4);
        long r5 = this.n;
        CPUserListView r6 = r0.i;
        if (r5 < 0) goto L10;
        r6.setBottomPadding(CommonExtensionsKt.d(60).intValue());
        YYTextView r7 = r0.h;
        Intrinsics.checkNotNullExpressionValue(r7, "cpDialogSendGiftBtn");
        k.Y(r7);
        return;
    L10:
        r6.setBottomPadding(CommonExtensionsKt.d(40).intValue());
        YYTextView r8 = r0.h;
        Intrinsics.checkNotNullExpressionValue(r8, "cpDialogSendGiftBtn");
        k.E(r8);
        return;
    }

    public static final /* synthetic */ View.OnClickListener w(CPDescDialog r0) {
        return r0.t;
    }

    public static final /* synthetic */ void x(CPDescDialog r0, List r1, CPDiamond r2) {
        r0.F(r1, r2);
    }

    public static final /* synthetic */ void y(CPDescDialog r0, List r1) {
        r0.G(r1);
    }

    public static final /* synthetic */ void z(CPDescDialog r0, View.OnClickListener r1) {
        r0.H(r1);
    }

    public final void J(long r2) {
        this.n = r2;
        CPLevelIntroView r0 = this.s;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.r());
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L12;
        CPLevelIntroView r3 = this.s;
        if (r3 == null) goto L13;
        r3.u(r2);
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r14) {
        super.init(r14);
        com.yy.hiyo.channel.plugins.pickme.databinding.b r0 = h();
        if (r0 == null) goto L5;
        k.k(r0.h, 0, new CPDescDialog$init$1$1(this, r14), 1, null);
        k.k(r0.j, 0, new CPDescDialog$init$1$2(this), 1, null);
        k.k(r0.f, 0, new CPDescDialog$init$1$3(this), 1, null);
        k.k(r0.c, 0, new CPDescDialog$init$1$4(r14), 1, null);
    L5:
        E();
        if (this.u == false) goto L13;
        com.yy.hiyo.channel.plugins.pickme.databinding.b r15 = h();
        if (r15 == null) goto L14;
        YYTextView r16 = r15.f;
        if (r16 == null) goto L15;
        r16.performClick();
        return;
    L15:
        return;
    L14:
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void l() {
    }
}
