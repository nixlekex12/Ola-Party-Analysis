package com.duowan.hiyo.dress.innner.business.page.dialog;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.EGender;
import net.ihago.money.api.dressup.GetConfigRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class d extends com.yy.framework.core.ui.dialog.frame.d {

    @Nullable
    private RoundImageView n;

    @Nullable
    private RoundImageView o;

    @Nullable
    private YYTextView p;

    @Nullable
    private View.OnClickListener q;
    private int r;

    public static final class a extends com.yy.framework.core.ui.dialog.frame.d.a<d> {

        @Nullable
        private String l;

        @Nullable
        private View.OnClickListener m;

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
        }

        @Override // com.yy.framework.core.ui.dialog.frame.d.a
        public /* bridge */ /* synthetic */ d a() {
            return i();
        }

        @NotNull
        public d i() {
            d r0 = new d();
            f(a1.f().m());
            e(-2);
            d(80);
            j(r0, b(R.layout.dialog_dress_change_gender));
            return r0;
        }

        protected void j(@NotNull d r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "dialog");
            super.c(r2, r3);
            d.x(r2, (RoundImageView) d.t(r2).findViewById(R.id.dialog_gender_woman_rv));
            d.u(r2, (RoundImageView) d.t(r2).findViewById(R.id.dialog_gender_man_rv));
            View r4 = d.t(r2).findViewById(R.id.dialog_gender_complete_tv);
            Intrinsics.checkNotNullExpressionValue(r4, "dialog.getRootView().fin…ialog_gender_complete_tv)");
            d.v(r2, (YYTextView) r4);
            r2.E(this.m);
            d.w(r2, this.l);
        }

        @NotNull
        public final a k(int r2, @Nullable View.OnClickListener r3) {
            String r4 = x0.k(r2);
            Intrinsics.checkNotNullExpressionValue(r4, "getString(pButtonText)");
            l(r4, r3);
            return this;
        }

        @NotNull
        public final a l(@NotNull String r2, @Nullable View.OnClickListener r3) {
            Intrinsics.checkNotNullParameter(r2, "pButtonText");
            this.l = r2;
            this.m = r3;
            return this;
        }
    }

    public d() {
        super(com.yy.framework.core.ui.dialog.frame.g.m1);
        this.r = EGender.GENDER_NONE.getValue();
    }

    private final void A() {
        YYTextView r0 = this.p;
        if (r0 == null) goto L6;
        r0.setBackgroundResource(R.drawable.bg_ffef16_5_corner);
        r0.setTextColor(x0.b(R.color.black));
        return;
    }

    private final void C(RoundImageView r2) {
        this.o = r2;
        if (r2 == null) goto L6;
        r2.setOnClickListener(new c(this));
        return;
    }

    private static final void D(d r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        int r4 = r2.r;
        EGender r0 = EGender.GENDER_MAN;
        if (r4 == r0.getValue()) goto L12;
        r2.r = r0.getValue();
        RoundImageView r5 = r2.o;
        if (r5 == null) goto L7;
        r5.setImageResource(R.drawable.bg_ffef16_5_corner);
    L7:
        RoundImageView r6 = r2.n;
        if (r6 == null) goto L10;
        r6.yb();
    L10:
        r2.A();
        return;
    }

    private final void F(YYTextView r1) {
        this.p = r1;
    }

    private final void G(CharSequence r2) {
        if (r.e(r2) == true) goto L9;
        YYTextView r0 = this.p;
        if (r0 == null) goto L10;
        r0.setText(r2);
        return;
    L10:
        return;
    }

    private final void H(RoundImageView r2) {
        this.n = r2;
        if (r2 == null) goto L6;
        r2.setOnClickListener(new b(this));
        return;
    }

    private static final void I(d r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        int r4 = r2.r;
        EGender r0 = EGender.GENDER_WOMEN;
        if (r4 == r0.getValue()) goto L12;
        r2.r = r0.getValue();
        RoundImageView r5 = r2.n;
        if (r5 == null) goto L7;
        r5.setImageResource(R.drawable.bg_ffef16_5_corner);
    L7:
        RoundImageView r6 = r2.o;
        if (r6 == null) goto L10;
        r6.yb();
    L10:
        r2.A();
        return;
    }

    public static /* synthetic */ void q(d r0, View r1) {
        D(r0, r1);
    }

    public static /* synthetic */ void r(d r0, View r1) {
        I(r0, r1);
    }

    public static /* synthetic */ void s(d r0, Dialog r1, View r2) {
        z(r0, r1, r2);
    }

    public static final /* synthetic */ View t(d r0) {
        return r0.g();
    }

    public static final /* synthetic */ void u(d r0, RoundImageView r1) {
        r0.C(r1);
    }

    public static final /* synthetic */ void v(d r0, YYTextView r1) {
        r0.F(r1);
    }

    public static final /* synthetic */ void w(d r0, CharSequence r1) {
        r0.G(r1);
    }

    public static final /* synthetic */ void x(d r0, RoundImageView r1) {
        r0.H(r1);
    }

    private static final void z(d r2, Dialog r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.r != EGender.GENDER_NONE.getValue()) goto L5;
        return;
    L5:
        View.OnClickListener r5 = r2.q;
        if (r5 == null) goto L8;
        r5.onClick(r4);
    L8:
        r3.dismiss();
    }

    public final void B(@NotNull GetConfigRes r6) {
        Intrinsics.checkNotNullParameter(r6, "info");
        String r0 = r6.select_woman_url;
        String r1 = null;
        if (r0 != null) goto L5;
    L10:
        String r7 = r6.select_man_url;
        if (r7 != null) goto L13;
        return;
    L13:
        if (CommonExtensionsKt.k(r7) == false) goto L15;
        r1 = r7;
    L15:
        if (r1 == null) goto L19;
        com.yy.base.imageloader.g.C((ImageView) g().findViewById(R.id.iconMan), r1, 155, 155);
        return;
    L19:
        return;
    L5:
        if (CommonExtensionsKt.k(r0) == true) goto L8;
        r0 = null;
    L8:
        if (r0 == null) goto L10;
        com.yy.base.imageloader.g.C((ImageView) g().findViewById(R.id.iconWoman), r0, 155, 155);
        goto L10
    }

    public final void E(@Nullable View.OnClickListener r1) {
        this.q = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.d
    public void i() {
    }

    @Override // com.yy.framework.core.ui.dialog.frame.d, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r3) {
        super.init(r3);
        if (r3 != null) goto L5;
        return;
    L5:
        r3.setCanceledOnTouchOutside(false);
        r3.setCancelable(false);
        YYTextView r0 = this.p;
        if (r0 == null) goto L9;
        r0.setOnClickListener(new com.duowan.hiyo.dress.innner.business.page.dialog.a(this, r3));
        return;
    }

    public final int y() {
        return this.r;
    }
}
